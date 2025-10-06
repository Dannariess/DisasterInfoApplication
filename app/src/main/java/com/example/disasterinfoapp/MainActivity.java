package com.example.disasterinfoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SetupUIComponents();
        clickListener();
    }

    private void SetupUIComponents() {
        view = findViewById(R.id.viewmap);
    }

    private void clickListener() {
        view.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, map.class);
            startActivity(intent);
        });
    }
}