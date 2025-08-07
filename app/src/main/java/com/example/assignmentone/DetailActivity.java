package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView; // Added import

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.List;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // assign view ids to a variable
        View headingImageView = findViewById(R.id.imageView_heading);
        TextView headingTextView = findViewById(R.id.textView_heading);
        TextView titleTextView = findViewById(R.id.textView_title);
        TextView contentTextView = findViewById(R.id.textView_content);

        // get the content type from the intent
        Intent intent = getIntent();
        String contentType = intent.getStringExtra("content_type");

        // list of content types
        List<String> content = Arrays.asList("facilities", "events", "clubs", "support");

        // get the index of the content type
        int i = content.indexOf(contentType);

        // get the content from the string arrays
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] details = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);

        // set the content based on the index
        headingImageView.setBackgroundResource(getResources().getIdentifier(images[i], "drawable", getPackageName()));
        headingTextView.setText(contentType);
        titleTextView.setText(titles[i]);
        contentTextView.setText(details[i]);

    }
}