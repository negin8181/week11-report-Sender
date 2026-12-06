
package com.example.sender;

import android.content.Intent;
import android.content.ComponentName;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    androidx.core.graphics.Insets bars =
                            insets.getInsets(
                                    WindowInsetsCompat.Type.systemBars());

                    v.setPadding(bars.left, bars.top,
                            bars.right, bars.bottom);

                    return insets;
                });

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        Button btnDynamic = findViewById(R.id.btnDynamic);
        Button btnStatic = findViewById(R.id.btnStatic);

        // 동적 Broadcasting
        btnDynamic.setOnClickListener(v -> {

            Intent intent = new Intent(
                    "com.example.FILE_DOWNLOADED");


            intent.putExtra("filename", "Kyungbok.png");

            sendBroadcast(intent);

            Toast.makeText(this,
                    "Dynamic Broadcast Sent",
                    Toast.LENGTH_LONG).show();
        });

        // 정적 Broadcasting
        btnStatic.setOnClickListener(v -> {

            Intent intent = new Intent(
                    "com.example.STATIC_BROADCAST");

            intent.setComponent(new ComponentName(
                    "com.example.receiver",
                    "com.example.receiver.MyReceiver"));

            intent.putExtra("filename", "경복대학교.png");

            sendBroadcast(intent);
        });
    }
}
