package com.example.calculatorlogic;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView resultTextView;
    String currentInput = "";
    String operator = "";
    double firstNumber = 0;
    boolean isOperatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        resultTextView = findViewById(R.id.resultTextView);

        // Gắn sự kiện cho tất cả button
        int[] buttonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv,
                R.id.btnPercent, R.id.btnEqual, R.id.btnAC, R.id.btnPlusMinus, R.id.btnDot
        };

        for (int id : buttonIds) {
            Button btn = findViewById(id);
            if (btn != null) btn.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {
        Button button = (Button) v;
        String buttonText = button.getText().toString();

        switch (buttonText) {
            case "AC":
                currentInput = "";
                operator = "";
                firstNumber = 0;
                resultTextView.setText("0");
                break;

            case "+/-":
                if (!currentInput.isEmpty()) {
                    if (currentInput.startsWith("-")) {
                        currentInput = currentInput.substring(1);
                    } else {
                        currentInput = "-" + currentInput;
                    }
                    resultTextView.setText(currentInput);
                }
                break;

            case "+":
            case "-":
            case "X":
            case "/":
            case "%":
                if (!currentInput.isEmpty()) {
                    firstNumber = Double.parseDouble(currentInput);
                    operator = buttonText;
                    isOperatorPressed = true;
                }
                break;

            case "=":
                if (!currentInput.isEmpty() && !operator.isEmpty()) {
                    double secondNumber = Double.parseDouble(currentInput);
                    double result = calculate(firstNumber, secondNumber, operator);
                    resultTextView.setText(String.valueOf(result));

                    // reset để tiếp tục tính tiếp
                    currentInput = String.valueOf(result);
                    operator = "";
                    isOperatorPressed = false;
                }
                break;

            case ",":
            case ".":
                if (!currentInput.contains(".")) {
                    if (currentInput.isEmpty()) {
                        currentInput = "0.";
                    } else {
                        currentInput += ".";
                    }
                    resultTextView.setText(currentInput);
                }
                break;

            default: // các số
                if (isOperatorPressed) {
                    currentInput = "";
                    isOperatorPressed = false;
                }
                currentInput += buttonText;
                resultTextView.setText(currentInput);
                break;
        }
    }

    private double calculate(double a, double b, String op) {
        switch (op) {
            case "+": return a + b;
            case "-": return a - b;
            case "X": return a * b;
            case "/": return b != 0 ? a / b : 0;
            case "%": return a % b;
            default: return 0;
        }
    }
}
