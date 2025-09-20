package com.example.gasolinecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.slider.Slider;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.appLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Button calculate = findViewById(R.id.calculateButton);

        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculate();
            }
        });
    }

    private void calculate() {
        // Find input views
        EditText distanceInput = findViewById(R.id.paramDistanceInput);
        EditText costPGalInput = findViewById(R.id.paramCostPGalInput);
        EditText miPGalInput = findViewById(R.id.paramMiPGalInput);
        CheckBox driverInput = findViewById(R.id.paramDriverInput);
        RadioGroup acInput = findViewById(R.id.paramACInputGroup);
        Spinner roadTypeInput = findViewById(R.id.paramRoadTypeInput);
        SeekBar speedInput = findViewById(R.id.paramSpeedInput);

        // Calculate input values

    }
}