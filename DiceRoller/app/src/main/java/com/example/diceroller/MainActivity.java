package com.example.diceroller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Dice Roller: tap "Roll" to get a random number from 1 to 6 and show the matching dice image.
 */
public class MainActivity extends AppCompatActivity {

    private static final String KEY_DICE_VALUE = "dice_value";

    /** Image for each face. Index 0 holds the image for 1. */
    private static final int[] DICE_IMAGES = {
            R.drawable.dice_1, R.drawable.dice_2, R.drawable.dice_3,
            R.drawable.dice_4, R.drawable.dice_5, R.drawable.dice_6
    };

    private final Dice dice = new Dice(6);
    private ImageView diceImage;
    private int diceValue = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        // Keep the content away from the status bar and navigation bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        diceImage = findViewById(R.id.dice_image);
        Button rollButton = findViewById(R.id.roll_button);

        // Keep the last result when the screen rotates or the theme switches to dark/light
        if (savedInstanceState != null) {
            diceValue = savedInstanceState.getInt(KEY_DICE_VALUE, 1);
        }
        showDice();

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        diceValue = dice.roll();
        showDice();
    }

    private void showDice() {
        diceImage.setImageResource(DICE_IMAGES[diceValue - 1]);
        diceImage.setContentDescription(getString(R.string.dice_content_description, diceValue));
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_DICE_VALUE, diceValue);
    }
}
