package com.example.githubapkdemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    int count = 0;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(48, 48, 48, 48);
        box.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("GitHub APK Demo");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(40,40,40));
        title.setGravity(Gravity.CENTER);

        TextView counter = new TextView(this);
        counter.setText("Button pressed: 0");
        counter.setTextSize(20);
        counter.setGravity(Gravity.CENTER);
        counter.setPadding(0, 30, 0, 30);

        Button button = new Button(this);
        button.setText("TEST BUILD 🚀");
        button.setOnClickListener(v -> {
            count++;
            counter.setText("Button pressed: " + count);
        });

        box.addView(title);
        box.addView(counter);
        box.addView(button);
        setContentView(box);
    }
}