package com.example.wordscounter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    private EditText txtInput;
    private Spinner spnMetric;
    private Button btnCount;
    private TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // links to your XML layout

        // Find UI elements by ID
        txtInput = findViewById(R.id.txtInput);
        spnMetric = findViewById(R.id.spnMetric);
        btnCount = findViewById(R.id.btnCount);
        txtResult = findViewById(R.id.txtResult);

        // Load spinner items from strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.metrics_array,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnMetric.setAdapter(adapter);

        // Create calculator object
        final TextMetricsCalculator calculator = new TextMetricsCalculator();

        // Button click listener
        btnCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String input = txtInput.getText().toString();

                // Validate input
                if (input == null || input.trim().isEmpty()) {
                    // ✅ Complete Toast call
                    Toast.makeText(MainActivity.this, getString(R.string.toast_empty), Toast.LENGTH_SHORT).show();
                    return;
                }

                String selected = spnMetric.getSelectedItem().toString();
                int result = 0;

                // Count metrics
                switch (selected) {
                    case "Sentences":
                        result = calculator.countSentences(input);
                        break;
                    case "Words":
                        result = calculator.countWords(input);
                        break;
                    case "Chars":
                        result = calculator.countChars(input);
                        break;
                    case "Numbers":
                        result = calculator.countNumbers(input);
                        break;
                }

                txtResult.setText(getString(R.string.result_label) + " " + result);
            }
        });
    }
}