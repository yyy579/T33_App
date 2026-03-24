package com.example.t33;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // חיבור לקובץ העיצוב
        setContentView(R.layout.activity_main);

        // --- הגדרת כפתור T3 ---
        Button btnT3 = findViewById(R.id.btnT3);
        btnT3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // פעולה פשוטה: הצגת הודעה
                Toast.makeText(MainActivity.this, "T33 Script is Running!", Toast.LENGTH_SHORT).show();
            }
        });

        // --- הגדרת כפתור T4 ---
        Button btnT4 = findViewById(R.id.btnT4);
        btnT4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // פעולה: פתיחת דפדפן לאתר גוגל
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"));
                startActivity(browserIntent);

                // הודעה למשתמש
                Toast.makeText(MainActivity.this, "Opening Browser...", Toast.LENGTH_SHORT).show();
            }
        });
    }
}