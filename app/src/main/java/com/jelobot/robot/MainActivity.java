package com.jelobot.robot;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Clean starter project for rebuilding JL Robot.
 * The original APK does not contain the original editable project or source code.
 * Reimplement original features here as they are specified and validated.
 */
public class MainActivity extends Activity {
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(32, 32, 32, 32);
        root.setBackgroundColor(Color.rgb(12, 18, 32));

        TextView title = new TextView(this);
        title.setText("JL ROBOT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("Tu asistente inteligente");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams =
                new LinearLayout.LayoutParams(-1, -2);
        subtitleParams.bottomMargin = 36;
        root.addView(subtitle, subtitleParams);

        status = new TextView(this);
        status.setText("Proyecto base creado. Las funciones originales deben reconstruirse.");
        status.setTextColor(Color.WHITE);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams =
                new LinearLayout.LayoutParams(-1, -2);
        statusParams.bottomMargin = 24;
        root.addView(status, statusParams);

        Button setup = new Button(this);
        setup.setText("Comprobar proyecto");
        setup.setOnClickListener(v ->
                status.setText("JL Robot está ejecutándose. Falta integrar las funciones originales."));
        root.addView(setup, new LinearLayout.LayoutParams(-1, -2));

        setContentView(root);
    }
}
