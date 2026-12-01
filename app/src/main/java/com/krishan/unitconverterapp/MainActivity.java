package com.krishan.unitconverterapp;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.krishan.unitconverterapp.R;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText etValue;
    private Spinner spinnerConversion;
    private Button btnConvert;
    private TextView tvResult;

    private final DecimalFormat decimalFormat =
            new DecimalFormat("#.####", DecimalFormatSymbols.getInstance(Locale.US));

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etValue = findViewById(R.id.etValue);
        spinnerConversion = findViewById(R.id.spinnerConversion);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);

        setupSpinner();

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertUnits();
            }
        });
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.conversion_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerConversion.setAdapter(adapter);
    }

    private void convertUnits() {
        String inputText = etValue.getText().toString().trim();

        if (TextUtils.isEmpty(inputText)) {
            etValue.setError("Please enter a value");
            etValue.requestFocus();
            Toast.makeText(this, "Enter a value to convert", Toast.LENGTH_SHORT).show();
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputText);
        } catch (NumberFormatException e) {
            etValue.setError("Enter a valid number");
            etValue.requestFocus();
            Toast.makeText(this, "Invalid numeric input", Toast.LENGTH_SHORT).show();
            return;
        }

        etValue.setError(null);
        int selectedPosition = spinnerConversion.getSelectedItemPosition();
        String result = calculateConversion(inputValue, selectedPosition);
        tvResult.setText(result);
    }

    private String calculateConversion(double value, int conversionType) {
        double convertedValue;
        String unitLabel;

        switch (conversionType) {
            case 0: // Kilometer -> Meter
                convertedValue = value * 1000.0;
                unitLabel = "meters";
                break;
            case 1: // Celsius -> Fahrenheit
                convertedValue = (value * 9.0 / 5.0) + 32.0;
                unitLabel = "°F";
                break;
            case 2: // Kilogram -> Gram
                convertedValue = value * 1000.0;
                unitLabel = "grams";
                break;
            case 3: // Meter -> Kilometer
                convertedValue = value / 1000.0;
                unitLabel = "kilometers";
                break;
            case 4: // Fahrenheit -> Celsius
                convertedValue = (value - 32.0) * 5.0 / 9.0;
                unitLabel = "°C";
                break;
            case 5: // Gram -> Kilogram
                convertedValue = value / 1000.0;
                unitLabel = "kilograms";
                break;
            default:
                return "Invalid conversion";
        }

        if (convertedValue == 0) {
            convertedValue = 0.0;
        }

        return decimalFormat.format(convertedValue) + " " + unitLabel;
    }
}