package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // declare variables
    ImageButton btnFacilities;
    ImageButton btnEvents;
    ImageButton btnClubs;
    ImageButton btnSupport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // assign button ids to variables
        btnFacilities = findViewById(R.id.imageButton_facilities);
        btnEvents = findViewById(R.id.imageButton_events);
        btnClubs = findViewById(R.id.imageButton_clubs);
        btnSupport = findViewById(R.id.imageButton_support);

        // listens for facilities button click
        btnFacilities.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // on click create an intent to the detail activity -> pass the content type
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("content_type", "facilities");
                startActivity(intent);
            }
        });

        // listens for events button click
        btnEvents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // on click create an intent to the detail activity -> pass the content type
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("content_type", "events");
                startActivity(intent);
            }
        });

        // listens for clubs button click
        btnClubs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // on click create an intent to the detail activity -> pass the content type
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("content_type", "clubs");
                startActivity(intent);
            }
        });

        // listens for support button click
        btnSupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // on click create an intent to the detail activity -> pass the content type
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("content_type", "support");
                startActivity(intent);
            }
        });
    }
}