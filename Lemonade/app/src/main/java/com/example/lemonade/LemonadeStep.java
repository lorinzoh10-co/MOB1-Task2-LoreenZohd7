package com.example.lemonade;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;

/**
 * The 4 steps of making lemonade. Each step knows its image, its instruction text
 * and its description for screen readers.
 */
public enum LemonadeStep {
    SELECT(R.drawable.lemon_tree, R.string.lemon_select, R.string.lemon_tree_content_description),
    SQUEEZE(R.drawable.lemon_squeeze, R.string.lemon_squeeze, R.string.lemon_content_description),
    DRINK(R.drawable.lemon_drink, R.string.lemon_drink, R.string.lemonade_content_description),
    RESTART(R.drawable.lemon_restart, R.string.lemon_empty_glass, R.string.empty_glass_content_description);

    @DrawableRes
    public final int imageRes;
    @StringRes
    public final int textRes;
    @StringRes
    public final int contentDescriptionRes;

    LemonadeStep(int imageRes, int textRes, int contentDescriptionRes) {
        this.imageRes = imageRes;
        this.textRes = textRes;
        this.contentDescriptionRes = contentDescriptionRes;
    }
}
