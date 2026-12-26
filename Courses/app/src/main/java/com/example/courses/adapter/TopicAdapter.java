package com.example.courses.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courses.R;
import com.example.courses.model.Topic;

import java.util.List;

/**
 * Shows each topic as a card in the grid: image, name, icon and number of courses.
 */
public class TopicAdapter extends RecyclerView.Adapter<TopicAdapter.TopicViewHolder> {

    private final List<Topic> topics;

    public TopicAdapter(List<Topic> topics) {
        this.topics = topics;
    }

    public static class TopicViewHolder extends RecyclerView.ViewHolder {
        final ImageView image;
        final TextView name;
        final TextView courses;

        TopicViewHolder(@NonNull View view) {
            super(view);
            image = view.findViewById(R.id.topic_image);
            name = view.findViewById(R.id.topic_name);
            courses = view.findViewById(R.id.topic_courses);
        }
    }

    @NonNull
    @Override
    public TopicViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.grid_item, parent, false);
        return new TopicViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull TopicViewHolder holder, int position) {
        Topic topic = topics.get(position);
        Context context = holder.itemView.getContext();
        String name = context.getString(topic.getNameRes());
        int count = topic.getAvailableCourses();

        holder.image.setImageResource(topic.getImageRes());
        holder.name.setText(name);
        holder.courses.setText(String.valueOf(count));
        // Screen readers read the whole card as one sentence, e.g. "Architecture, 58 courses"
        holder.itemView.setContentDescription(context.getString(R.string.topic_card_description,
                name, context.getResources().getQuantityString(R.plurals.courses_count, count, count)));
    }

    @Override
    public int getItemCount() {
        return topics.size();
    }
}
