package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.adapter.AffirmationAdapter;
import com.example.affirmations.data.Datasource;

/**
 * Affirmations: a scrollable vertical list of cards (image + short motivational text).
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setAdapter(new AffirmationAdapter(new Datasource().loadAffirmations()));
        // The list size never changes, so RecyclerView can skip some layout work
        recyclerView.setHasFixedSize(true);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, 0);
            // The list scrolls behind the navigation bar, but the last card can still scroll above it
            recyclerView.setPadding(0, 0, 0, bars.bottom);
            return insets;
        });
    }
}
