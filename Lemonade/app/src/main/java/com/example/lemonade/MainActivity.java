package com.example.lemonade;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

import java.util.Random;

/**
 * Lemonade: tap the image to go through 4 steps:
 * pick a lemon -> squeeze it (random 2-4 taps) -> drink -> start again with the empty glass.
 */
public class MainActivity extends AppCompatActivity {

    private static final String KEY_STEP = "step";
    private static final String KEY_SQUEEZES_LEFT = "squeezes_left";

    private final Random random = new Random();
    private LemonadeStep currentStep = LemonadeStep.SELECT;
    private int squeezesLeft = 0;

    private MaterialCardView lemonCard;
    private ImageView lemonImage;
    private TextView instructionText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View appBar = findViewById(R.id.app_bar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // The yellow bar extends behind the status bar; the rest stays above the navigation bar
            appBar.setPadding(0, bars.top, 0, 0);
            v.setPadding(bars.left, 0, bars.right, bars.bottom);
            return insets;
        });

        lemonCard = findViewById(R.id.lemon_card);
        lemonImage = findViewById(R.id.lemon_image);
        instructionText = findViewById(R.id.instruction_text);

        // Restore the step after rotation or a dark/light mode switch
        if (savedInstanceState != null) {
            currentStep = LemonadeStep.valueOf(
                    savedInstanceState.getString(KEY_STEP, LemonadeStep.SELECT.name()));
            squeezesLeft = savedInstanceState.getInt(KEY_SQUEEZES_LEFT, 0);
        }
        updateUi();

        lemonCard.setOnClickListener(v -> {
            playTapAnimation(v);
            goToNextStep();
        });
    }

    private void goToNextStep() {
        switch (currentStep) {
            case SELECT:
                // Each lemon needs a random number of squeezes: 2, 3 or 4
                squeezesLeft = random.nextInt(3) + 2;
                currentStep = LemonadeStep.SQUEEZE;
                break;
            case SQUEEZE:
                squeezesLeft--;
                if (squeezesLeft == 0) {
                    currentStep = LemonadeStep.DRINK;
                }
                break;
            case DRINK:
                currentStep = LemonadeStep.RESTART;
                break;
            case RESTART:
                currentStep = LemonadeStep.SELECT;
                break;
        }
        updateUi();
    }

    private void updateUi() {
        lemonImage.setImageResource(currentStep.imageRes);
        instructionText.setText(currentStep.textRes);
        lemonCard.setContentDescription(getString(currentStep.contentDescriptionRes));
    }

    /** Small "press" effect so each tap is felt. */
    private void playTapAnimation(View view) {
        view.animate().cancel();
        view.animate()
                .scaleX(0.93f)
                .scaleY(0.93f)
                .setDuration(70)
                .withEndAction(() -> view.animate().scaleX(1f).scaleY(1f).setDuration(110).start())
                .start();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_STEP, currentStep.name());
        outState.putInt(KEY_SQUEEZES_LEFT, squeezesLeft);
    }
}
