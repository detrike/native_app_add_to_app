package com.example.mynativeapp;

import androidx.annotation.NonNull;
import io.flutter.embedding.android.FlutterActivity;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.plugin.common.MethodChannel;

public class MyFlutterActivity extends FlutterActivity {
    private static final String CHANNEL = "com.example.mynativeapp/channel";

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
    }
}
