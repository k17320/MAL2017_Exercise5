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

/** Manager: shown when the chosen room is already booked; suggests another time or room. */
public class BookingConflictFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking_conflict, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String roomName = getArguments() != null ? getArguments().getString("roomName", "") : "";
        TimeSlot slot = BookingStore.getSelectedSlot();
        TimeSlot nextHour = new TimeSlot(slot.getDate(), (slot.getHour() + 1) % 24, slot.getMinute());

        // Suggest the first other room that is free at the requested time
        String alternativeRoom = null;
        for (Room room : BookingStore.getRooms()) {
            if (!room.getName().equals(roomName) && !BookingStore.isRoomBooked(room.getName(), slot)) {
                alternativeRoom = room.getName();
                break;
            }
        }

        ((TextView) view.findViewById(R.id.conflictRoom)).setText(roomName);
        ((TextView) view.findViewById(R.id.conflictBanner)).setText(
                getString(R.string.conflict_banner, slot.rangeText()));
        ((TextView) view.findViewById(R.id.conflictHint)).setText(alternativeRoom != null
                ? getString(R.string.conflict_try_alt, nextHour.startText(), alternativeRoom)
                : getString(R.string.conflict_try_time, nextHour.startText()));
        ((TextView) view.findViewById(R.id.conflictDate)).setText(slot.getDate());
        ((TextView) view.findViewById(R.id.conflictStart)).setText(slot.startText());
        ((TextView) view.findViewById(R.id.conflictEnd)).setText(slot.endText());

        view.findViewById(R.id.chooseAnotherButton).setOnClickListener(v ->
                NavHostFragment.findNavController(this).popBackStack(R.id.managerRoomsFragment, false));
    }
}
