package com.example.watchnext;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerHorizontal, recyclerVertical;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Setup Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        recyclerHorizontal = findViewById(R.id.recyclerHorizontal);
        recyclerVertical = findViewById(R.id.recyclerVertical);

        // 🔹 Ambil data film
        List<Movie> movieList = getMovies();

        // 🔹 Listener klik item
        MovieAdapter.OnItemClickListener listener = movie -> {
            Intent intent = new Intent(MainActivity.this, MovieDetailActivity.class);
            intent.putExtra("title", movie.getTitle());
            intent.putExtra("image", movie.getImageRes());
            intent.putExtra("desc", movie.getDesc());
            intent.putExtra("rating", movie.getRating());
            intent.putExtra("year", movie.getYear());
            intent.putExtra("actors", movie.getActors());
            intent.putExtra("trailer", movie.getTrailerUrl());
            intent.putExtra("watch", movie.getWatchUrl());
            startActivity(intent);
        };

        // 🔹 Adapter Horizontal
        MovieAdapter movieAdapterHorizontal = new MovieAdapter(this, movieList, listener);
        recyclerHorizontal.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );
        recyclerHorizontal.setAdapter(movieAdapterHorizontal);

        // 🔹 Adapter Vertical
        MovieAdapter movieAdapterVertical = new MovieAdapter(this, movieList, listener);
        recyclerVertical.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        );
        recyclerVertical.setAdapter(movieAdapterVertical);
    }

    // 🔹 Pisahkan data ke fungsi terpisah
    private List<Movie> getMovies() {
        List<Movie> movieList = new ArrayList<>();

        movieList.add(new Movie(
                "Avengers: Endgame",
                R.drawable.avengers,
                "Pertarungan terakhir Avengers melawan Thanos.",
                "⭐ 8.4",
                "📅 2019",
                "👤 Robert Downey Jr, Chris Evans, Scarlett Johansson",
                "https://www.youtube.com/watch?v=TcMBFSGVi1c",
                "https://www.disneyplus.com/movies/avengers-endgame"
        ));

        movieList.add(new Movie(
                "Inception",
                R.drawable.inception,
                "Seorang pencuri memasuki mimpi orang lain untuk mencuri rahasia.",
                "⭐ 8.8",
                "📅 2010",
                "👤 Leonardo DiCaprio, Joseph Gordon-Levitt",
                "https://www.youtube.com/watch?v=YoHD9XEInc0",
                "https://www.netflix.com/title/70131314"
        ));

        movieList.add(new Movie(
                "The Crown",
                R.drawable.crown,
                "Serial tentang kehidupan Ratu Elizabeth II sejak muda hingga masa pemerintahannya.",
                "⭐ 8.6",
                "📅 2016",
                "👤 Claire Foy, Olivia Colman, Imelda Staunton",
                "https://www.youtube.com/watch?v=JWtnJjn6ng0",
                "https://www.netflix.com/title/80025678"
        ));

        movieList.add(new Movie(
                "Interstellar",
                R.drawable.interstellar,
                "Sebuah misi luar angkasa untuk mencari planet baru demi kelangsungan hidup umat manusia.",
                "⭐ 8.6",
                "📅 2014",
                "👤 Matthew McConaughey, Anne Hathaway, Jessica Chastain",
                "https://www.youtube.com/watch?v=zSWdZVtXT7E",
                "https://www.max.com/movies/interstellar"
        ));

        movieList.add(new Movie(
                "Oppenheimer",
                R.drawable.oppenheimer,
                "Kisah J. Robert Oppenheimer dan proyek bom atom Manhattan Project.",
                "⭐ 8.5",
                "📅 2023",
                "👤 Cillian Murphy, Emily Blunt, Matt Damon, Robert Downey Jr.",
                "https://www.youtube.com/watch?v=uYPbbksJxIg",
                "https://www.peacocktv.com/oppenheimer"
        ));

        movieList.add(new Movie(
                "Barbie",
                R.drawable.barbie,
                "Petualangan Barbie dari dunia boneka ke dunia nyata.",
                "⭐ 7.0",
                "📅 2023",
                "👤 Margot Robbie, Ryan Gosling, America Ferrera",
                "https://www.youtube.com/watch?v=pBk4NYhWNMM",
                "https://play.hbomax.com/page/urn:hbo:feature:GYhJ7VAnrU9uAuwEAABsg"
        ));

        return movieList;
    }
}
