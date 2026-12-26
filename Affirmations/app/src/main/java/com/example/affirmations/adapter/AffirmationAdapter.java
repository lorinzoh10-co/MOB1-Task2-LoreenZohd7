package com.example.affirmations.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.R;
import com.example.affirmations.model.Affirmation;

import java.util.List;

/**
 * Connects the list of affirmations to the RecyclerView: one card per item.
 */
public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.ItemViewHolder> {

    private final List<Affirmation> dataset;

    public AffirmationAdapter(List<Affirmation> dataset) {
        this.dataset = dataset;
    }

    /** Holds the views of one card so findViewById runs only once per card. */
    public static class ItemViewHolder extends RecyclerView.ViewHolder {
        final ImageView imageView;
        final TextView textView;

        ItemViewHolder(@NonNull View view) {
            super(view);
            imageView = view.findViewById(R.id.item_image);
            textView = view.findViewById(R.id.item_title);
        }
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item, parent, false);
        return new ItemViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Affirmation item = dataset.get(position);
        holder.textView.setText(item.getStringResourceId());
        holder.imageView.setImageResource(item.getImageResourceId());
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}
