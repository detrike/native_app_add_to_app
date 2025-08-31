package com.example.mynativeapp;

import android.content.Intent;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;

public class MainActivity extends AppCompatActivity {

    //private static final String CHANNEL = "com.example.mynativeapp/channel";
    //private static final String CHANNEL_PREFS = "com.mynativeapp/prefs";
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        EditText usernameEt = findViewById(R.id.usernameEt);
        EditText passwordEt = findViewById(R.id.passwordEt);
        Button saveBtn = findViewById(R.id.saveBtn);

        // Save credentials to SharedPreferences
        saveBtn.setOnClickListener(v -> {
            String username = usernameEt.getText().toString();
            String password = passwordEt.getText().toString();

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("username", username);
            editor.putString("password", password);
            editor.apply();

//            Intent intent = new Intent(MainActivity.this, MyFlutterActivity.class);
//            startActivity(intent);

        });


        Button buttonGoFlutter = findViewById(R.id.openFlutterBtn);
        buttonGoFlutter.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, MyFlutterActivity.class);
            startActivity(intent);
        });
    }

}



