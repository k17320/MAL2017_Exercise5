package com.shiftclaimer.ecercise5v1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/** Manager can approve or reject booking requests and cancellation requests from employees. */
public class ManagerRequestsFragment extends Fragment {

    private MaterialButtonToggleGroup toggleGroup;
    private RequestAdapter adapter;
    private TextView emptyText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_manager_requests, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emptyText = view.findViewById(R.id.emptyText);
        RecyclerView recycler = view.findViewById(R.id.requestsRecycler);
        recycler.setLayoutManager(new GridLayoutManager(requireContext(),
                getResources().getInteger(R.integer.list_columns)));
        adapter = new RequestAdapter(new RequestAdapter.Listener() {
            @Override
            public void onApprove(Booking booking) {
                approve(booking);
            }

            @Override
            public void onReject(Booking booking) {
                reject(booking);
            }
        });
        recycler.setAdapter(adapter);

        toggleGroup = view.findViewById(R.id.toggleGroup);
        toggleGroup.check(R.id.btnBookingTab);
        toggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                refresh();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private boolean isCancellationTab() {
        return toggleGroup.getCheckedButtonId() == R.id.btnCancelTab;
    }

    private void refresh() {
        Booking.Status wanted = isCancellationTab() ? Booking.Status.CANCEL_REQUESTED : Booking.Status.PENDING;
        List<Booking> list = BookingStore.getBookingsWithStatus(wanted);
        adapter.submit(list);
        emptyText.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private String details(Booking booking) {
        return getString(R.string.dialog_book_by, booking.getOwner(), booking.getRoomName(),
                booking.getSlot().labelText());
    }

    private void approve(Booking booking) {
        if (isCancellationTab()) {
            BookingStore.removeBooking(booking);
            showInfo(getString(R.string.approve_cancel_title), details(booking));
        } else {
            if (BookingStore.isRoomBooked(booking.getRoomName(), booking.getSlot())) {
                Snackbar.make(requireView(), R.string.approve_blocked, Snackbar.LENGTH_LONG).show();
                return;
            }
            booking.setStatus(Booking.Status.APPROVED);
            showInfo(getString(R.string.approve_title), details(booking));
        }
        refresh();
    }

    private void reject(Booking booking) {
        boolean cancellation = isCancellationTab();
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(cancellation ? R.string.reject_cancel_title : R.string.reject_title)
                .setMessage(details(booking))
                .setNegativeButton(R.string.dialog_close, null)
                .setPositiveButton(R.string.dialog_yes_reject, (dialog, which) -> {
                    // Rejecting a cancellation keeps the booking approved
                    booking.setStatus(cancellation ? Booking.Status.APPROVED : Booking.Status.REJECTED);
                    refresh();
                })
                .show();
    }

    private void showInfo(String title, String message) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(R.string.dialog_close, null)
                .show();
    }
}
