package com.shiftclaimer.ecercise5v1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Manager can book a room for themselves or on behalf of an employee. */
/** behalf as ali or sam or mei**/
public class ManagerBookFragment extends Fragment {

    private Spinner roomSpinner;
    private Spinner forSpinner;
    private TextView dateText;
    private TextView timeText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_manager_book, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        roomSpinner = view.findViewById(R.id.roomSpinner);
        forSpinner = view.findViewById(R.id.forSpinner);
        dateText = view.findViewById(R.id.dateText);
        timeText = view.findViewById(R.id.timeText);

        // Room choices (a room tapped on the status screen is pre-selected)
        List<String> roomNames = new ArrayList<>();
        for (Room room : BookingStore.getRooms()) {
            roomNames.add(room.getName());
        }
        roomSpinner.setAdapter(buildAdapter(roomNames));
        String preselected = BookingStore.takePreselectedRoom();
        int index = preselected != null ? roomNames.indexOf(preselected) : -1;
        if (index < 0) {
            index = firstVacantIndex(roomNames);
        }
        roomSpinner.setSelection(index);

        // "Book for" choices
        List<String> people = Arrays.asList(getString(R.string.book_for_myself),
                "Ali (Employee)", "Mei (Employee)", BookingStore.EMPLOYEE_NAME);
        forSpinner.setAdapter(buildAdapter(people));

        bindSlot();
        view.findViewById(R.id.changeButton).setOnClickListener(v ->
                PickerHelper.pickDateTime(requireActivity(), BookingStore.getSelectedSlot(), slot -> {
                    BookingStore.setSelectedSlot(slot);
                    bindSlot();
                }));
        view.findViewById(R.id.confirmButton).setOnClickListener(v -> confirm());
    }

    private ArrayAdapter<String> buildAdapter(List<String> items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private int firstVacantIndex(List<String> roomNames) {
        TimeSlot slot = BookingStore.getSelectedSlot();
        for (int i = 0; i < roomNames.size(); i++) {
            if (!BookingStore.isRoomBooked(roomNames.get(i), slot)) {
                return i;
            }
        }
        return 0;
    }

    private void bindSlot() {
        TimeSlot slot = BookingStore.getSelectedSlot();
        dateText.setText(slot.getDate());
        timeText.setText(slot.rangeText());
    }

    private void confirm() {
        String room = (String) roomSpinner.getSelectedItem();
        String target = (String) forSpinner.getSelectedItem();
        TimeSlot slot = BookingStore.getSelectedSlot();

        // Booking validation: overlapping bookings are blocked and the conflict screen is shown
        if (BookingStore.isRoomBooked(room, slot)) {
            Bundle args = new Bundle();
            args.putString("roomName", room);
            NavHostFragment.findNavController(this).navigate(R.id.action_book_to_conflict, args);
            return;
        }

        String owner = target.equals(getString(R.string.book_for_myself))
                ? BookingStore.MANAGER_NAME : target;
        BookingStore.addBooking(new Booking(room, slot, owner, Booking.Status.APPROVED));

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.booking_confirmed)
                .setMessage(getString(R.string.booking_confirmed_msg, room, slot.labelText(), target))
                .setPositiveButton(R.string.dialog_close, null)
                .show();
    }
}
