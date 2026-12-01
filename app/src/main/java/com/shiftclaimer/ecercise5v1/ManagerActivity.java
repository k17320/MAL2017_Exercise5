package com.shiftclaimer.ecercise5v1;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;
import java.util.HashSet;

/** Manager home: toolbar, bottom tabs (Rooms / Book / Requests / My bookings) and the manager graph. */
public class ManagerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manager);

        NavHostFragment host = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        NavController navController = host.getNavController();

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);

        NavSetup.attach(this, toolbar, navController, bottomNav,
                new HashSet<>(Arrays.asList(
                        R.id.managerRoomsFragment,
                        R.id.managerBookFragment,
                        R.id.managerRequestsFragment,
                        R.id.managerMyBookingsFragment)));
    }
}
