
package com.example.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class MyReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String filename = intent.getStringExtra("filename");

        if ("com.example.STATIC_BROADCAST"
                .equals(intent.getAction())) {

            context.getSharedPreferences("broadcast",
                            Context.MODE_PRIVATE)
                    .edit()
                    .putString("filename", filename)
                    .apply();

            Toast.makeText(context,
                    "정적 Receiver : " + filename,
                    Toast.LENGTH_LONG).show();
        }
    }
}
