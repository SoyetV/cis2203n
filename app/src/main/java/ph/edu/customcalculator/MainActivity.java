package ph.edu.customcalculator;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ListView;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private double operandA = 0;
    private double operandB = 0;
    private String operator = "";
    private boolean operatorPressed = false;

    // History log
    private ArrayList<String> historyList;
    private ArrayAdapter<String> historyAdapter;
    private ListView lvHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        lvHistory = findViewById(R.id.lvHistory);

        // Initialize history
        historyList = new ArrayList<>();
        historyAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, historyList);
        lvHistory.setAdapter(historyAdapter);

        // Number buttons
        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);
        Button btn3 = findViewById(R.id.btn3);
        Button btn4 = findViewById(R.id.btn4);
        Button btn5 = findViewById(R.id.btn5);
        Button btn6 = findViewById(R.id.btn6);
        Button btn7 = findViewById(R.id.btn7);
        Button btn8 = findViewById(R.id.btn8);
        Button btn9 = findViewById(R.id.btn9);
        Button btn0 = findViewById(R.id.btn0);

        // Operator buttons
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnSub = findViewById(R.id.btnSub);
        Button btnMul = findViewById(R.id.btnMul);
        Button btnDiv = findViewById(R.id.btnDiv);
        Button btnPow = findViewById(R.id.btnPow);

        // Other buttons
        Button btnEqual = findViewById(R.id.btnEqual);
        Button btnClear = findViewById(R.id.btnClear);
        Button btnBackspace = findViewById(R.id.btnBackspace);
        Button btnDot = findViewById(R.id.btnDot);
        Button btnPercent = findViewById(R.id.btnPercent);

        // Number button listeners
        btn0.setOnClickListener(v -> appendNumber("0"));
        btn1.setOnClickListener(v -> appendNumber("1"));
        btn2.setOnClickListener(v -> appendNumber("2"));
        btn3.setOnClickListener(v -> appendNumber("3"));
        btn4.setOnClickListener(v -> appendNumber("4"));
        btn5.setOnClickListener(v -> appendNumber("5"));
        btn6.setOnClickListener(v -> appendNumber("6"));
        btn7.setOnClickListener(v -> appendNumber("7"));
        btn8.setOnClickListener(v -> appendNumber("8"));
        btn9.setOnClickListener(v -> appendNumber("9"));

        // Operator button listeners
        btnAdd.setOnClickListener(v -> setOperator("+"));
        btnSub.setOnClickListener(v -> setOperator("-"));
        btnMul.setOnClickListener(v -> setOperator("*"));
        btnDiv.setOnClickListener(v -> setOperator("/"));
        btnPow.setOnClickListener(v -> setOperator("^"));

        // Equals button
        btnEqual.setOnClickListener(v -> calculateResult());

        // Clear button
        btnClear.setOnClickListener(v -> {
            operandA = 0;
            operandB = 0;
            operator = "";
            operatorPressed = false;
            tvDisplay.setText("0");
            historyList.clear();
            historyAdapter.notifyDataSetChanged();
        });

        // Backspace button
        btnBackspace.setOnClickListener(v -> {
            String current = tvDisplay.getText().toString();
            if (current.length() > 1) {
                tvDisplay.setText(current.substring(0, current.length() - 1));
            } else {
                tvDisplay.setText("0");
            }
        });

        // Decimal button
        btnDot.setOnClickListener(v -> {
            String current = tvDisplay.getText().toString();
            if (!current.contains(".")) {
                tvDisplay.append(".");
            }
        });

        // Percent button
        btnPercent.setOnClickListener(v -> {
            try {
                double current = Double.parseDouble(tvDisplay.getText().toString());
                double result = current / 100.0;
                tvDisplay.setText(String.valueOf(result));
                addToHistory(current + " % = " + result);
            } catch (NumberFormatException e) {
                tvDisplay.setText("Error");
            }
        });
    }

    // Append number to display
    private void appendNumber(String num) {
        String current = tvDisplay.getText().toString();
        if (operatorPressed) {
            tvDisplay.setText(num);
            operatorPressed = false;
        } else if (current.equals("0") || current.equals("Error") || current.equals("Cannot divide by zero")) {
            tvDisplay.setText(num);
        } else {
            tvDisplay.append(num);
        }
    }

    // Set operator
    private void setOperator(String op) {
        try {
            operandA = Double.parseDouble(tvDisplay.getText().toString());
            operator = op;
            operatorPressed = true; // flag set, but keep number visible
        } catch (NumberFormatException e) {
            tvDisplay.setText("Error");
        }
    }

    // Calculate result
    private void calculateResult() {
        try {
            operandB = Double.parseDouble(tvDisplay.getText().toString());
            double result = 0;

            switch (operator) {
                case "+": result = operandA + operandB; break;
                case "-": result = operandA - operandB; break;
                case "*": result = operandA * operandB; break;
                case "/":
                    if (operandB == 0) {
                        tvDisplay.setText("Cannot divide by zero");
                        return;
                    }
                    result = operandA / operandB;
                    break;
                case "^": result = Math.pow(operandA, operandB); break;
                default: tvDisplay.setText("Error"); return;
            }

            tvDisplay.setText(String.valueOf(result));
            addToHistory(operandA + " " + operator + " " + operandB + " = " + result);

        } catch (NumberFormatException e) {
            tvDisplay.setText("Error");
        }
    }

    // Add entry to history
    private void addToHistory(String entry) {
        historyList.add(entry);
        historyAdapter.notifyDataSetChanged();
    }

    // 🔹 Save state before rotation
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("display", tvDisplay.getText().toString());
        outState.putDouble("operandA", operandA);
        outState.putDouble("operandB", operandB);
        outState.putString("operator", operator);
        outState.putBoolean("operatorPressed", operatorPressed);
        outState.putStringArrayList("history", historyList);
    }

    // 🔹 Restore state after rotation
    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        tvDisplay.setText(savedInstanceState.getString("display", "0"));
        operandA = savedInstanceState.getDouble("operandA", 0);
        operandB = savedInstanceState.getDouble("operandB", 0);
        operator = savedInstanceState.getString("operator", "");
        operatorPressed = savedInstanceState.getBoolean("operatorPressed", false);

        ArrayList<String> restoredHistory = savedInstanceState.getStringArrayList("history");
        if (restoredHistory != null) {
            historyList.clear();
            historyList.addAll(restoredHistory);
            historyAdapter.notifyDataSetChanged();
        }
    }
}
