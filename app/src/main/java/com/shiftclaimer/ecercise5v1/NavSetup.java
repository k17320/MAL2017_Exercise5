package com.shiftclaimer.ecercise5v1;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Set;

/** Shared navigation set-up for the Employee and Manager home screens. */
final class NavSetup {

    private NavSetup() { }

    static void attach(AppCompatActivity activity, MaterialToolbar toolbar, NavController nav,
                       BottomNavigationView bottomNav, Set<Integer> topLevelIds) {

        // "Log Out" button in the toolbar
        toolbar.inflateMenu(R.menu.menu_logout);
        toolbar.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.action_logout) {
                Intent intent = new Intent(activity, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                activity.startActivity(intent);
                return true;
            }
            return false;
        });

        // Bottom tabs are linked to the navigation graph (menu ids match destination ids)
        NavigationUI.setupWithNavController(bottomNav, nav);

        // Title follows the screen; tabs only show on top-level screens, others get a back arrow
        nav.addOnDestinationChangedListener((controller, destination, arguments) -> {
            toolbar.setTitle(destination.getLabel());
            boolean topLevel = topLevelIds.contains(destination.getId());
            bottomNav.setVisibility(topLevel ? View.VISIBLE : View.GONE);
            if (topLevel) {
                toolbar.setNavigationIcon((Drawable) null);
            } else {
                toolbar.setNavigationIcon(R.drawable.ic_back);
                toolbar.setNavigationOnClickListener(v -> nav.popBackStack());
            }
        });
    }
}
