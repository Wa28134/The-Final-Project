package com.example.booksapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.widget.ImageView;
import android.widget.TextView;
import com.squareup.picasso.Picasso;

public class DetailFragment extends Fragment {
    private ImageView imageView;
    private TextView titleView, authorsView, dateView, descView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);
        imageView = view.findViewById(R.id.imageViewDetailThumb);
        titleView = view.findViewById(R.id.textViewDetailTitle);
        authorsView = view.findViewById(R.id.textViewDetailAuthors);
        dateView = view.findViewById(R.id.textViewDetailDate);
        descView = view.findViewById(R.id.textViewDetailDesc);
        return view;
    }

    public void displayBook(Book book) {
        titleView.setText(book.getTitle());
        authorsView.setText(book.getAuthorsString());
        dateView.setText("Published: " + book.getPublishedDate());
        descView.setText(book.getDescription());
        if (book.getThumbnailUrl() != null && !book.getThumbnailUrl().isEmpty()) {
            Picasso.get().load(book.getThumbnailUrl()).into(imageView);
        } else {
            imageView.setImageResource(android.R.color.darker_gray);
        }
    }
}