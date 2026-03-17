package com.example.boxmodelxmllayouts;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.graphics.Color;
import com.example.boxmodelxmllayouts.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private static final String WALL_COLOR = "blue";
    private static final String STUDENT_ID = "123456";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnSubmit.setOnClickListener(v -> validateLogin());
    }

    private void validateLogin() {
        String enteredId       = binding.etStudentId.getText().toString();
        String enteredPassword = binding.etPassword.getText().toString();

        String lastTwoDigits   = STUDENT_ID.substring(STUDENT_ID.length() - 2);
        String correctPassword = WALL_COLOR + lastTwoDigits;

        boolean idMatches       = enteredId.equals(STUDENT_ID);
        boolean passwordMatches = enteredPassword.equals(correctPassword);

        if (idMatches && passwordMatches) {
            binding.tvResult.setText("✓ Access Granted");
            binding.tvResult.setTextColor(Color.parseColor("#2E7D32"));
        } else if (!idMatches) {
            binding.tvResult.setText("✗ Student ID not recognised");
            binding.tvResult.setTextColor(Color.parseColor("#C62828"));
        } else {
            binding.tvResult.setText("✗ Wrong password");
            binding.tvResult.setTextColor(Color.parseColor("#C62828"));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}