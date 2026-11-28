package com.example.android_animation;

import android.os.Bundle;
import android.animation.ObjectAnimator;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.graphics.Color;
import android.content.res.ColorStateList;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;

    Button btnMove, btnBlink, btnFade;
    Button btnRotate, btnZoom, btnSlide;

    int defaultColor = Color.parseColor("#6A4C9C");
    int selectedColor = Color.parseColor("#FF9800");

    ObjectAnimator animator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);

        btnMove = findViewById(R.id.btnMove);
        btnBlink = findViewById(R.id.btnBlink);
        btnFade = findViewById(R.id.btnFade);
        btnRotate = findViewById(R.id.btnRotate);
        btnZoom = findViewById(R.id.btnZoom);
        btnSlide = findViewById(R.id.btnSlide);

        // Move Animation
        btnMove.setOnClickListener(v -> {

            selectButton(btnMove);
            resetImage();

            imageView.animate()
                    .translationX(120)
                    .setDuration(500)
                    .withEndAction(() ->
                            imageView.animate()
                                    .translationX(0)
                                    .setDuration(500)
                                    .start())
                    .start();
        });

        // Blink Animation
        btnBlink.setOnClickListener(v -> {

            selectButton(btnBlink);
            resetImage();

            animator = ObjectAnimator.ofFloat(
                    imageView, "alpha", 1f, 0f);

            animator.setDuration(500);
            animator.setRepeatCount(Animation.INFINITE);
            animator.setRepeatMode(ObjectAnimator.REVERSE);
            animator.start();
        });

        // Fade Animation
        btnFade.setOnClickListener(v -> {

            selectButton(btnFade);
            resetImage();

            imageView.animate()
                    .alpha(0f)
                    .setDuration(2000)
                    .start();
        });

        // Clockwise Animation
        btnRotate.setOnClickListener(v -> {

            selectButton(btnRotate);
            resetImage();

            animator = ObjectAnimator.ofFloat(
                    imageView, "rotation", 0f, 360f);

            animator.setDuration(1000);
            animator.setRepeatCount(Animation.INFINITE);
            animator.start();
        });

        // Zoom Animation
        btnZoom.setOnClickListener(v -> {

            selectButton(btnZoom);
            resetImage();

            imageView.animate()
                    .scaleX(1.8f)
                    .scaleY(1.8f)
                    .setDuration(500)
                    .withEndAction(() ->
                            imageView.animate()
                                    .scaleX(1f)
                                    .scaleY(1f)
                                    .setDuration(500)
                                    .start())
                    .start();
        });

        // Slide Animation
        btnSlide.setOnClickListener(v -> {

            selectButton(btnSlide);
            resetImage();

            imageView.setTranslationX(-300);

            imageView.animate()
                    .translationX(0)
                    .setDuration(1000)
                    .start();
        });
    }

    // Change Selected Button Color
    void selectButton(Button selectedButton) {

        Button[] buttons = {
                btnMove, btnBlink, btnFade,
                btnRotate, btnZoom, btnSlide
        };

        for (Button button : buttons) {

            button.setBackgroundTintList(
                    ColorStateList.valueOf(defaultColor));
        }
        selectedButton.setBackgroundTintList(
                ColorStateList.valueOf(selectedColor));
    }

    // Reset Image Before New Animation
    void resetImage() {

        imageView.animate().cancel();

        if (animator != null) {
            animator.cancel();
        }

        imageView.clearAnimation();

        imageView.setTranslationX(0);
        imageView.setTranslationY(0);

        imageView.setAlpha(1f);

        imageView.setRotation(0f);

        imageView.setScaleX(1f);
        imageView.setScaleY(1f);
    }
}
