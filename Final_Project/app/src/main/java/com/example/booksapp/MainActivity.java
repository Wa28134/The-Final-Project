package com.example.booksapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    public static ListFragment listFragment;
    public static DetailFragment detailFragment;
    public ViewPager2 viewPager;
    public CoordinatorLayout coordinatorLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        coordinatorLayout = findViewById(R.id.coordinatorLayout);
        viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            tab.setText(position == 0 ? "Books" : "Details");
        }).attach();
    }

    public void updateDetail(Book book) {
        if (detailFragment == null) {
            detailFragment = new DetailFragment();
        }
        detailFragment.displayBook(book);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_refresh) {
            if (listFragment != null) {
                listFragment.loadBooks();
            }
            NotificationHelper.showSuccess(this, coordinatorLayout, "Data refreshed!");
            return true;
        } else if (item.getItemId() == R.id.action_about) {
            NotificationHelper.showSuccess(this, coordinatorLayout, "Books App v1.0\nBy Student");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}