package com.example.echoapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class InputActivity extends AppCompatActivity {

    // TAG constant for Logcat filtering
    private static final String TAG = "InputActivityLog";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        Log.d(TAG, "onCreate: InputActivity has started.");

        EditText etMessage = findViewById(R.id.etMessage);
        Button btnSend    = findViewById(R.id.btnSend);
        Button btnShare   = findViewById(R.id.btnShare);

        // ── MAIN BUTTON: Explicit Intent ──────────────────────────────
        btnSend.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();

            Log.i(TAG, "Send button clicked. Message: " + message);

            if (message.isEmpty()) {
                Toast.makeText(this, "Please type a message first!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Pass the message to EchoActivity via Intent Extra
            Intent intent = new Intent(InputActivity.this, EchoActivity.class);
            intent.putExtra("USER_MESSAGE", message);
            startActivity(intent);
        });

        // ── BONUS BUTTON: Implicit Intent (share via SMS/Email) ───────
        btnShare.setOnClickListener(v -> {
            String message = etMessage.getText().toString().trim();

            Log.i(TAG, "Share button clicked. Message: " + message);

            if (message.isEmpty()) {
                Toast.makeText(this, "Please type a message first!", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, message);
            startActivity(Intent.createChooser(shareIntent, "Share via..."));
        });
    }
}