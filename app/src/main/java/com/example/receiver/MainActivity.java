
package com.example.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView textView;
    private SharedPreferences preferences;

    private final BroadcastReceiver dynamicReceiver =
            new BroadcastReceiver() {

                @Override
                public void onReceive(Context context, Intent intent) {

                    String filename =
                            intent.getStringExtra("filename");

                    preferences.edit()
                            .putString("filename", filename)
                            .apply();

                    textView.setText(filename);

                    android.util.Log.d("BroadcastTest",
                            "Dynamic received: " + filename);

                    Toast.makeText(context,
                            "동적 Receiver : FILE_DOWNLOADED\n"
                                    + filename,
                            Toast.LENGTH_LONG).show();
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    androidx.core.graphics.Insets bars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars());

                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        textView = findViewById(R.id.textView);

        preferences = getSharedPreferences(
                "broadcast", MODE_PRIVATE);

        IntentFilter filter = new IntentFilter(
                "com.example.FILE_DOWNLOADED");

        ContextCompat.registerReceiver(
                this,
                dynamicReceiver,
                filter,
                ContextCompat.RECEIVER_EXPORTED);
    }

    @Override
    protected void onResume() {
        super.onResume();

        textView.setText(preferences.getString(
                "filename",
                "방송 수신 프로그램 입니다"));
    }

    @Override
    protected void onDestroy() {
        unregisterReceiver(dynamicReceiver);
        super.onDestroy();
    }
}
