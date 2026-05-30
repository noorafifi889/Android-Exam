package com.exam.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class ModeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TabLayout  tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mode);

        // ── Ancestral / Up navigation ──────────────────────────────────────
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);

        // Attach adapter (3 fragments)
        TabPagerAdapter adapter = new TabPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Connect TabLayout ↔ ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch (position) {
                        case 0: tab.setText("First");  break;
                        case 1: tab.setText("Second"); break;
                        case 2: tab.setText("Third");  break;
                    }
                }
        ).attach();

        // ── PopupMenu "Set Mode" button ────────────────────────────────────
        Button btnSetMode = findViewById(R.id.btnSetMode);
        btnSetMode.setOnClickListener(v -> showPopupMenu(v));

        // ── Back-press behavior ────────────────────────────────────────────
        // If on tab 1 or 2  → go to tab 0 (First)
        // If on tab 0       → go back to MainActivity
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                int current = viewPager.getCurrentItem();
                if (current != 0) {
                    viewPager.setCurrentItem(0, true); // scroll back to First tab
                } else {
                    // Return to MainActivity
                    Intent intent = new Intent(ModeActivity.this, MainActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }

    // ── Up button (toolbar back arrow) ────────────────────────────────────
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            // Ancestral navigation → MainActivity
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // ── PopupMenu helper ───────────────────────────────────────────────────
    private void showPopupMenu(View anchor) {
        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenuInflater().inflate(R.menu.popup_mode, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            int id = item.getItemId();
            if (id == R.id.mode_light) {
                // Light mode selected  (extend with AppCompatDelegate if desired)
                return true;
            } else if (id == R.id.mode_night) {
                // Night mode selected
                return true;
            } else if (id == R.id.mode_system) {
                // System mode selected
                return true;
            }
            return false;
        });

        popup.show();
    }
}
