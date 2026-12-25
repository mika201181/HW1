package com.example.myapplication;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {

    private boolean isActive = true; // מצב הסטטוס

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        LinearLayout previewMainLayout = findViewById(R.id.previewMainLayout);
        ImageView imgPreviewProfile = findViewById(R.id.imgPreviewProfile);
        TextView tvPreviewName = findViewById(R.id.tvPreviewName);
        TextView tvPreviewDOB = findViewById(R.id.tvPreviewDOB);
        TextView tvStatusBadge = findViewById(R.id.tvStatusBadge);
        Button btnEdit = findViewById(R.id.btnEdit);

        // קבלת הנתונים מהמסך הראשון
        Intent intent = getIntent();
        String name = intent != null ? intent.getStringExtra("USER_NAME") : null;
        String dob = intent != null ? intent.getStringExtra("USER_DOB") : null;
        int imageResId = intent != null ? intent.getIntExtra("IMAGE_RES_ID", R.drawable.im1) : R.drawable.im1;
        String bgColor = intent != null ? intent.getStringExtra("BG_COLOR") : null;

        if (name == null) name = "";
        if (dob == null) dob = "";

        // הצגת השם ותאריך הלידה
        tvPreviewName.setText(name.isEmpty() ? "No Name Provided" : name);
        tvPreviewDOB.setText(dob.isEmpty() ? "No Date Provided" : dob);
        imgPreviewProfile.setImageResource(imageResId);

        // שינוי צבע הרקע בהתאם לבחירה (Red / Pink / Purple)
        if ("red".equals(bgColor) || "burgundy".equals(bgColor)) {
            previewMainLayout.setBackgroundColor(Color.parseColor("#E57373")); // Vibrant red
        } else if ("pink".equals(bgColor)) {
            previewMainLayout.setBackgroundColor(Color.parseColor("#F8BBD0")); // ורוד עדין
        } else {
            previewMainLayout.setBackgroundColor(Color.parseColor("#E1BEE7")); // סגול עדין
        }

        // בלחיצה על ה-Status: מחליף בין ACTIVE (ירוק) ל-INACTIVE (אדום)
        tvStatusBadge.setOnClickListener(v -> {
            if (isActive) {
                tvStatusBadge.setText("INACTIVE");
                tvStatusBadge.setBackgroundColor(Color.parseColor("#E53935")); // אדום
                isActive = false;
            } else {
                tvStatusBadge.setText("ACTIVE");
                tvStatusBadge.setBackgroundColor(Color.parseColor("#4CAF50")); // ירוק
                isActive = true;
            }
        });

        // חזרה למסך הראשון
        btnEdit.setOnClickListener(v -> finish());
    }
}
