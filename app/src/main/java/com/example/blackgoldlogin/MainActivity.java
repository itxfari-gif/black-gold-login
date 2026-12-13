package com.example.blackgoldlogin;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.text.method.PasswordTransformationMethod;
import android.text.method.HideReturnsTransformationMethod;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int GOLD = Color.rgb(212, 175, 55);
    private static final int BLACK = Color.rgb(8, 8, 8);
    private static final int PANEL = Color.rgb(19, 19, 19);
    private EditText username;
    private EditText password;
    private boolean passwordVisible = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(BLACK);
        getWindow().setNavigationBarColor(BLACK);
        buildScreen();
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(BLACK);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(dp(28), dp(36), dp(28), dp(28));
        scroll.addView(root);

        TextView logo = new TextView(this);
        logo.setText("◆");
        logo.setTextColor(GOLD);
        logo.setTextSize(42);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, dp(64)));

        TextView title = new TextView(this);
        title.setText("WELCOME BACK");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(-1, -2);
        titleLp.topMargin = dp(12);
        root.addView(title, titleLp);

        TextView subtitle = new TextView(this);
        subtitle.setText("Sign in to continue");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(14);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(-1, -2);
        subLp.topMargin = dp(8);
        subLp.bottomMargin = dp(34);
        root.addView(subtitle, subLp);

        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(20), dp(24), dp(20), dp(24));
        panel.setBackground(roundRect(PANEL, GOLD, 1, 18));
        root.addView(panel, new LinearLayout.LayoutParams(-1, -2));

        addLabel(panel, "USERNAME");
        username = makeField("Enter username", InputType.TYPE_CLASS_TEXT);
        panel.addView(username, fieldParams());

        TextView passwordLabel = new TextView(this);
        passwordLabel.setText("PASSWORD");
        passwordLabel.setTextColor(GOLD);
        passwordLabel.setTextSize(12);
        passwordLabel.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(-1, -2);
        labelLp.topMargin = dp(20);
        labelLp.bottomMargin = dp(8);
        panel.addView(passwordLabel, labelLp);

        password = makeField("Enter password",
                InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        password.setTransformationMethod(PasswordTransformationMethod.getInstance());
        panel.addView(password, fieldParams());

        TextView show = new TextView(this);
        show.setText("SHOW PASSWORD");
        show.setTextColor(GOLD);
        show.setTextSize(12);
        show.setGravity(Gravity.RIGHT);
        show.setPadding(0, dp(12), 0, dp(4));
        show.setOnClickListener(v -> {
            int cursor = password.getSelectionStart();
            passwordVisible = !passwordVisible;
            password.setTransformationMethod(passwordVisible
                    ? HideReturnsTransformationMethod.getInstance()
                    : PasswordTransformationMethod.getInstance());
            password.setSelection(Math.max(0, cursor));
            show.setText(passwordVisible ? "HIDE PASSWORD" : "SHOW PASSWORD");
        });
        panel.addView(show, new LinearLayout.LayoutParams(-1, -2));

        Button signIn = new Button(this);
        signIn.setText("SIGN IN");
        signIn.setTextColor(BLACK);
        signIn.setTextSize(14);
        signIn.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        signIn.setAllCaps(false);
        signIn.setBackground(roundRect(GOLD, GOLD, 1, 12));
        LinearLayout.LayoutParams buttonLp = new LinearLayout.LayoutParams(-1, dp(54));
        buttonLp.topMargin = dp(26);
        panel.addView(signIn, buttonLp);

        signIn.setOnClickListener(v -> {
            String user = username.getText().toString().trim();
            String pass = password.getText().toString();
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter both fields to preview the form.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "UI demo only. No credentials were saved or sent.",
                        Toast.LENGTH_LONG).show();
                password.setText("");
            }
        });

        TextView note = new TextView(this);
        note.setText("DEMO UI  •  AUTHENTICATION NOT CONNECTED");
        note.setTextColor(Color.GRAY);
        note.setTextSize(10);
        note.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams noteLp = new LinearLayout.LayoutParams(-1, -2);
        noteLp.topMargin = dp(24);
        root.addView(note, noteLp);

        setContentView(scroll);
    }

    private void addLabel(LinearLayout parent, String text) {
        TextView label = new TextView(this);
        label.setText(text);
        label.setTextColor(GOLD);
        label.setTextSize(12);
        label.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.bottomMargin = dp(8);
        parent.addView(label, lp);
    }

    private EditText makeField(String hint, int inputType) {
        EditText field = new EditText(this);
        field.setSingleLine(true);
        field.setTextColor(Color.WHITE);
        field.setHintTextColor(Color.GRAY);
        field.setHint(hint);
        field.setTextSize(15);
        field.setInputType(inputType);
        field.setPadding(dp(14), 0, dp(14), 0);
        field.setBackground(roundRect(BLACK, GOLD, 1, 10));
        return field;
    }

    private LinearLayout.LayoutParams fieldParams() {
        return new LinearLayout.LayoutParams(-1, dp(54));
    }

    private GradientDrawable roundRect(int fill, int stroke, int strokeWidth, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(dp(radius));
        d.setStroke(dp(strokeWidth), stroke);
        return d;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
