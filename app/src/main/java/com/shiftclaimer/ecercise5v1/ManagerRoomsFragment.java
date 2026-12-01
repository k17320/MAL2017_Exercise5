package com.shiftclaimer.ecercise5v1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;

/**
 * Manager can view status of every room (Booked or Vacant) at the selected time.
 * Tapping a avaliable room opens the Book screen
 * tapping a booked room opens the conflict screen.
 */
public class ManagerRoomsFragment extends Fragment {

    private ManagerRoomAdapter adapter;
    private Chip filterChip;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_manager_rooms, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        filterChip = view.findViewById(R.id.filterChip);
        RecyclerView recycler = view.findViewById(R.id.roomsRecycler);
        recycler.setLayoutManager(new GridLayoutManager(requireContext(),
                getResources().getInteger(R.integer.list_columns)));

        adapter = new ManagerRoomAdapter((room, booked) -> {
            if (booked) {
                Bundle args = new Bundle();
                args.putString("roomName", room.getName());
                NavHostFragment.findNavController(this).navigate(R.id.action_status_to_conflict, args);
            } else {
                BookingStore.setPreselectedRoom(room.getName());
                NavHostFragment.findNavController(this).navigate(R.id.action_status_to_book);
            }
        });
        recycler.setAdapter(adapter);

        filterChip.setOnClickListener(v -> PickerHelper.pickDateTime(requireActivity(),
                BookingStore.getSelectedSlot(), slot -> {
                    BookingStore.setSelectedSlot(slot);
                    refresh();
                }));
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        TimeSlot slot = BookingStore.getSelectedSlot();
        filterChip.setText(slot.labelText());
        adapter.submit(BookingStore.getRooms(), slot);
    }
}
