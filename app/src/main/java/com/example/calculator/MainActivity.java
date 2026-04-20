package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String operator = "";
    private double firstValue = Double.NaN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        GridLayout grid = findViewById(R.id.calculatorGrid);

        // Number Click Listener
        View.OnClickListener numberListener = v -> {
            Button b = (Button) v;
            if (currentInput.equals("0")) currentInput = "";
            currentInput += b.getText().toString();
            tvDisplay.setText(currentInput);
        };

        // Operator Click Listener
        View.OnClickListener opListener = v -> {
            Button b = (Button) v;
            if (!currentInput.isEmpty()) {
                firstValue = Double.parseDouble(currentInput);
                operator = b.getText().toString();
                currentInput = "";
                tvDisplay.setText("0");
            }
        };

        // Loop through the grid and assign listeners to buttons
        for (int i = 0; i < grid.getChildCount(); i++) {
            View v = grid.getChildAt(i);
            if (v instanceof Button) {
                Button b = (Button) v;
                String text = b.getText().toString();
                if (text.matches("[0-9.]")) {
                    b.setOnClickListener(numberListener);
                } else if (text.matches("[÷×+-]")) {
                    b.setOnClickListener(opListener);
                }
            }
        }

        // Specific Button Logic
        findViewById(R.id.btnBack).setOnClickListener(v -> {
            currentInput = "";
            firstValue = Double.NaN;
            tvDisplay.setText("0");
        });

        findViewById(R.id.btnEquals).setOnClickListener(v -> calculate());
    }

    private void calculate() {
        if (!Double.isNaN(firstValue) && !currentInput.isEmpty()) {
            double secondValue = Double.parseDouble(currentInput);
            double result = 0;
            switch (operator) {
                case "+": result = firstValue + secondValue; break;
                case "-": result = firstValue - secondValue; break;
                case "×": result = firstValue * secondValue; break;
                case "÷": result = (secondValue != 0) ? firstValue / secondValue : 0; break;
            }
            tvDisplay.setText(String.valueOf(result));
            currentInput = String.valueOf(result);
            firstValue = Double.NaN;
        }
    }
}