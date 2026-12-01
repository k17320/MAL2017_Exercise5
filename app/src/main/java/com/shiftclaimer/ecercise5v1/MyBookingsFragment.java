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

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/**
 * "My bookings" for both situation.
 * Employee: Pending -> cancel straight away;
 * Approved -> send a cancellation request.
 * Manager: Approved -> cancel straight away.
 */
public class MyBookingsFragment extends Fragment {

    private BookingAdapter adapter;
    private TextView emptyText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_my_bookings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        emptyText = view.findViewById(R.id.emptyText);
        RecyclerView recycler = view.findViewById(R.id.bookingsRecycler);
        recycler.setLayoutManager(new GridLayoutManager(requireContext(),
                getResources().getInteger(R.integer.list_columns)));
        adapter = new BookingAdapter(this::onAction);
        recycler.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        List<Booking> bookings = BookingStore.getBookingsOf(BookingStore.getCurrentOwner());
        adapter.submit(bookings);
        emptyText.setVisibility(bookings.isEmpty() ? View.VISIBLE : View.GONE);
    }

    private void onAction(Booking booking) {
        String details = booking.getRoomName() + "\n" + booking.getSlot().labelText();
        boolean employee = BookingStore.getRole() == BookingStore.Role.EMPLOYEE;

        if (employee && booking.getStatus() == Booking.Status.APPROVED) {
            // Pop-up: ask the manager to approve the cancellation
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.dialog_request_cancel_title)
                    .setMessage(getString(R.string.dialog_request_cancel_msg, details))
                    .setNegativeButton(R.string.dialog_keep, null)
                    .setPositiveButton(R.string.dialog_send_request, (dialog, which) -> {
                        booking.setStatus(Booking.Status.CANCEL_REQUESTED);
                        refresh();
                    })
                    .show();
        } else {
            // Pop-up: confirm before cancelling (error prevention)
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.dialog_cancel_title)
                    .setMessage(getString(R.string.dialog_cancel_msg, details))
                    .setNegativeButton(R.string.dialog_keep, null)
                    .setPositiveButton(R.string.dialog_yes_cancel, (dialog, which) -> {
                        BookingStore.removeBooking(booking);
                        refresh();
                    })
                    .show();
        }
    }
}
