package com.example.affirmations.model;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * One card in the list: a text and an image (both are resource IDs).
 */
public class Affirmation {

    @StringRes
    private final int stringResourceId;
    @DrawableRes
    private final int imageResourceId;

    public Affirmation(@StringRes int stringResourceId, @DrawableRes int imageResourceId) {
        this.stringResourceId = stringResourceId;
        this.imageResourceId = imageResourceId;
    }

    public int getStringResourceId() {
        return stringResourceId;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}
