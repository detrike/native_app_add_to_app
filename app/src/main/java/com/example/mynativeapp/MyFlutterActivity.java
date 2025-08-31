package com.example.mynativeapp;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;

public class MyFlutterActivity extends FlutterActivity {
    private static final String CHANNEL = "com.example.mynativeapp/channel";
    private static final String CHANNEL_PREFS = "com.mynativeapp/prefs";
    @Override
    public void configureFlutterEngine(@NonNull FlutterEngine flutterEngine) {
        super.configureFlutterEngine(flutterEngine);

        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL)
                .setMethodCallHandler((call, result) -> {
                    if (call.method.equals("closeFlutter")) {
                        finish();
                        result.success(null);
                    } else {
                        result.notImplemented();
                    }
                });

        // Channel for SharedPreferences
        SharedPreferences prefs = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);

        new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), CHANNEL_PREFS)
                .setMethodCallHandler((call, result) -> {
                    if (call.method.equals("getPref")) {
                        String key = call.argument("key");
                        String value = prefs.getString(key, null);
                        result.success(value);
                    } else if (call.method.equals("setPref")) {
                        String key = call.argument("key");
                        String value = call.argument("value");
                        prefs.edit().putString(key, value).apply();
                        result.success(null);
                    } else {
                        result.notImplemented();
                    }
                });
    }
}
