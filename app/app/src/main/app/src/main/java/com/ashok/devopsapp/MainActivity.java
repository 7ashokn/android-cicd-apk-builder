package com.ashok.devopsapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("DevOps CI/CD Android App\nBuilt via GitHub Actions!");
        title.setTextSize(20);
        title.setGravity(Gravity.CENTER);

        Button btn = new Button(this);
        btn.setText("Check Pipeline Status");
        btn.setOnClickListener(v ->
            Toast.makeText(this, "Build Successful - APK Verified!", Toast.LENGTH_SHORT).show()
        );

        layout.addView(title);
        layout.addView(btn);
        setContentView(layout);
    }
}
