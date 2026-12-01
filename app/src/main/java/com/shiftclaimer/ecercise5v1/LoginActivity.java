package com.shiftclaimer.ecercise5v1;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/**
 * Login screen.
 * After validation, "Log in as employee" opens the Employee screens
 *  "Log in as manager" opens the Manager screens (role-based access).
 */
public class LoginActivity extends AppCompatActivity {

    private static final int MIN_PASSWORD_LENGTH = 6;

    private TextInputLayout emailLayout;
    private TextInputLayout passwordLayout;
    private TextInputEditText emailInput;
    private TextInputEditText passwordInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailLayout = findViewById(R.id.emailLayout);
        passwordLayout = findViewById(R.id.passwordLayout);
        emailInput = findViewById(R.id.emailInput);
        passwordInput = findViewById(R.id.passwordInput);
        MaterialButton employeeButton = findViewById(R.id.loginEmployeeButton);
        MaterialButton managerButton = findViewById(R.id.loginManagerButton);

        employeeButton.setOnClickListener(v -> attemptLogin(BookingStore.Role.EMPLOYEE));
        managerButton.setOnClickListener(v -> attemptLogin(BookingStore.Role.MANAGER));
    }

    private void attemptLogin(BookingStore.Role role) {
        emailLayout.setError(null);
        passwordLayout.setError(null);

        String email = readText(emailInput);
        String password = readText(passwordInput);
        boolean valid = true;

        // Inline errors support error prevention and recovery
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError(getString(R.string.error_email));
            valid = false;
        }
        if (password.length() < MIN_PASSWORD_LENGTH) {
            passwordLayout.setError(getString(R.string.error_password));
            valid = false;
        }
        if (!valid) {
            return;
        }

        BookingStore.setRole(role);
        Class<?> destination = (role == BookingStore.Role.EMPLOYEE) ? MainActivity.class : ManagerActivity.class;
        startActivity(new Intent(this, destination));
        finish();
    }

    private String readText(TextInputEditText input) {
        return input.getText() == null ? "" : input.getText().toString().trim();
    }
}
