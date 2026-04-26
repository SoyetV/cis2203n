package com.example.studentcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etStudentId: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        // BLANK 5: Call the parent onCreate — required to properly initialize the Activity
        super.onCreate(savedInstanceState)

        // NOTE: Original Java had a bug here — it called setContentView(activity_calculator)
        // in LoginActivity. Fixed to use activity_login.
        setContentView(R.layout.activity_login)

        etStudentId = findViewById(R.id.etStudentId)
        btnLogin    = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val studentId = etStudentId.text.toString().trim()

            if (studentId.isEmpty()) {
                Toast.makeText(this, "Please enter your Student ID", Toast.LENGTH_SHORT).show()
            } else {
                // BLANK 2: Target is CalculatorActivity::class.java
                val intent = Intent(this, CalculatorActivity::class.java)
                intent.putExtra("STUDENT_ID", studentId)

                // BLANK 3: startActivity(intent) — launches the Calculator screen
                startActivity(intent)
                finish()
            }
        }
    }
}
