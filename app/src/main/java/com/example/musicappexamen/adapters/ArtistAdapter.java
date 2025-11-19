package com.example.musicappexamen.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.musicappexamen.R;
import com.example.musicappexamen.ArtistActivity;
import com.example.musicappexamen.model.Artist;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ArtistAdapter extends RecyclerView.Adapter<ArtistAdapter.ArtistViewHolder> {

    private final List<Artist> artistList;
    private final Context context;

    public ArtistAdapter(Context context, List<Artist> artistList) {
        this.context = context;
        this.artistList = artistList;
    }

    @NonNull
    @Override
    public ArtistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.artist_item, parent, false);
        return new ArtistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArtistViewHolder holder, int position) {
        Artist artist = artistList.get(position);

        // 1. Asignar el nombre
        holder.nameTextView.setText(artist.getNameArtist());

        // 2. Cargar la imagen con Picasso (desde URL)
        Picasso.get()
                .load(artist.getImageArtist())
                .placeholder(R.drawable.ic_artists)
                .into(holder.imageView);

        // 3. Configurar el OnClickListener para ir a ArtistActivity (EXAMEN REQUERIDO)
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ArtistActivity.class);
            // Pasar el objeto Artist completo (debe ser Serializable)
            intent.putExtra("selected_artist", artist);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return artistList.size();
    }

    public static class ArtistViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageView;
        final TextView nameTextView;

        public ArtistViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.artist_image);
            nameTextView = view.findViewById(R.id.artist_name);
        }
    }
}