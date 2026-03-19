package com.example.echoapp;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EchoActivity extends AppCompatActivity {

    private static final String TAG = "EchoActivityLog";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_echo);

        Log.d(TAG, "onCreate: EchoActivity has started.");

        // Retrieve the message sent from InputActivity
        String message = getIntent().getStringExtra("USER_MESSAGE");

        Log.d(TAG, "Received message: " + message);

        TextView tvEcho = findViewById(R.id.tvEcho);

        if (message != null) {
            tvEcho.setText(message);
        } else {
            tvEcho.setText("No message received.");
        }
    }
}