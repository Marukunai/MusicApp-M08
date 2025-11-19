package com.example.musicappexamen;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.musicappexamen.adapters.CdAdapter;
import com.example.musicappexamen.model.Artist;
import com.squareup.picasso.Picasso;

import java.util.Objects;

public class ArtistActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_artist);

        Artist selectedArtist = (Artist) getIntent().getSerializableExtra("selected_artist");

        if (selectedArtist != null) {
            ImageView artistImage = findViewById(R.id.detail_artist_image);
            TextView artistName = findViewById(R.id.detail_artist_name);
            TextView artistInfo = findViewById(R.id.detail_artist_info);
            RecyclerView cdRecyclerView = findViewById(R.id.cd_recycler_view);

            artistName.setText(selectedArtist.getNameArtist());
            artistInfo.setText(selectedArtist.getInfoArtist());

            Picasso.get()
                    .load(selectedArtist.getImageArtist())
                    .placeholder(R.drawable.ic_artists)
                    .into(artistImage);


            cdRecyclerView.setLayoutManager(new LinearLayoutManager(this));

            CdAdapter cdAdapter = new CdAdapter(selectedArtist.getCds());
            cdRecyclerView.setAdapter(cdAdapter);

            Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        } else {
            Toast.makeText(this, "Error: No se pudo cargar la información del artista.", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}