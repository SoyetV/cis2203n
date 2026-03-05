package com.example.hellocampus;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Counter variables
    private int mCounter = 0;
    private TextView counterDisplay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Set Action Bar Title with Student ID
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("ID: 1234567");
        }

        // --- Part 1: Department + Chairwoman ---
        Button myButton = findViewById(R.id.btnChangeName);
        final TextView myText = findViewById(R.id.tvDepartment);

        myButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                myText.setText("Dr. Jane Doe"); // Replace with actual chairwoman’s name
            }
        });

        // --- Part 2: Counter + Lifecycle ---
        counterDisplay = findViewById(R.id.tvCounter);
        Button btnIncrement = findViewById(R.id.btnIncrement);

        // Initialize counter display
        counterDisplay.setText(String.valueOf(mCounter));

        // Increment button logic
        btnIncrement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mCounter++;
                counterDisplay.setText(String.valueOf(mCounter));
            }
        });
    }

    // Save state before rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("COUNT_KEY", mCounter);
    }

    // Restore state after rotation
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        mCounter = savedInstanceState.getInt("COUNT_KEY");
        counterDisplay.setText(String.valueOf(mCounter));
    }
}
