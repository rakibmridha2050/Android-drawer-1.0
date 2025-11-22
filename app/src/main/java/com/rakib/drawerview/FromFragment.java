package com.rakib.drawerview;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class FromFragment extends Fragment {

    EditText username, userPass;
    Button btnSubmit;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout
        View view = inflater.inflate(R.layout.fragment_from, container, false);

        // Initialize UI components
        username = view.findViewById(R.id.editTextName);
        userPass = view.findViewById(R.id.editTextPassword);
        btnSubmit = view.findViewById(R.id.buttonLogin);

        // Button click listener
        btnSubmit.setOnClickListener(v -> {
            String name = username.getText().toString().trim();
            String pass = userPass.getText().toString().trim();

            Toast.makeText(getContext(), "Name: " + name + "\nPassword: " + pass, Toast.LENGTH_SHORT).show();

            // Simple validation
            if (name.isEmpty()) {
                username.setError("Enter your name");
            } else if (pass.isEmpty()) {
                userPass.setError("Enter your password");
            } else {
                // Action after login click
                // Example: show message or send data to another fragment/activity
            }
        });

        return view;
    }
}
