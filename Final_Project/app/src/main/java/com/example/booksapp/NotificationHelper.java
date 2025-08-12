package com.example.booksapp;

import android.content.Context;
import android.widget.Toast;
import com.google.android.material.snackbar.Snackbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

public class NotificationHelper {
    public static void showSuccess(Context context, CoordinatorLayout layout, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
        Snackbar.make(layout, message, Snackbar.LENGTH_LONG)
                .setBackgroundTint(0xFF4CAF50)
                .setTextColor(0xFFFFFFFF)
                .show();
    }

    public static void showError(Context context, CoordinatorLayout layout, String message) {
        Toast.makeText(context, message, Toast.LENGTH_LONG).show();
        Snackbar.make(layout, message, Snackbar.LENGTH_LONG)
                .setBackgroundTint(0xFFE53935)
                .setTextColor(0xFFFFFFFF)
                .show();
    }
}