package com.example.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    @SuppressLint({"MissingInflatedId", "SetTextI18n"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText arrayInput = findViewById(R.id.arrayInput);
        Button btnSort = findViewById(R.id.btnSort);
        Button btnReset = findViewById(R.id.btnReset);
        TextView tvSortedArray = findViewById(R.id.tvSortedArray);
        TextView tvMax = findViewById(R.id.tvMax);
        TextView tvMin = findViewById(R.id.tvMin);
        TextView tvMedian = findViewById(R.id.tvMedian);
        TextView tvNullCount = findViewById(R.id.tvNullCount);

        btnSort.setOnClickListener(v -> {
            String inputText = arrayInput.getText().toString().trim();
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Please enter some numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            String[] parts = inputText.split(",");
            Integer[] numbers = new Integer[parts.length];
            int nullCount = 0;

            for (int i = 0; i < parts.length; i++) {
                String trimmed = parts[i].trim();
                if (trimmed.isEmpty()) {
                    numbers[i] = null;
                    nullCount++;
                } else {
                    try {
                        numbers[i] = Integer.parseInt(trimmed);
                    } catch (NumberFormatException e) {
                        numbers[i] = null;
                        nullCount++;
                    }
                }
            }

            for (int i = 0; i < numbers.length - 1; i++) {
                for (int j = 0; j < numbers.length - 1 - i; j++) {
                    if (numbers[j] == null && numbers[j + 1] != null) {
                        Integer temp = numbers[j];
                        numbers[j] = numbers[j + 1];
                        numbers[j + 1] = temp;
                    } else if (numbers[j] != null && numbers[j + 1] != null && numbers[j] > numbers[j + 1]) {
                        Integer temp = numbers[j];
                        numbers[j] = numbers[j + 1];
                        numbers[j + 1] = temp;
                    }
                }
            }

            tvSortedArray.setText("Sorted Array: " + Arrays.toString(numbers));
            tvNullCount.setText("Null Values: " + nullCount);

            int validCount = numbers.length - nullCount;
            if (validCount > 0) {
                int min = numbers[0];
                int max = numbers[validCount - 1];
                double median;
                if (validCount % 2 == 0) {
                    median = (numbers[validCount / 2 - 1] + numbers[validCount / 2]) / 2.0;
                } else {
                    median = numbers[validCount / 2];
                }
                tvMax.setText("Max: " + max);
                tvMin.setText("Min: " + min);
                tvMedian.setText("Median: " + median);
            } else {
                tvMax.setText("Max: N/A");
                tvMin.setText("Min: N/A");
                tvMedian.setText("Median: N/A");
            }
        });

        btnReset.setOnClickListener(v -> {
            arrayInput.setText("");
            tvSortedArray.setText("Sorted Array: ");
            tvMax.setText("Max: ");
            tvMin.setText("Min: ");
            tvMedian.setText("Median: ");
            tvNullCount.setText("Null Values: ");
        });
    }
}