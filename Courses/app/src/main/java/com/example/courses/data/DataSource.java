package com.example.courses.data;

import com.example.courses.R;
import com.example.courses.model.Topic;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * The topics shown in the grid.
 */
public final class DataSource {

    private DataSource() {
    }

    public static final List<Topic> TOPICS = Collections.unmodifiableList(Arrays.asList(
            new Topic(R.string.architecture, 58, R.drawable.architecture),
            new Topic(R.string.automotive, 30, R.drawable.automotive),
            new Topic(R.string.biology, 90, R.drawable.biology),
            new Topic(R.string.crafts, 121, R.drawable.crafts),
            new Topic(R.string.business, 78, R.drawable.business),
            new Topic(R.string.culinary, 118, R.drawable.culinary),
            new Topic(R.string.design, 423, R.drawable.design),
            new Topic(R.string.ecology, 28, R.drawable.ecology),
            new Topic(R.string.engineering, 67, R.drawable.engineering),
            new Topic(R.string.fashion, 92, R.drawable.fashion),
            new Topic(R.string.finance, 100, R.drawable.finance),
            new Topic(R.string.film, 165, R.drawable.film),
            new Topic(R.string.gaming, 37, R.drawable.gaming),
            new Topic(R.string.geology, 290, R.drawable.geology),
            new Topic(R.string.drawing, 326, R.drawable.drawing),
            new Topic(R.string.history, 189, R.drawable.history),
            new Topic(R.string.journalism, 96, R.drawable.journalism),
            new Topic(R.string.law, 58, R.drawable.law),
            new Topic(R.string.lifestyle, 305, R.drawable.lifestyle),
            new Topic(R.string.music, 212, R.drawable.music),
            new Topic(R.string.painting, 172, R.drawable.painting),
            new Topic(R.string.photography, 321, R.drawable.photography),
            new Topic(R.string.physics, 41, R.drawable.physics),
            new Topic(R.string.tech, 118, R.drawable.tech)
    ));
}
