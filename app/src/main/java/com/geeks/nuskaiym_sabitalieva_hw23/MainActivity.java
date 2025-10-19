package com.geeks.nuskaiym_sabitalieva_hw23;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    private TextView display;
    private HorizontalScrollView hsDisplay;
    private MaterialButton btnShowResult;

    private String current = "0";
    private Double operand = null;
    private Character op = null;
    private boolean startNew = true;
    private boolean lastWasEqual = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        display = findViewById(R.id.text_view);
        hsDisplay = findViewById(R.id.hsDisplay);
        btnShowResult = findViewById(R.id.btn_show_result);
        setDisplay(current);

        int[] digitIds = {
                R.id.btn_zero, R.id.btn_one, R.id.btn_two, R.id.btn_three,
                R.id.btn_four, R.id.btn_five, R.id.btn_six,
                R.id.btn_seven, R.id.btn_eight, R.id.btn_nine
        };
        View.OnClickListener digitListener = v -> {
            String d = ((MaterialButton) v).getText().toString();
            inputDigit(d);
        };
        for (int id : digitIds) findViewById(id).setOnClickListener(digitListener);

        findViewById(R.id.btn_dot).setOnClickListener(v -> inputDot());

        findViewById(R.id.btn_clear).setOnClickListener(v -> allClear());

        findViewById(R.id.btn_plus).setOnClickListener(v -> setOperation('+'));
        findViewById(R.id.btn_minus).setOnClickListener(v -> setOperation('-'));
        findViewById(R.id.btn_multy).setOnClickListener(v -> setOperation('*'));
        findViewById(R.id.btn_division).setOnClickListener(v -> setOperation('/'));

        findViewById(R.id.btn_equal).setOnClickListener(v -> evaluate());

        findViewById(R.id.btn_percent).setOnClickListener(v -> applyPercent());

        btnShowResult.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("result", current);
            startActivity(intent);
        });
    }


    private void inputDigit(String d) {
        if (startNew || lastWasEqual) {
            current = d.equals("0") ? "0" : d;
            startNew = false;
            lastWasEqual = false;
            hideResultButton();
        } else {
            if (current.equals("0")) current = d;
            else current += d;
        }
        setDisplay(current);
    }

    private void inputDot() {
        if (startNew || lastWasEqual) {
            current = "0.";
            startNew = false;
            lastWasEqual = false;
            hideResultButton();
        } else if (!current.contains(".")) {
            current += ".";
        }
        setDisplay(current);
    }

    private void allClear() {
        current = "0";
        operand = null;
        op = null;
        startNew = true;
        lastWasEqual = false;
        hideResultButton();
        setDisplay(current);
    }


    private void setOperation(char newOp) {
        if (op != null && !startNew) {
            evaluate();
        } else {
            operand = parseCurrent();
        }
        op = newOp;
        startNew = true;
        hideResultButton();
    }

    private void evaluate() {
        if (op == null || operand == null) {
            return;
        }
        double a = operand;
        double b = parseCurrent();
        Double res;

        try {
            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/':
                    if (b == 0.0) throw new ArithmeticException("Division by zero");
                    res = a / b; break;
                default:  res = b;
            }
        } catch (ArithmeticException e) {
            Toast.makeText(this, "Ошибка: деление на ноль", Toast.LENGTH_SHORT).show();
            allClear();
            return;
        }

        current = trimDouble(res);
        setDisplay(current);

        operand = null;
        op = null;
        startNew = true;
        lastWasEqual = true;
        showResultButton();
    }


    private void applyPercent() {
        double v = parseCurrent() / 100.0;
        current = trimDouble(v);
        setDisplay(current);
    }

    private void toggleSign() {
        if (current.equals("0")) return;
        if (current.startsWith("-")) current = current.substring(1);
        else current = "-" + current;
        setDisplay(current);
    }


    private double parseCurrent() {
        try {
            return Double.parseDouble(current);
        } catch (Exception e) {
            return 0.0;
        }
    }

    private String trimDouble(double v) {
        if (Math.rint(v) == v) {
            return String.valueOf((long) v);
        } else {
            String s = String.valueOf(v);
            return s;
        }
    }

    private void setDisplay(String s) {
        display.setText(s);
        if (hsDisplay != null) {
            hsDisplay.post(() -> hsDisplay.fullScroll(View.FOCUS_RIGHT));
        }
    }

    private void showResultButton() {
        if (btnShowResult != null) {
            btnShowResult.setVisibility(View.VISIBLE);
        }
    }

    private void hideResultButton() {
        if (btnShowResult != null) {
            btnShowResult.setVisibility(View.GONE);
        }
    }
}