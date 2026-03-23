package com.example.moviedatabaseapp;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    private static final String TAG = "JsonUtils";

    public static List<Movie> loadMoviesFromJson(Context context) throws IOException, JSONException {
        List<Movie> movieList = new ArrayList<>();
        String jsonString = readJsonFromAssets(context, "movies.json");

        if (jsonString == null || jsonString.trim().isEmpty()) {
            throw new JSONException("JSON file is empty");
        }

        JSONArray jsonArray = new JSONArray(jsonString);

        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                JSONObject obj = jsonArray.getJSONObject(i);

                if (!obj.has("title") || !obj.has("year") || !obj.has("genre")) {
                    Log.e(TAG, "Skipping movie at index " + i + ": missing required fields");
                    continue;
                }

                String title = obj.optString("title", "").trim();
                String genre = obj.optString("genre", "").trim();

                if (title.isEmpty() || genre.isEmpty()) {
                    Log.e(TAG, "Skipping movie at index " + i + ": empty title or genre");
                    continue;
                }

                int year;
                try {
                    year = obj.getInt("year");
                } catch (Exception e) {
                    Log.e(TAG, "Skipping movie at index " + i + ": invalid year format");
                    continue;
                }

                if (year < 1888 || year > 2100) {
                    Log.e(TAG, "Skipping movie at index " + i + ": year out of valid range");
                    continue;
                }

                String posterName = obj.optString("poster", "").trim();
                int posterResId = getPosterResourceId(context, posterName);

                Movie movie = new Movie(title, year, genre, posterResId);
                movieList.add(movie);

            } catch (JSONException e) {
                Log.e(TAG, "Skipping invalid movie object at index " + i, e);
            }
        }

        return movieList;
    }

    private static String readJsonFromAssets(Context context, String fileName) throws IOException {
        AssetManager assetManager = context.getAssets();
        InputStream inputStream = assetManager.open(fileName);
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder builder = new StringBuilder();

        String line;
        while ((line = reader.readLine()) != null) {
            builder.append(line);
        }

        reader.close();
        inputStream.close();

        return builder.toString();
    }

    private static int getPosterResourceId(Context context, String posterName) {
        if (posterName == null || posterName.trim().isEmpty()) {
            return R.drawable.ic_movie_placeholder;
        }

        String cleanName = posterName.trim().toLowerCase().replace(".png", "").replace(".jpg", "");
        int resId = context.getResources().getIdentifier(cleanName, "drawable", context.getPackageName());

        if (resId == 0) {
            return R.drawable.ic_movie_placeholder;
        }

        return resId;
    }
}