package com.sonicexe2dhack;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(12, 8, 18));
        layout.setPadding(25, 25, 25, 25);

        TextView title = new TextView(this);
        title.setText("SONIC EXE 2D HACK");
        title.setTextColor(Color.RED);
        title.setTextSize(27);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("ANDROID • NO ROOT");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(15);

        layout.addView(title);
        layout.addView(subtitle);

        String[] options = {
            "MODS", "EDITOR", "CONSOLE",
            "EXPLORER", "SERVER", "SETTINGS"
        };

        for (String option : options) {
            Button button = new Button(this);
            button.setText(option);
            layout.addView(button);
        }

        setContentView(layout);
    }
          }
