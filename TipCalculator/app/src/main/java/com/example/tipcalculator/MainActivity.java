package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Tip Calculator: the tip updates automatically while the user types or flips the switch.
 */
public class MainActivity extends AppCompatActivity {

    // US format to match the design ($82.80)
    private final NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(Locale.US);

    private TextInputEditText billInput;
    private TextInputEditText tipInput;
    private MaterialSwitch roundUpSwitch;
    private TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            // ime() = the keyboard, so the fields can scroll above it
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        billInput = findViewById(R.id.bill_input);
        tipInput = findViewById(R.id.tip_input);
        roundUpSwitch = findViewById(R.id.round_up_switch);
        tipResult = findViewById(R.id.tip_result);

        // Recalculate on every change: typing in either field or flipping the switch
        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                updateTip();
            }
        };
        billInput.addTextChangedListener(watcher);
        tipInput.addTextChangedListener(watcher);
        roundUpSwitch.setOnCheckedChangeListener((button, isChecked) -> updateTip());

        updateTip();
    }

    private void updateTip() {
        double amount = TipCalculator.parseNumber(billInput.getText());
        double tipPercent = TipCalculator.parseNumber(tipInput.getText());
        double tip = TipCalculator.calculateTip(amount, tipPercent, roundUpSwitch.isChecked());
        tipResult.setText(getString(R.string.tip_amount, currencyFormat.format(tip)));
    }
}
