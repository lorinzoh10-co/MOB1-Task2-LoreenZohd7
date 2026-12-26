package com.example.courses.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * One course topic: its name, how many courses it has and its image.
 */
public class Topic {

    @StringRes
    private final int nameRes;
    private final int availableCourses;
    @DrawableRes
    private final int imageRes;

    public Topic(@StringRes int nameRes, int availableCourses, @DrawableRes int imageRes) {
        this.nameRes = nameRes;
        this.availableCourses = availableCourses;
        this.imageRes = imageRes;
    }

    public int getNameRes() {
        return nameRes;
    }

    public int getAvailableCourses() {
        return availableCourses;
    }

    public int getImageRes() {
        return imageRes;
    }
}
