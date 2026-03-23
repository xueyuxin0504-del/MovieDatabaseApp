package com.example.moviedatabaseapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MovieViewHolder extends RecyclerView.ViewHolder {

    private final ImageView posterImageView;
    private final TextView titleTextView;
    private final TextView yearTextView;
    private final TextView genreTextView;

    public MovieViewHolder(@NonNull View itemView) {
        super(itemView);
        posterImageView = itemView.findViewById(R.id.imagePoster);
        titleTextView = itemView.findViewById(R.id.textTitle);
        yearTextView = itemView.findViewById(R.id.textYear);
        genreTextView = itemView.findViewById(R.id.textGenre);
    }

    public void bind(Movie movie) {
        if (movie == null) {
            titleTextView.setText("Unknown Title");
            yearTextView.setText("Year: Unknown");
            genreTextView.setText("Genre: Unknown");
            posterImageView.setImageResource(R.drawable.ic_movie_placeholder);
            return;
        }

        titleTextView.setText(movie.getTitle());

        if (movie.getYear() == 0) {
            yearTextView.setText("Year: Unknown");
        } else {
            yearTextView.setText("Year: " + movie.getYear());
        }

        genreTextView.setText("Genre: " + movie.getGenre());
        posterImageView.setImageResource(movie.getPosterResId());
    }
}