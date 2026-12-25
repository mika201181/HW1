package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    private final int[] profileImages = {
            R.drawable.im1,
            R.drawable.im2,
            R.drawable.im3,
            R.drawable.im4,
            R.drawable.im5,
            R.drawable.im6
    };
    private int currentImageIndex = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout mainLayout = findViewById(R.id.mainLayout);
        TextView tvAppTitle = findViewById(R.id.tvAppTitle);
        MaterialCardView cardProfile = findViewById(R.id.cardProfile);
        MaterialCardView cardForm = findViewById(R.id.cardForm);
        ImageView imgProfile = findViewById(R.id.imgProfile);
        ImageButton btnLeft = findViewById(R.id.btnLeft);
        ImageButton btnRight = findViewById(R.id.btnRight);
        EditText etFullName = findViewById(R.id.etFullName);
        EditText etDOB = findViewById(R.id.etDOB);
        TextView tvThemeHeader = findViewById(R.id.tvThemeHeader);
        RadioGroup rgColors = findViewById(R.id.rgColors);
        RadioButton rbRed = findViewById(R.id.rbRed);
        RadioButton rbPurple = findViewById(R.id.rbPurple);
        RadioButton rbPink = findViewById(R.id.rbPink);
        Switch switchDarkMode = findViewById(R.id.switchDarkMode);
        TextView tvDarkLabel = findViewById(R.id.tvDarkLabel);
        Button btnCreateCard = findViewById(R.id.btnCreateCard);

        // דפדופ שמאלה
        btnLeft.setOnClickListener(v -> {
            currentImageIndex--;
            if (currentImageIndex < 0) {
                currentImageIndex = profileImages.length - 1;
            }
            imgProfile.setImageResource(profileImages[currentImageIndex]);
        });

        // דפדופ ימינה
        btnRight.setOnClickListener(v -> {
            currentImageIndex++;
            if (currentImageIndex >= profileImages.length) {
                currentImageIndex = 0;
            }
            imgProfile.setImageResource(profileImages[currentImageIndex]);
        });

        // מצב כהה מלא שמשנה את כל הרכיבים במסך
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                mainLayout.setBackgroundColor(Color.parseColor("#121212"));
                cardProfile.setCardBackgroundColor(Color.parseColor("#1E1E1E"));
                cardForm.setCardBackgroundColor(Color.parseColor("#1E1E1E"));
                tvAppTitle.setTextColor(Color.parseColor("#F48FB1"));
                etFullName.setTextColor(Color.BLACK);
                etFullName.setHintTextColor(Color.GRAY);
                etDOB.setTextColor(Color.BLACK);
                etDOB.setHintTextColor(Color.GRAY);
                tvThemeHeader.setTextColor(Color.WHITE);
                tvDarkLabel.setTextColor(Color.WHITE);
                rbRed.setTextColor(Color.WHITE);
                rbPurple.setTextColor(Color.WHITE);
                rbPink.setTextColor(Color.WHITE);
            } else {
                mainLayout.setBackgroundColor(Color.parseColor("#FFF5F8"));
                cardProfile.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
                cardForm.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
                tvAppTitle.setTextColor(Color.parseColor("#D81B60"));
                etFullName.setTextColor(Color.BLACK);
                etFullName.setHintTextColor(Color.GRAY);
                etDOB.setTextColor(Color.BLACK);
                etDOB.setHintTextColor(Color.GRAY);
                tvThemeHeader.setTextColor(Color.parseColor("#555555"));
                tvDarkLabel.setTextColor(Color.parseColor("#555555"));
                rbRed.setTextColor(Color.BLACK);
                rbPurple.setTextColor(Color.BLACK);
                rbPink.setTextColor(Color.BLACK);
            }
        });

        // מעבר למסך השני (MainActivity2)
        btnCreateCard.setOnClickListener(v -> {
            String name = etFullName.getText() != null ? etFullName.getText().toString() : "";
            String dob = etDOB.getText() != null ? etDOB.getText().toString() : "";

            String selectedColor = "purple";
            int selectedRadioId = rgColors.getCheckedRadioButtonId();
            if (selectedRadioId == R.id.rbRed) {
                selectedColor = "red";
            } else if (selectedRadioId == R.id.rbPink) {
                selectedColor = "pink";
            }

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("USER_NAME", name);
            intent.putExtra("USER_DOB", dob);
            intent.putExtra("IMAGE_RES_ID", profileImages[currentImageIndex]);
            intent.putExtra("BG_COLOR", selectedColor);
            startActivity(intent);
        });
    }
}
