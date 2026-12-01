package com.shiftclaimer.ecercise5v1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/** Manager room status list: every room with a Booked or Vacant tag for the selected time. */
public class ManagerRoomAdapter extends RecyclerView.Adapter<ManagerRoomAdapter.StatusViewHolder> {

    public interface Listener {
        void onRoomClick(Room room, boolean booked);
    }

    private final List<Room> rooms = new ArrayList<>();
    private TimeSlot slot;
    private final Listener listener;

    public ManagerRoomAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Room> data, TimeSlot slot) {
        rooms.clear();
        rooms.addAll(data);
        this.slot = slot;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public StatusViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_room_status, parent, false);
        return new StatusViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StatusViewHolder holder, int position) {
        Room room = rooms.get(position);
        boolean booked = BookingStore.isRoomBooked(room.getName(), slot);

        holder.nameText.setText(room.getName());
        holder.detailText.setText(holder.itemView.getContext()
                .getString(R.string.room_detail, room.getType(), room.getCapacity()));
        if (booked) {
            Ui.styleTag(holder.statusTag, holder.itemView.getContext().getString(R.string.status_booked),
                    Ui.RED_BG, Ui.RED_TX);
        } else {
            Ui.styleTag(holder.statusTag, holder.itemView.getContext().getString(R.string.status_vacant),
                    Ui.GREEN_BG, Ui.GREEN_TX);
        }
        holder.itemView.setOnClickListener(v -> listener.onRoomClick(room, booked));
    }

    @Override
    public int getItemCount() {
        return rooms.size();
    }

    static class StatusViewHolder extends RecyclerView.ViewHolder {
        final TextView nameText;
        final TextView detailText;
        final TextView statusTag;

        StatusViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.roomName);
            detailText = itemView.findViewById(R.id.roomDetail);
            statusTag = itemView.findViewById(R.id.statusTag);
        }
    }
}
