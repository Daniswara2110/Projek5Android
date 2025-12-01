package com.example.projek5android;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText editBilangan1, editBilangan2;
    public static final String EXTRA_HITUNG = "HITUNG";
    public static final String EXTRA_HASIL = "HASIL";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        editBilangan1 = findViewById(R.id.bilangan1);
        editBilangan2 = findViewById(R.id.bilangan2);

    }

    public void Tambah(View view) {
        int bil1 = Integer.parseInt(editBilangan1.getText().toString());
        int bil2 = Integer.parseInt(editBilangan2.getText().toString());
        int hasil = bil1 / bil2;
        openSecond( bil1+"/"+bil2,hasil);

    }

    public void Kurang(View view) {
        int bil1 = Integer.parseInt(editBilangan1.getText().toString());
        int bil2 = Integer.parseInt(editBilangan2.getText().toString());
        int hasil = bil1 / bil2;
        openSecond( bil1+"/"+bil2,hasil);

    }

    public void Kali(View view) {
        int bil1 = Integer.parseInt(editBilangan1.getText().toString());
        int bil2 = Integer.parseInt(editBilangan2.getText().toString());
        int hasil = bil1 / bil2;
        openSecond(bil1 + "/" + bil2, hasil);
    }

    public void Bagi(View view) {
        int bil1 = Integer.parseInt(editBilangan1.getText().toString());
        int bil2 = Integer.parseInt(editBilangan2.getText().toString());
        int hasil = bil1 / bil2;
        openSecond(bil1 + "/" + bil2, hasil);
    }

    private void openSecond(String hitung, double hasil) {
        Intent intent = new Intent(this, SecondActivity.class);
        intent.putExtra(EXTRA_HITUNG, hitung);
        intent.putExtra(EXTRA_HASIL, hasil);
        startActivity(intent);
    }



};
