package com.example.booksapp;

import android.os.AsyncTask;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class FetchBooksTask extends AsyncTask<String, Void, List<Book>> {
    private final AsyncResponse delegate;

    public interface AsyncResponse {
        void processFinish(List<Book> books);
    }

    public FetchBooksTask(AsyncResponse delegate) {
        this.delegate = delegate;
    }

    @Override
    protected List<Book> doInBackground(String... urls) {
        if (urls.length == 0) return null;

        String urlString = urls[0];
        HttpURLConnection urlConnection = null;
        BufferedReader reader = null;
        String jsonResponse = null;

        try {
            URL url = new URL(urlString);
            urlConnection = (HttpURLConnection) url.openConnection();
            urlConnection.setRequestMethod("GET");
            urlConnection.connect();

            InputStream inputStream = urlConnection.getInputStream();
            StringBuilder buffer = new StringBuilder();
            reader = new BufferedReader(new InputStreamReader(inputStream));

            String line;
            while ((line = reader.readLine()) != null) {
                buffer.append(line).append("\n");
            }

            if (buffer.length() == 0) return null;
            jsonResponse = buffer.toString();

        } catch (IOException e) {
            Log.e("FetchBooksTask", "Error fetching data", e);
            return null;
        } finally {
            if (urlConnection != null) urlConnection.disconnect();
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    Log.e("FetchBooksTask", "Error closing stream", e);
                }
            }
        }

        return parseJson(jsonResponse);
    }

    private List<Book> parseJson(String jsonResponse) {
        List<Book> books = new ArrayList<>();
        try {
            JSONObject root = new JSONObject(jsonResponse);
            JSONArray items = root.getJSONArray("items");

            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.getJSONObject(i);
                JSONObject volumeInfo = item.getJSONObject("volumeInfo");

                String title = volumeInfo.optString("title", "No Title");
                JSONArray authorsArray = volumeInfo.optJSONArray("authors");
                String[] authors = null;
                if (authorsArray != null) {
                    authors = new String[authorsArray.length()];
                    for (int j = 0; j < authorsArray.length(); j++) {
                        authors[j] = authorsArray.getString(j);
                    }
                }

                String description = volumeInfo.optString("description", "No description");
                String publishedDate = volumeInfo.optString("publishedDate", "Unknown");
                String thumbnailUrl = "";
                if (volumeInfo.has("imageLinks")) {
                    JSONObject imageLinks = volumeInfo.getJSONObject("imageLinks");
                    thumbnailUrl = imageLinks.optString("thumbnail", "");
                }

                books.add(new Book(title, authors, description, publishedDate, thumbnailUrl));
            }
        } catch (JSONException e) {
            Log.e("FetchBooksTask", "Error parsing JSON", e);
        }
        return books;
    }

    @Override
    protected void onPostExecute(List<Book> books) {
        delegate.processFinish(books);
    }
}