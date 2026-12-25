package com.headshot.panel;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

 @Override
 protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState);

 ScrollView scrollView = new ScrollView(this);
 scrollView.setFillViewport(true);
 scrollView.setBackgroundColor(Color.rgb(15, 18, 28));

 LinearLayout layout = new LinearLayout(this);
 layout.setOrientation(LinearLayout.VERTICAL);
 layout.setGravity(Gravity.CENTER_HORIZONTAL);
 layout.setPadding(45, 70, 45, 70);

 scrollView.addView(
 layout,
 new ScrollView.LayoutParams(
 ViewGroup.LayoutParams.MATCH_PARENT,
 ViewGroup.LayoutParams.WRAP_CONTENT
 )
 );

 TextView title = new TextView(this);
 title.setText("FF HEADSHOT PANEL");
 title.setTextColor(Color.rgb(70, 255, 150));
 title.setTextSize(28);
 title.setGravity(Gravity.CENTER);
 title.setPadding(0, 20, 0, 40);
 layout.addView(title);

 TextView instructions = new TextView(this);
 instructions.setText(
 "ISTEMAAL KARNE KA TARIKA\n\n" +
 "1. Neeche wala button dabao.\n\n" +
 "2. Accessibility settings mein FF Headshot Panel dhundo.\n\n" +
 "3. Service ko ON karo aur Allow do.\n\n" +
 "4. Screen par HS OFF floating button aayega.\n\n" +
 "5. Free Fire kholo aur HS ON kar do.\n\n" +
 "6. Auto head-drag band karne ke liye button dobara dabao.\n\n" +
 "NOTE: Yeh non-root auto-drag panel hai. Enemy detection aur guaranteed headshot nahi hai."
 );
 instructions.setTextColor(Color.WHITE);
 instructions.setTextSize(17);
 instructions.setLineSpacing(8, 1);
 instructions.setPadding(0, 0, 0, 45);
 layout.addView(instructions);

 Button permissionButton = new Button(this);
 permissionButton.setText("ACCESSIBILITY PERMISSION DO");
 permissionButton.setTextSize(16);
 permissionButton.setOnClickListener(v -> openAccessibilitySettings());
 layout.addView(
 permissionButton,
 new LinearLayout.LayoutParams(
 ViewGroup.LayoutParams.MATCH_PARENT,
 ViewGroup.LayoutParams.WRAP_CONTENT
 )
 );

 setContentView(scrollView);
 }

 private void openAccessibilitySettings() {
 try {
 startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
 } catch (ActivityNotFoundException exception) {
 Toast.makeText(
 this,
 "Accessibility settings open nahi ho saki",
 Toast.LENGTH_LONG
 ).show();
 }
 }
}
