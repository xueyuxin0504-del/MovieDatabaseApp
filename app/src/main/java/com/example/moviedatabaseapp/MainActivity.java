package com.example.moviedatabaseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private MovieAdapter adapter;
    private List<Movie> movies;
    private TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        movieRecyclerView = findViewById(R.id.recyclerViewMovies);
        textError = findViewById(R.id.textError);

        movies = new ArrayList<>();
        adapter = new MovieAdapter(movies);

        setupRecyclerView();
        loadMovieData();
    }

    private void setupRecyclerView() {
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movieRecyclerView.setAdapter(adapter);
    }

    private void loadMovieData() {
        try {
            List<Movie> loadedMovies = JsonUtils.loadMoviesFromJson(this);

            if (loadedMovies.isEmpty()) {
                showError("No valid movies found in JSON file.");
                return;
            }

            textError.setVisibility(View.GONE);
            movieRecyclerView.setVisibility(View.VISIBLE);
            adapter.updateMovies(loadedMovies);

        } catch (IOException e) {
            showError("Movie file could not be found or opened.");
        } catch (JSONException e) {
            showError("Invalid JSON format.");
        } catch (Exception e) {
            showError("Unexpected error happened while loading movies.");
        }
    }

    private void showError(String message) {
        textError.setText(message);
        textError.setVisibility(View.VISIBLE);
        movieRecyclerView.setVisibility(View.GONE);
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }
}