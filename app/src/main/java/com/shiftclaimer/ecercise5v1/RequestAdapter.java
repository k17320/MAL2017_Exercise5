package com.shiftclaimer.ecercise5v1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

/** Manager list of booking or cancellation requests with Approve and Reject buttons. */
public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.RequestViewHolder> {

    public interface Listener {
        void onApprove(Booking booking);
        void onReject(Booking booking);
    }

    private final List<Booking> items = new ArrayList<>();
    private final Listener listener;

    public RequestAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Booking> data) {
        items.clear();
        items.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_request, parent, false);
        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RequestViewHolder holder, int position) {
        Booking booking = items.get(position);
        holder.ownerText.setText(booking.getOwner());
        holder.roomText.setText(booking.getRoomName());
        holder.whenText.setText(booking.getSlot().labelText());
        holder.approveButton.setOnClickListener(v -> listener.onApprove(booking));
        holder.rejectButton.setOnClickListener(v -> listener.onReject(booking));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {
        final TextView ownerText;
        final TextView roomText;
        final TextView whenText;
        final MaterialButton approveButton;
        final MaterialButton rejectButton;

        RequestViewHolder(@NonNull View itemView) {
            super(itemView);
            ownerText = itemView.findViewById(R.id.requestOwner);
            roomText = itemView.findViewById(R.id.requestRoom);
            whenText = itemView.findViewById(R.id.requestWhen);
            approveButton = itemView.findViewById(R.id.approveButton);
            rejectButton = itemView.findViewById(R.id.rejectButton);
        }
    }
}
