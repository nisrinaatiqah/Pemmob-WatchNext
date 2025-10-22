package com.example.watchnext;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MovieDetailActivity extends AppCompatActivity {

    private ImageView imgPoster;
    private TextView txtTitle, txtDesc, txtRating, txtYear, txtActors;
    private Button btnWatch;
    private String trailerUrl;
    private String watchUrl;
    private String title;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_movie_detail);

        // Hubungkan dengan komponen di XML
        imgPoster = findViewById(R.id.imgPoster);
        txtTitle = findViewById(R.id.txtTitle);
        txtDesc = findViewById(R.id.txtDesc);
        txtRating = findViewById(R.id.txtRating);
        txtYear = findViewById(R.id.txtYear);
        txtActors = findViewById(R.id.txtActors);
        btnWatch = findViewById(R.id.btnWatch);

        // Ambil data dari Intent
        Intent intent = getIntent();
        title = intent.getStringExtra("title");
        String desc = intent.getStringExtra("desc");
        String rating = intent.getStringExtra("rating");
        String year = intent.getStringExtra("year");
        String actors = intent.getStringExtra("actors");
        int imageRes = intent.getIntExtra("image", 0);
        trailerUrl = intent.getStringExtra("trailer");
        watchUrl = intent.getStringExtra("watch");

        // Set ke tampilan
        txtTitle.setText(title != null ? title : "Judul tidak tersedia");
        txtDesc.setText(desc != null ? desc : "Deskripsi tidak tersedia");
        txtRating.setText(rating != null ? rating : "⭐ N/A");
        txtYear.setText(year != null ? year : "📅 -");
        txtActors.setText(actors != null ? "🎭 " + actors : "🎭 Tidak diketahui");

        if (imageRes != 0) {
            imgPoster.setImageResource(imageRes);
        } else {
            imgPoster.setImageResource(R.drawable.placeholder);
        }

        // Tombol Watch (pakai OnClickListener)
        btnWatch.setOnClickListener(v -> {
            if (watchUrl != null && !watchUrl.isEmpty()) {
                Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(watchUrl));
                startActivity(i);
            } else {
                Toast.makeText(this, "Link streaming tidak tersedia", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Tombol Trailer (pakai onClick di XML)
    public void playTrailer(View view) {
        if (trailerUrl != null && !trailerUrl.isEmpty()) {
            Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(trailerUrl));
            startActivity(i);
        } else {
            Toast.makeText(this, "Trailer tidak tersedia", Toast.LENGTH_SHORT).show();
        }
    }
}
