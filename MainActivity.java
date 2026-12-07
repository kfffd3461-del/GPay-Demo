package com.example.gpaydemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    int blue = Color.rgb(26,115,232);
    LinearLayout page;
    TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size);
        t.setTextColor(color); if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setPadding(0,8,0,8); return t;
    }
    void button(String label, String message) {
        Button b = new Button(this); b.setText(label);
        b.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("DEMO ONLY").setMessage(message)
            .setPositiveButton("OK", null).show());
        page.addView(b);
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        page = new LinearLayout(this); page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(24,22,24,24); page.setBackgroundColor(Color.WHITE);
        scroll.addView(page); setContentView(scroll);

        TextView watermark = text("DEMO • NOT GOOGLE PAY", 13, Color.WHITE, true);
        watermark.setGravity(Gravity.CENTER); watermark.setBackgroundColor(0xFFB3261E);
        page.addView(watermark);
        TextView header = text("Pay Demo", 28, Color.BLACK, true);
        page.addView(header);
        TextView profile = text("●  Demo User     ⌄", 18, Color.DKGRAY, true);
        page.addView(profile);
        page.addView(text("Account balance (sample)", 15, Color.GRAY, false));
        page.addView(text("₹ 12,500.00", 32, Color.BLACK, true));
        page.addView(text("This is fictional demo data. No bank account is connected.", 13, Color.GRAY, false));

        button("Scan any QR (demo)", "QR scanning and payments are disabled in this demo.");
        button("Pay contacts (demo)", "No money will be sent. This is a UI demonstration only.");
        button("Check balance (demo)", "Sample balance: ₹12,500.00");
        page.addView(text("Recent activity", 21, Color.BLACK, true));
        String[] rows = {"Demo Store     •     ₹250.00     •     SUCCESS (SIMULATED)",
                         "Coffee Shop    •     ₹120.00     •     SUCCESS (SIMULATED)",
                         "Sample Transfer •    ₹500.00     •     SUCCESS (SIMULATED)"};
        for (String row : rows) {
            TextView item = text(row, 14, Color.DKGRAY, false);
            item.setPadding(0,16,0,16); page.addView(item);
            View line = new View(this); line.setBackgroundColor(0xFFE5E5E5);
            page.addView(line, new LinearLayout.LayoutParams(-1,1));
        }
        TextView footer = text("DEMO APP — NOT AFFILIATED WITH GOOGLE.\nAll names, balances and transactions are fictional.", 12, 0xFFB3261E, true);
        footer.setPadding(0,24,0,10); page.addView(footer);
    }
}
