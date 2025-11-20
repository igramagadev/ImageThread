package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button button;
    private ImageView imageView;
    private String[] imageUrls = {
            "https://www.fonstola.ru/pic/202003/1920x1080/fonstola.ru_376107.jpg",
            "https://i.ytimg.com/vi/4PUhM01PZf8/maxresdefault.jpg",
            "https://i.etsystatic.com/24419106/r/il/e571b0/2440722344/il_1588xN.2440722344_gi2c.jpg"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        button = findViewById(R.id.downloadButton);
        imageView = findViewById(R.id.image);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String imageUrl = imageUrls[0];
                ImageDownloadThread downloadThread = new ImageDownloadThread(imageUrl, imageView);
                downloadThread.start();
            }
        });
    }
}