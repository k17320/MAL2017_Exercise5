package com.shiftclaimer.ecercise5v1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/** Employee can confirm the details of a booking request (date and time will display from the search). */
public class RequestBookingFragment extends Fragment {

    private String roomName = "";
    private TextView dateText;
    private TextView timeText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_request_booking, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            roomName = getArguments().getString("roomName", "");
        }
        ((TextView) view.findViewById(R.id.roomNameText)).setText(roomName);
        dateText = view.findViewById(R.id.dateText);
        timeText = view.findViewById(R.id.timeText);
        bindSlot();

        view.findViewById(R.id.changeButton).setOnClickListener(v ->
                PickerHelper.pickDateTime(requireActivity(), BookingStore.getSelectedSlot(), slot -> {
                    BookingStore.setSelectedSlot(slot);
                    bindSlot();
                }));

        view.findViewById(R.id.submitButton).setOnClickListener(v -> submit());
        view.findViewById(R.id.cancelButton).setOnClickListener(v ->
                NavHostFragment.findNavController(this).popBackStack());
    }

    private void bindSlot() {
        TimeSlot slot = BookingStore.getSelectedSlot();
        dateText.setText(slot.getDate());
        timeText.setText(slot.rangeText());
    }

    private void submit() {
        TimeSlot slot = BookingStore.getSelectedSlot();

        // Validation: a room cannot be requested for a time that is already booked
        if (BookingStore.isRoomBooked(roomName, slot)) {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle(R.string.conflict_dialog_title)
                    .setMessage(getString(R.string.conflict_dialog_msg, slot.rangeText()))
                    .setPositiveButton(android.R.string.ok, null)
                    .show();
            return;
        }

        BookingStore.addBooking(new Booking(roomName, slot, BookingStore.EMPLOYEE_NAME,
                Booking.Status.PENDING));
        Bundle args = new Bundle();
        args.putString("roomName", roomName);
        NavHostFragment.findNavController(this).navigate(R.id.action_request_to_sent, args);
    }
}
