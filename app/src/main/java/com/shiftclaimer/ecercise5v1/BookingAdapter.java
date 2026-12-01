package com.shiftclaimer.ecercise5v1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

/** "My bookings" list, used by both roles. The action button depends on role and status. */
public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    public interface Listener {
        void onAction(Booking booking);
    }

    private final List<Booking> items = new ArrayList<>();
    private final Listener listener;

    public BookingAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Booking> data) {
        items.clear();
        items.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = items.get(position);
        holder.roomText.setText(booking.getRoomName());
        holder.whenText.setText(booking.getSlot().labelText());
        Ui.styleStatus(holder.statusTag, booking.getStatus());

        String label = actionLabel(holder.itemView.getContext(), booking);
        if (label == null) {
            holder.actionButton.setVisibility(View.GONE);
        } else {
            holder.actionButton.setVisibility(View.VISIBLE);
            holder.actionButton.setText(label);
            holder.actionButton.setOnClickListener(v -> listener.onAction(booking));
        }
    }

    private String actionLabel(Context context, Booking booking) {
        boolean employee = BookingStore.getRole() == BookingStore.Role.EMPLOYEE;
        if (employee && booking.getStatus() == Booking.Status.PENDING) {
            return context.getString(R.string.action_cancel);
        }
        if (employee && booking.getStatus() == Booking.Status.APPROVED) {
            return context.getString(R.string.action_request_cancel);
        }
        if (!employee && booking.getStatus() == Booking.Status.APPROVED) {
            return context.getString(R.string.action_cancel);
        }
        return null;
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        final TextView roomText;
        final TextView whenText;
        final TextView statusTag;
        final MaterialButton actionButton;

        BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            roomText = itemView.findViewById(R.id.bookingRoom);
            whenText = itemView.findViewById(R.id.bookingWhen);
            statusTag = itemView.findViewById(R.id.bookingStatus);
            actionButton = itemView.findViewById(R.id.bookingAction);
        }
    }
}
