package com.example.booksapp;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.List;

public class ListFragment extends Fragment {
    private RecyclerView recyclerView;
    private ProgressBar progressBar;
    private BookAdapter adapter;
    private List<Book> books = new ArrayList<>();
    private MainActivity mainActivity;

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mainActivity = (MainActivity) getActivity();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        recyclerView = view.findViewById(R.id.recyclerView);
        progressBar = view.findViewById(R.id.progressBar);

        adapter = new BookAdapter(books, book -> {
            mainActivity.updateDetail(book);
            mainActivity.viewPager.setCurrentItem(1);
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(adapter);

        loadBooks();
        return view;
    }

    public void loadBooks() {
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);

        String apiUrl = "https://www.googleapis.com/books/v1/volumes?q=android";

        new FetchBooksTask(new FetchBooksTask.AsyncResponse() {
            @Override
            public void processFinish(List<Book> books) {
                if (books != null && !books.isEmpty()) {
                    ListFragment.this.books.clear();
                    ListFragment.this.books.addAll(books);
                    adapter.notifyDataSetChanged();
                    progressBar.setVisibility(View.GONE);
                    recyclerView.setVisibility(View.VISIBLE);
                    mainActivity.updateDetail(books.get(0)); // Default to first book
                } else {
                    NotificationHelper.showError(requireContext(), mainActivity.coordinatorLayout, "Failed to load books!");
                    progressBar.setVisibility(View.GONE);
                }
            }
        }).execute(apiUrl);
    }
}