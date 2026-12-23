package com.example.unfollow;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.*;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(48, 120, 48, 48);
        TextView t = new TextView(this);
        t.setTextSize(18);
        t.setText("1) فعّل الخدمة من الزر بالأسفل\n2) افتح تيك توك ثم قائمة (أتابعه)\n3) اضغط الزر العائم (اجمع / نفّذ)");
        Button btn = new Button(this);
        btn.setText("تفعيل الخدمة");
        btn.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        ImageView logo = new ImageView(this);
        logo.setImageResource(R.drawable.logo);
        l.addView(logo, new LinearLayout.LayoutParams(-1, 360));
        l.addView(t);
        l.addView(btn);
        setContentView(l);
        // شاشة الدخول بالشعار
        ImageView splash = new ImageView(this);
        splash.setImageResource(R.drawable.logo);
        splash.setBackgroundColor(0xFF121212);
        splash.setPadding(200, 200, 200, 200);
        addContentView(splash, new android.view.ViewGroup.LayoutParams(-1, -1));
        splash.postDelayed(() -> splash.setVisibility(android.view.View.GONE), 1500);
    }
}