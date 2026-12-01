package com.shiftclaimer.ecercise5v1;

import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;

/** Small helpers for the coloured status tags (text + colour, never colour alone). */
final class Ui {

    static final int GREEN_BG = 0xFFC0DD97;
    static final int GREEN_TX = 0xFF27500A;
    static final int AMBER_BG = 0xFFFAC775;
    static final int AMBER_TX = 0xFF633806;
    static final int RED_BG = 0xFFF7C1C1;
    static final int RED_TX = 0xFF791F1F;

    private Ui() { }

    static void styleTag(TextView tag, String text, int background, int foreground) {
        GradientDrawable shape = new GradientDrawable();
        shape.setCornerRadius(16 * tag.getResources().getDisplayMetrics().density);
        shape.setColor(background);
        tag.setBackground(shape);
        tag.setTextColor(foreground);
        tag.setText(text);
    }

    static void styleStatus(TextView tag, Booking.Status status) {
        switch (status) {
            case APPROVED:
                styleTag(tag, tag.getContext().getString(R.string.status_approved), GREEN_BG, GREEN_TX);
                break;
            case REJECTED:
                styleTag(tag, tag.getContext().getString(R.string.status_rejected), RED_BG, RED_TX);
                break;
            case CANCEL_REQUESTED:
                styleTag(tag, tag.getContext().getString(R.string.status_cancel_requested), AMBER_BG, AMBER_TX);
                break;
            default:
                styleTag(tag, tag.getContext().getString(R.string.status_pending), AMBER_BG, AMBER_TX);
                break;
        }
    }
}
