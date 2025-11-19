package com.example.musicappexamen.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.musicappexamen.R;
import com.example.musicappexamen.model.Cd;
import com.squareup.picasso.Picasso;

import java.util.List;

public class CdAdapter extends RecyclerView.Adapter<CdAdapter.CdViewHolder> {

    private final List<Cd> cdList;

    public CdAdapter(List<Cd> cdList) {
        this.cdList = cdList;
    }

    @NonNull
    @Override
    public CdViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cd_item, parent, false);
        return new CdViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CdViewHolder holder, int position) {
        Cd cd = cdList.get(position);

        holder.nameTextView.setText(cd.getNameCd());
        holder.bandTextView.setText(cd.getBandCd());

        Picasso.get()
                .load(cd.getImageCd())
                .placeholder(R.drawable.ic_songs)
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return cdList.size();
    }

    public static class CdViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageView;
        final TextView nameTextView;
        final TextView bandTextView;

        public CdViewHolder(View view) {
            super(view);
            imageView = view.findViewById(R.id.cd_image);
            nameTextView = view.findViewById(R.id.cd_name);
            bandTextView = view.findViewById(R.id.cd_band);
        }
    }
}