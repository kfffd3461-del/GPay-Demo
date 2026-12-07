
package com.example.gpaydemo;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.WHITE);

        TextView demo = new TextView(this);
        demo.setText("DEMO - NOT GOOGLE PAY");
        demo.setTextColor(Color.WHITE);
        demo.setBackgroundColor(Color.RED);
        demo.setGravity(Gravity.CENTER);
        demo.setPadding(10, 15, 10, 15);
        layout.addView(demo);

        TextView title = new TextView(this);
        title.setText("Pay Demo");
        title.setTextSize(28);
        title.setTextColor(Color.BLACK);
        layout.addView(title);

        TextView balance = new TextView(this);
        balance.setText("Sample Balance\n₹12,500.00");
        balance.setTextSize(25);
        balance.setTextColor(Color.BLACK);
        balance.setPadding(0, 30, 0, 30);
        layout.addView(balance);

        Button pay = new Button(this);
        pay.setText("Demo Payment");
        pay.setOnClickListener(v ->
            Toast.makeText(this,
                "Demo only - No money transferred",
                Toast.LENGTH_LONG).show());
        layout.addView(pay);

        setContentView(layout);
    }
}
