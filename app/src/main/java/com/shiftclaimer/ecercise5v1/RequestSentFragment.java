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

/** Employee can confirmation that the request was sent and is waiting for the manager approve. */
public class RequestSentFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_request_sent, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        String roomName = getArguments() != null ? getArguments().getString("roomName", "") : "";
        TimeSlot slot = BookingStore.getSelectedSlot();

        ((TextView) view.findViewById(R.id.sentRoom)).setText(roomName);
        ((TextView) view.findViewById(R.id.sentWhen)).setText(
                slot.getDate() + ", " + slot.rangeText());
        Ui.styleStatus(view.findViewById(R.id.sentStatus), Booking.Status.PENDING);

        view.findViewById(R.id.viewBookingsButton).setOnClickListener(v ->
                NavHostFragment.findNavController(this).navigate(R.id.action_sent_to_bookings));
    }
}
