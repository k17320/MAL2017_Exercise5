package com.shiftclaimer.ecercise5v1;

import androidx.fragment.app.FragmentActivity;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/** Shows a Material date picker followed by a time picker and returns the chosen TimeSlot. */
final class PickerHelper {

    interface OnSlotPicked {
        void onPicked(TimeSlot slot);
    }

    private PickerHelper() { }

    static void pickDateTime(FragmentActivity activity, TimeSlot current, OnSlotPicked callback) {
        MaterialDatePicker<Long> datePicker = MaterialDatePicker.Builder.datePicker()
                .setTitleText(R.string.pick_date)
                .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                .build();

        datePicker.addOnPositiveButtonClickListener(selection -> {
            SimpleDateFormat format = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
            format.setTimeZone(TimeZone.getTimeZone("UTC"));
            String date = format.format(new Date(selection));

            MaterialTimePicker timePicker = new MaterialTimePicker.Builder()
                    .setTimeFormat(TimeFormat.CLOCK_12H)
                    .setHour(current.getHour())
                    .setMinute(current.getMinute())
                    .setTitleText(R.string.pick_time)
                    .build();
            timePicker.addOnPositiveButtonClickListener(v ->
                    callback.onPicked(new TimeSlot(date, timePicker.getHour(), timePicker.getMinute())));
            timePicker.show(activity.getSupportFragmentManager(), "time_picker");
        });
        datePicker.show(activity.getSupportFragmentManager(), "date_picker");
    }
}
