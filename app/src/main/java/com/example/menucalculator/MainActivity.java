package com.example.menucalculator;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
        tvResult = findViewById(R.id.tvResult);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();


        if (id == R.id.menuClear) {
            etNum1.setText("");
            etNum2.setText("");
            tvResult.setText("");
            return true;
        }

        String s1 = etNum1.getText().toString().trim();
        String s2 = etNum2.getText().toString().trim();


        if (!isValidNumber(s1) || !isValidNumber(s2)) {
            tvResult.setText("שגיאה: יש להזין מספרים תקינים בשני השדות");
            return true;
        }

        double num1 = Double.parseDouble(s1);
        double num2 = Double.parseDouble(s2);
        double result;

        if (id == R.id.menuAdd) {
            result = num1 + num2;
            tvResult.setText(num1 + " + " + num2 + " = " + result);
            return true;
        } else if (id == R.id.menuSub) {
            result = num1 - num2;
            tvResult.setText(num1 + " - " + num2 + " = " + result);
            return true;
        } else if (id == R.id.menuMul) {
            result = num1 * num2;
            tvResult.setText(num1 + " * " + num2 + " = " + result);
            return true;
        } else if (id == R.id.menuDiv) {
            if (num2 == 0) {
                tvResult.setText("שגיאה: לא ניתן לחלק באפס");
            } else {
                result = num1 / num2;
                tvResult.setText(num1 + " / " + num2 + " = " + result);
            }
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
    private boolean isValidNumber(String s) {
        if (s.isEmpty()) {
            return false;
        }

        int start = 0;
        if (s.charAt(0) == '-') {
            if (s.length() == 1) {
                return false;
            }
            start = 1;
        }


        if (s.charAt(start) == '.' || s.charAt(s.length() - 1) == '.') {
            return false;
        }
        if (s.charAt(start) == '0' && s.length() > start + 1 && s.charAt(start + 1) != '.') {
            return false;
        }

        boolean hasDot = false;
        boolean hasDigit = false;

        for (int i = start; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '.') {
                if (hasDot) {
                    return false;
                }
                hasDot = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            } else {
                return false;
            }
        }

        return hasDigit;
    }
}

