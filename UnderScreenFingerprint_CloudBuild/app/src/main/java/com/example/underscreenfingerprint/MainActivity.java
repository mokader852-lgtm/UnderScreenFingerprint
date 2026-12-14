package com.example.underscreenfingerprint;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root;
    TextView status, clock;
    TextView fingerprint;
    boolean unlocked = false;

    GradientDrawable bg(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        if (stroke > 0) d.setStroke(3, stroke);
        return d;
    }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setSystemUiVisibility(
            View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        showLock();
    }

    void showLock() {
        unlocked = false;
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 28, 28, 28);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{0xff101b55, 0xff080b2b, 0xff25105b}));
        setContentView(root);

        TextView date = new TextView(this);
        date.setText("MONDAY  •  PHONE DEMO");
        date.setTextColor(0xffb9dfff); date.setTextSize(13);
        date.setGravity(Gravity.CENTER);
        root.addView(date);

        clock = new TextView(this);
        clock.setText("10:24");
        clock.setTextColor(Color.WHITE); clock.setTextSize(48);
        clock.setGravity(Gravity.CENTER);
        clock.setPadding(0, 24, 0, 8);
        root.addView(clock);

        TextView title = new TextView(this);
        title.setText("شاشة القفل");
        title.setTextColor(Color.WHITE); title.setTextSize(23);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        status = new TextView(this);
        status.setText("المس علامة البصمة لبدء المحاكاة");
        status.setTextColor(0xffd8eaff); status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, 65, 0, 20);
        root.addView(status);

        fingerprint = new TextView(this);
        fingerprint.setText("◎\n☷");
        fingerprint.setText("◉");
        fingerprint.setTextSize(58);
        fingerprint.setTextColor(0xff57dcff);
        fingerprint.setGravity(Gravity.CENTER);
        fingerprint.setBackground(bg(0xff101b55, 0xff42d7ff, 180));
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(150,150);
        fp.gravity = Gravity.CENTER;
        root.addView(fingerprint, fp);
        fingerprint.setOnClickListener(v -> scan());

        TextView hint = new TextView(this);
        hint.setText("اضغط على البصمة");
        hint.setTextColor(0xff9fb8e8); hint.setTextSize(13);
        hint.setGravity(Gravity.CENTER); hint.setPadding(0,18,0,0);
        root.addView(hint);
    }

    void scan() {
        if (unlocked) return;
        status.setText("جاري قراءة البصمة...");
        fingerprint.setTextColor(0xffffff88);
        fingerprint.animate().scaleX(1.12f).scaleY(1.12f).setDuration(250).withEndAction(() -> {
            fingerprint.animate().scaleX(1f).scaleY(1f).setDuration(250).start();
        }).start();
        fingerprint.postDelayed(() -> {
            unlocked = true;
            status.setText("✓ تمت المحاكاة بنجاح");
            fingerprint.setText("✓");
            fingerprint.setTextColor(0xff72ff9c);
            fingerprint.setBackground(bg(0xff123c38, 0xff72ff9c, 180));
            TextView again = new TextView(this);
            again.setText("إعادة قفل المحاكاة");
            again.setTextColor(Color.WHITE); again.setTextSize(15);
            again.setGravity(Gravity.CENTER);
            again.setPadding(28,22,28,22);
            again.setBackground(bg(0x332ffffff, 0xff8bbcff, 50));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-2,-2);
            p.gravity = Gravity.CENTER; p.topMargin = 35;
            root.addView(again,p);
            again.setOnClickListener(v -> showLock());
        }, 1300);
    }
}