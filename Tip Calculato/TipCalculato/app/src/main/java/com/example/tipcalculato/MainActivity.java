package com.example.tipcalculato;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText billAmount;
    EditText tipPercentage;
    Switch roundUp;
    TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.bill_amount);
        tipPercentage = findViewById(R.id.tip_percentage);
        roundUp = findViewById(R.id.round_up);
        tipResult = findViewById(R.id.tip_result);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        };

        billAmount.addTextChangedListener(watcher);
        tipPercentage.addTextChangedListener(watcher);

        roundUp.setOnCheckedChangeListener((buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {
        String billText = billAmount.getText().toString();
        String percentageText = tipPercentage.getText().toString();

        double bill = 0;
        double percentage = 0;

        try {
            bill = Double.parseDouble(billText);
        } catch (NumberFormatException e) {}

        try {
            percentage = Double.parseDouble(percentageText);
        } catch (NumberFormatException e) {}

        double tip = bill * percentage / 100;

        if (roundUp.isChecked()) {
            tip = Math.ceil(tip);
        }

        NumberFormat currencyFormat =
                NumberFormat.getCurrencyInstance(Locale.US);

        tipResult.setText("Tip Amount: " + currencyFormat.format(tip));
    }
}
