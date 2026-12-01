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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;

import java.util.List;

/** Employee: shows only the rooms available at the selected date and time. */
public class RoomsFragment extends Fragment {

    private RoomAdapter adapter;
    private Chip filterChip;
    private TextView emptyText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_rooms, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        filterChip = view.findViewById(R.id.filterChip);
        emptyText = view.findViewById(R.id.emptyText);
        RecyclerView recycler = view.findViewById(R.id.roomsRecycler);

        // 1 column on a portrait phone, 2 on landscape / tablets (see values-land, values-sw600dp)
        recycler.setLayoutManager(new GridLayoutManager(requireContext(),
                getResources().getInteger(R.integer.list_columns)));

        adapter = new RoomAdapter(room -> {
            Bundle args = new Bundle();
            args.putString("roomName", room.getName());
            NavHostFragment.findNavController(this).navigate(R.id.action_rooms_to_request, args);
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
        List<Room> available = BookingStore.getAvailableRooms(slot);
        adapter.submit(available);
        emptyText.setVisibility(available.isEmpty() ? View.VISIBLE : View.GONE);
    }
}
