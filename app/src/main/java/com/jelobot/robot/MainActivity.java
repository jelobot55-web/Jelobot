package com.jl.robot;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Rebuild entry point for JL Robot 7.6.
 *
 * The APK is a compiled artifact, not the original editable source project.
 * Original runtime features must be reconstructed and tested before release.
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
        title.setText("JL ROBOT 7.6");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("Reconstrucción del proyecto original");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(16);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams =
                new LinearLayout.LayoutParams(-1, -2);
        subtitleParams.bottomMargin = 36;
        root.addView(subtitle, subtitleParams);

        status = new TextView(this);
        status.setText("Base Android configurada. Las funciones originales aún deben integrarse.");
        status.setTextColor(Color.WHITE);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams =
                new LinearLayout.LayoutParams(-1, -2);
        statusParams.bottomMargin = 24;
        root.addView(status, statusParams);

        Button check = new Button(this);
        check.setText("Comprobar instalación");
        check.setOnClickListener(v ->
                status.setText("JL Robot 7.6: la aplicación base está ejecutándose."));
        root.addView(check, new LinearLayout.LayoutParams(-1, -2));

        setContentView(root);
    }
}
