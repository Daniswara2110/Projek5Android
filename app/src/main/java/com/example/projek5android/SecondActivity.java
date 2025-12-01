package com.example.projek5android;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView textHasil;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        textHasil = findViewById(R.id.textHasil);

        Intent intent = getIntent();

        // Ambil hasil perhitungan dari MainActivity
        if (intent.hasExtra(MainActivity.EXTRA_HASIL)) {
            double hasil = intent.getDoubleExtra(MainActivity.EXTRA_HASIL, 0);
            textHasil.setText(String.valueOf(hasil));
        } else {
            textHasil.setText("0");
        }
    }
}
