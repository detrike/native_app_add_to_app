package com.example.mynativeapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;

public class MainActivity extends AppCompatActivity {

    private static final String CHANNEL = "com.example.mynativeapp/channel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonGoFlutter = findViewById(R.id.openFlutterBtn);
        buttonGoFlutter.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, MyFlutterActivity.class);
            startActivity(intent);
        });
    }
}



