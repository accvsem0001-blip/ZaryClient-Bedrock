package com.zary.client;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String MINECRAFT_PACKAGE = "com.mojang.minecraftpe";
    private static final int BG = Color.rgb(8, 12, 10);
    private static final int PANEL = Color.rgb(17, 25, 20);
    private static final int GREEN = Color.rgb(65, 220, 112);
    private static final int MUTED = Color.rgb(145, 160, 149);
    private LinearLayout content;
    private TextView gameStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        getWindow().getDecorView().setSystemUiVisibility(0);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BG);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(20), dp(24), dp(20), dp(28));
        scroll.addView(content);
        setContentView(scroll);

        buildHome();
    }

    private void buildHome() {
        content.removeAllViews();

        TextView brand = text("ZARY CLIENT", 27, Color.WHITE, true);
        content.addView(brand);

        TextView edition = text("BEDROCK EDITION  •  ANDROID", 11, GREEN, true);
        LinearLayout.LayoutParams ep = params();
        ep.topMargin = dp(5);
        content.addView(edition, ep);

        LinearLayout versionCard = panel();
        versionCard.setOrientation(LinearLayout.VERTICAL);
        TextView version = text("MINECRAFT BEDROCK", 12, MUTED, true);
        versionCard.addView(version);
        TextView versionNumber = text("1.26.30.5", 22, Color.WHITE, true);
        LinearLayout.LayoutParams vp = params();
        vp.topMargin = dp(6);
        versionCard.addView(versionNumber, vp);
        LinearLayout.LayoutParams cp = params();
        cp.topMargin = dp(24);
        content.addView(versionCard, cp);

        LinearLayout statusCard = panel();
        statusCard.setOrientation(LinearLayout.VERTICAL);
        TextView statusTitle = text("СОСТОЯНИЕ ИГРЫ", 11, MUTED, true);
        statusCard.addView(statusTitle);
        gameStatus = text("", 14, Color.WHITE, true);
        LinearLayout.LayoutParams sp = params();
        sp.topMargin = dp(8);
        statusCard.addView(gameStatus, sp);
        LinearLayout.LayoutParams stp = params();
        stp.topMargin = dp(10);
        content.addView(statusCard, stp);
        refreshGameStatus();

        Button launch = button("ЗАПУСТИТЬ MINECRAFT");
        LinearLayout.LayoutParams lp = params();
        lp.topMargin = dp(16);
        content.addView(launch, lp);
        launch.setOnClickListener(v -> launchMinecraft());

        addSectionTitle("МОДУЛИ ZARY");
        addFeature("HUD", "Информация на игровом экране", "Требует игровой интеграции");
        addFeature("FPS / CPS", "Счётчики кадров и нажатий", "Требует игровой интеграции");
        addFeature("Armor HUD", "Отображение брони", "Требует игрового API");
        addFeature("Zoom", "Приближение изображения", "Пока недоступно извне");
        addFeature("Fulbright", "Повышенная яркость", "Требует поддержки игры");
        addFeature("Motion Blur", "Эффект размытия движения", "Пока недоступно извне");
        addFeature("Quick Drop", "Быстрый выброс предмета", "Требует игрового управления");
        addFeature("F5 / Freelook", "Камера и свободный обзор", "Пока недоступно извне");
        addFeature("Команды", "Быстрые команды мира или сервера", "Зависит от прав и API");

        TextView note = text(
            "ВАЖНО: это первая версия приложения-компаньона. Переключатели не изображают работу игровых модов: подключение каждой функции будем проверять отдельно. Файлы Minecraft приложение не изменяет.",
            12, MUTED, false
        );
        LinearLayout.LayoutParams np = params();
        np.topMargin = dp(20);
        content.addView(note, np);
    }

    private void refreshGameStatus() {
        boolean installed = getPackageManager().getLaunchIntentForPackage(MINECRAFT_PACKAGE) != null;
        gameStatus.setText(installed ? "Minecraft обнаружен" : "Minecraft не обнаружен");
        gameStatus.setTextColor(installed ? GREEN : Color.rgb(255, 190, 90));
    }

    private void launchMinecraft() {
        Intent intent = getPackageManager().getLaunchIntentForPackage(MINECRAFT_PACKAGE);
        if (intent == null) {
            Toast.makeText(this,
                "Не удалось найти Minecraft по стандартному идентификатору пакета.",
                Toast.LENGTH_LONG).show();
            refreshGameStatus();
            return;
        }
        try {
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Не удалось запустить Minecraft.", Toast.LENGTH_LONG).show();
        }
    }

    private void addSectionTitle(String value) {
        TextView title = text(value, 12, GREEN, true);
        LinearLayout.LayoutParams p = params();
        p.topMargin = dp(26);
        p.bottomMargin = dp(10);
        content.addView(title, p);
    }

    private void addFeature(String name, String description, String status) {
        LinearLayout card = panel();
        card.setOrientation(LinearLayout.VERTICAL);

        TextView title = text(name, 15, Color.WHITE, true);
        card.addView(title);

        TextView desc = text(description, 12, MUTED, false);
        LinearLayout.LayoutParams dp = params();
        dp.topMargin = dp(4);
        card.addView(desc, dp);

        TextView state = text(status, 11, Color.rgb(255, 190, 90), true);
        LinearLayout.LayoutParams st = params();
        st.topMargin = dp(8);
        card.addView(state, st);

        LinearLayout.LayoutParams p = params();
        p.bottomMargin = dp(8);
        content.addView(card, p);
    }

    private LinearLayout panel() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(15), dp(16), dp(15));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(PANEL);
        bg.setCornerRadius(dp(14));
        box.setBackground(bg);
        return box;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setTextColor(Color.rgb(4, 18, 9));
        b.setTextSize(14);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setAllCaps(false);
        b.setPadding(dp(14), dp(9), dp(14), dp(9));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(GREEN);
        bg.setCornerRadius(dp(12));
        b.setBackground(bg);
        return b;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private LinearLayout.LayoutParams params() {
        return new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
