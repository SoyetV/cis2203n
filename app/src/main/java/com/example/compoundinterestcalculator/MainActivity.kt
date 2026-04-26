package com.example.compoundinterestcalculator

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    // Input views
    private lateinit var tilPrincipal: TextInputLayout
    private lateinit var etPrincipal: TextInputEditText
    private lateinit var tilRate: TextInputLayout
    private lateinit var etRate: TextInputEditText
    private lateinit var spinnerFrequency: Spinner
    private lateinit var tilTime: TextInputLayout
    private lateinit var etTime: TextInputEditText
    private lateinit var rbYears: RadioButton
    private lateinit var rbMonths: RadioButton

    // Buttons
    private lateinit var btnCalculate: MaterialButton
    private lateinit var btnClear: MaterialButton

    // Result views
    private lateinit var cardResults: CardView
    private lateinit var tvTotalAmount: TextView
    private lateinit var tvValuePrincipal: TextView
    private lateinit var tvValueInterest: TextView
    private lateinit var tvValueEAR: TextView

    // Compounding frequency options: label -> n value
    private val frequencyOptions = listOf(
        "Annually (1x/year)"      to 1,
        "Semi-Annually (2x/year)" to 2,
        "Quarterly (4x/year)"     to 4,
        "Monthly (12x/year)"      to 12,
        "Daily (365x/year)"       to 365
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupSpinner()
        setupButtons()
    }

    private fun initViews() {
        tilPrincipal      = findViewById(R.id.tilPrincipal)
        etPrincipal       = findViewById(R.id.etPrincipal)
        tilRate           = findViewById(R.id.tilRate)
        etRate            = findViewById(R.id.etRate)
        spinnerFrequency  = findViewById(R.id.spinnerFrequency)
        tilTime           = findViewById(R.id.tilTime)
        etTime            = findViewById(R.id.etTime)
        rbYears           = findViewById(R.id.rbYears)
        rbMonths          = findViewById(R.id.rbMonths)

        btnCalculate      = findViewById(R.id.btnCalculate)
        btnClear          = findViewById(R.id.btnClear)

        cardResults       = findViewById(R.id.cardResults)
        tvTotalAmount     = findViewById(R.id.tvTotalAmount)
        tvValuePrincipal  = findViewById(R.id.tvValuePrincipal)
        tvValueInterest   = findViewById(R.id.tvValueInterest)
        tvValueEAR        = findViewById(R.id.tvValueEAR)
    }

    private fun setupSpinner() {
        val labels = frequencyOptions.map { it.first }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, labels)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFrequency.adapter = adapter
    }

    private fun setupButtons() {
        btnCalculate.setOnClickListener { calculate() }
        btnClear.setOnClickListener { clearAll() }
    }

    /**
     * Validates inputs, computes compound interest, and displays results.
     *
     * Formula: A = P * (1 + r/n)^(n*t)
     *   A = total amount
     *   P = principal
     *   r = annual interest rate as decimal
     *   n = compounding frequency per year
     *   t = time in years
     *
     * Effective Annual Rate: EAR = (1 + r/n)^n - 1
     */
    private fun calculate() {
        // Clear previous errors
        tilPrincipal.error = null
        tilRate.error = null
        tilTime.error = null

        // --- Validate Principal ---
        val principalStr = etPrincipal.text.toString().trim()
        if (principalStr.isEmpty()) {
            tilPrincipal.error = "Principal is required"
            return
        }
        val principal = principalStr.toDoubleOrNull()
        if (principal == null || principal <= 0) {
            tilPrincipal.error = "Enter a valid positive amount"
            return
        }

        // --- Validate Rate ---
        val rateStr = etRate.text.toString().trim()
        if (rateStr.isEmpty()) {
            tilRate.error = "Interest rate is required"
            return
        }
        val ratePercent = rateStr.toDoubleOrNull()
        if (ratePercent == null || ratePercent <= 0) {
            tilRate.error = "Enter a valid positive rate"
            return
        }
        val r = ratePercent / 100.0

        // --- Compounding frequency ---
        val n = frequencyOptions[spinnerFrequency.selectedItemPosition].second.toDouble()

        // --- Validate Time ---
        val timeStr = etTime.text.toString().trim()
        if (timeStr.isEmpty()) {
            tilTime.error = "Time period is required"
            return
        }
        val timeInput = timeStr.toDoubleOrNull()
        if (timeInput == null || timeInput <= 0) {
            tilTime.error = "Enter a valid positive duration"
            return
        }

        // Convert months to years if needed
        val t: Double = if (rbMonths.isChecked) timeInput / 12.0 else timeInput

        // --- Compound Interest: A = P * (1 + r/n)^(n*t) ---
        val totalAmount   = principal * (1.0 + r / n).pow(n * t)
        val totalInterest = totalAmount - principal

        // --- Effective Annual Rate: EAR = (1 + r/n)^n - 1 ---
        val ear = (1.0 + r / n).pow(n) - 1.0

        displayResults(principal, totalAmount, totalInterest, ear)
    }

    private fun displayResults(
        principal: Double,
        totalAmount: Double,
        totalInterest: Double,
        ear: Double
    ) {
        val currencyFmt = NumberFormat.getCurrencyInstance(Locale("en", "PH"))
        val percentFmt  = NumberFormat.getPercentInstance().apply {
            minimumFractionDigits = 4
            maximumFractionDigits = 4
        }

        tvTotalAmount.text    = currencyFmt.format(totalAmount)
        tvValuePrincipal.text = currencyFmt.format(principal)
        tvValueInterest.text  = currencyFmt.format(totalInterest)
        tvValueEAR.text       = percentFmt.format(ear)

        // Animate results card in
        cardResults.visibility = View.VISIBLE
        cardResults.alpha = 0f
        cardResults.animate().alpha(1f).setDuration(400).start()
    }

    private fun clearAll() {
        etPrincipal.setText("")
        etRate.setText("")
        etTime.setText("")
        rbYears.isChecked = true
        spinnerFrequency.setSelection(0)

        tilPrincipal.error = null
        tilRate.error = null
        tilTime.error = null

        cardResults.visibility = View.GONE

        Toast.makeText(this, "Fields cleared", Toast.LENGTH_SHORT).show()
    }
}
