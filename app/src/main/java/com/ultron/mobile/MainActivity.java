
package com.ultron.mobile;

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
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("ULTRON MOBILE");
        title.setTextSize(30);
        title.setTextColor(Color.RED);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("Your Personal AI Assistant");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(18);

        EditText input = new EditText(this);
        input.setHint("Ask Ultron something...");

        Button send = new Button(this);
        send.setText("ACTIVATE ULTRON");

        TextView response = new TextView(this);
        response.setTextColor(Color.GREEN);

        send.setOnClickListener(v -> {
            String question = input.getText().toString();
            response.setText(question.isEmpty()
                ? "Enter a message first."
                : "Ultron is ready!");
        });

        layout.addView(title);
        layout.addView(subtitle);
        layout.addView(input);
        layout.addView(send);
        layout.addView(response);

        setContentView(layout);
    }
}
