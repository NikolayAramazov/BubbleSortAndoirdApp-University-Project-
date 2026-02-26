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
import androidx.appcompat.app.AppCompatActivity;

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
            String inputText = arrayInput.getText().toString();
            String [] parts = inputText.split(", ");
            Integer[] numbers = new Integer[parts.length];

            for (int i = 0; i < parts.length; i++) {
                String trimmed = parts[i].trim();
                if (trimmed.isEmpty()) {
                    numbers[i] = null;
                } else{
                    try {
                        numbers[i] = Integer.parseInt(trimmed);
                    }catch (NumberFormatException e) {
                        numbers[i] = null;
                    }
                }
            }

            for (int i = 0; i < numbers.length; i++){
                boolean swapped = false;
                for (int j = 0; j < numbers.length; j ++) {
                    if (numbers[j] != null && numbers[j + 1] != null && numbers[j] > numbers[j + 1]) {
                        int temp = numbers[j];
                        numbers[j] = numbers[j + 1];
                        numbers[j + 1] = temp;
                        swapped = true;
                    }
                }
                if (!swapped)
                    break;
            }
            tvSortedArray.setText("Sorted Array: " + Arrays.toString(numbers));
        });
    }
}