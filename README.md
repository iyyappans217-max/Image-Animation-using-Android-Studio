# 🎬 Ex.No: 06 – ImageView Animations in Android Studio

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-green?style=for-the-badge&logo=android">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=for-the-badge&logo=java">
  <img src="https://img.shields.io/badge/IDE-Android%20Studio-blue?style=for-the-badge&logo=androidstudio">
  <img src="https://img.shields.io/badge/Status-Completed-success?style=for-the-badge">
</p>

---

## 🎯 AIM

To develop an Android application to perform different animations on an ImageView, such as **Move, Blink, Fade, Clockwise Rotation, Zoom and Slide** using Android Studio.

## 🛠️ EQUIPMENTS REQUIRED

- Android Studio (Latest Version)
- Java Programming Language
- Android Emulator or Android Mobile Device

---

## ⚙️ PROCEDURE / ALGORITHM

| Step | Description |
|:---:|---|
| 1️⃣ | Create a new Android project using Java. |
| 2️⃣ | Design the user interface using XML. |
| 3️⃣ | Add an image to the drawable folder. |
| 4️⃣ | Create an ImageView and six animation buttons. |
| 5️⃣ | Initialize the ImageView and buttons using `findViewById()`. |
| 6️⃣ | Implement Move, Blink, Fade, Clockwise, Zoom and Slide animations. |
| 7️⃣ | Change the selected button colour when clicked. |
| 8️⃣ | Run and test the application using an Android Emulator. |

---

## 💻 PROGRAM

### 📁 Project Structure

```text
ImageAnimation/
│
├── app/
│   └── src/main/
│       ├── java/
│       │   └── MainActivity.java
│       │
│       └── res/
│           ├── drawable/
│           │   ├── sample_image.png
│           │   └── app_background.png
│           │
│           └── layout/
│               └── activity_main.xml
│
└── README.md
```

### 📄 Source Code

<details>
<summary>🧩 View XML Layout Code Here👇🏻</summary>

See 
```activity_main.xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:background="@drawable/background_image"
    android:gravity="center"
    android:padding="15dp">
    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Image Animation Using Android Studio"
        android:gravity="center"
        android:textAlignment="center"
        android:textColor="#F1770C"
        android:textSize="20sp"/>

    <ImageView
        android:id="@+id/imageView"
        android:layout_width="200dp"
        android:layout_height="200dp"
        android:src="@drawable/sample_image"
        android:scaleType="fitCenter"
        android:contentDescription="Animation Image"/>

    <Button
        android:id="@+id/btnMove"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Move"/>

    <Button
        android:id="@+id/btnBlink"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Blink"/>

    <Button
        android:id="@+id/btnFade"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="@string/fade"/>

    <Button
        android:id="@+id/btnRotate"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Clockwise"/>

    <Button
        android:id="@+id/btnZoom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Zoom"/>

    <Button
        android:id="@+id/btnSlide"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:text="Slide"/>

</LinearLayout>
```
</details>

<details>
<summary>☕ View Java Program Here👇🏻</summary>

See 
```MainActivity.java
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
```
</details>

---

## 🎨 ANIMATION OPERATIONS

| No. | Animation | Description |
|:---:|---|---|
| 1️⃣ | 🟠 Move | Moves the image from one position to another. |
| 2️⃣ | 💗 Blink | Makes the image repeatedly visible and invisible. |
| 3️⃣ | 🔵 Fade | Gradually changes image transparency. |
| 4️⃣ | 🟢 Clockwise | Rotates the image by 360 degrees. |
| 5️⃣ | 🔴 Zoom | Enlarges and reduces the image size. |
| 6️⃣ | 🟣 Slide | Slides the image into position. |

---

## 📱 OUTPUT

### 🎞️ Animation Demonstrations
## 1️⃣ Move:
https://github.com/user-attachments/assets/3cd9a58e-a5bb-4a4b-8b95-055b9b84db1d

---

## 2️⃣ Blink:
https://github.com/user-attachments/assets/8a5e3331-5fbc-435e-a958-9af297773a6b

---

## 3️⃣ Fade:
https://github.com/user-attachments/assets/a574fe7e-ae2f-4ab5-807b-82852eb5c95b

---

## 4️⃣ Clockwise:

https://github.com/user-attachments/assets/44194a1e-8c0e-4af7-9684-1794ddf84082

---

## 5️⃣ Zoom:

https://github.com/user-attachments/assets/652bf374-abda-4291-89ec-e4c3a3030888

## 6️⃣ Slide:

https://github.com/user-attachments/assets/6de2b9cd-97e2-45ef-bd3f-ebe8d1944ed4

---
## ✅ RESULT

Thus, the Android application to perform **Move, Blink, Fade, Clockwise Rotation, Zoom and Slide animations** on an ImageView was successfully developed and executed using Android Studio.

---

## 📌 PROJECT CHECKLIST

- [x] Android project created.
- [x] XML layout designed.
- [x] ImageView implemented.
- [x] Six animation operations implemented.
- [x] Button colour changing implemented.
- [x] Application executed successfully.

---

<p align="center">
  <b>🚀 Developed using Android Studio | Java</b>
  <br>
  <i>Learning Android Development, One Project at a Time! 💜</i>
</p>
