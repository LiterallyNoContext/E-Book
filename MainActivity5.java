package com.barboza.barboza_ebook;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void home(View v) {
        Intent i = new Intent(this, MainActivity.class);
        startActivity(i);
        Toast.makeText(this, "Home page", Toast.LENGTH_LONG).show();
    }
    public void next(View v) {
        Intent i = new Intent(this, MainActivity6.class);
        startActivity(i);
        Toast.makeText(this, "Page 5", Toast.LENGTH_LONG).show();
    }

    public void back(View v) {
        Intent i = new Intent(this, MainActivity4.class);
        startActivity(i);
        Toast.makeText(this, "Page 3", Toast.LENGTH_LONG).show();
    }
}