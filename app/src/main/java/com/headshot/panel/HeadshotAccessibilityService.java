package com.headshot.panel;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Path;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;

public class HeadshotAccessibilityService extends AccessibilityService {

 private static final long DRAG_INTERVAL_MS = 180L;
 private static final long DRAG_DURATION_MS = 90L;

 private final Handler handler = new Handler(Looper.getMainLooper());

 private WindowManager windowManager;
 private TextView floatingButton;
 private boolean isRunning = false;

 private final Runnable dragRunnable = new Runnable() {
 @Override
 public void run() {
 if (!isRunning) {
 return;
 }

 performHeadDrag();
 handler.postDelayed(this, DRAG_INTERVAL_MS);
 }
 };

 @Override
 protected void onServiceConnected() {
 super.onServiceConnected();
 windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
 showFloatingButton();
 }

 private void showFloatingButton() {
 if (floatingButton != null || windowManager == null) {
 return;
 }

 floatingButton = new TextView(this);
 floatingButton.setText("HS OFF");
 floatingButton.setTextColor(Color.WHITE);
 floatingButton.setTextSize(16);
 floatingButton.setGravity(Gravity.CENTER);
 floatingButton.setPadding(28, 20, 28, 20);

 GradientDrawable background = new GradientDrawable();
 background.setColor(Color.rgb(190, 45, 55));
 background.setCornerRadius(45);
 floatingButton.setBackground(background);

 WindowManager.LayoutParams params = new WindowManager.LayoutParams(
 WindowManager.LayoutParams.WRAP_CONTENT,
 WindowManager.LayoutParams.WRAP_CONTENT,
 WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY,
 WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
 PixelFormat.TRANSLUCENT
 );

 params.gravity = Gravity.TOP | Gravity.START;
 params.x = 25;
 params.y = 220;

 floatingButton.setOnClickListener(v -> {
 if (isRunning) {
 stopHeadDrag();
 } else {
 startHeadDrag();
 }
 });

 windowManager.addView(floatingButton, params);
 }

 private void startHeadDrag() {
 isRunning = true;
 updateFloatingButton();
 handler.removeCallbacks(dragRunnable);
 handler.post(dragRunnable);
 }

 private void stopHeadDrag() {
 isRunning = false;
 handler.removeCallbacks(dragRunnable);
 updateFloatingButton();
 }

 private void updateFloatingButton() {
 if (floatingButton == null) {
 return;
 }

 GradientDrawable background = new GradientDrawable();
 background.setCornerRadius(45);

 if (isRunning) {
 floatingButton.setText("HS ON");
 background.setColor(Color.rgb(20, 165, 85));
 } else {
 floatingButton.setText("HS OFF");
 background.setColor(Color.rgb(190, 45, 55));
 }

 floatingButton.setBackground(background);
 }

 private void performHeadDrag() {
 DisplayMetrics metrics = getResources().getDisplayMetrics();

 float screenWidth = metrics.widthPixels;
 float screenHeight = metrics.heightPixels;

 float dragX = screenWidth * 0.78f;
 float startY = screenHeight * 0.58f;
 float endY = screenHeight * 0.43f;

 Path dragPath = new Path();
 dragPath.moveTo(dragX, startY);
 dragPath.lineTo(dragX, endY);

 GestureDescription.StrokeDescription stroke =
 new GestureDescription.StrokeDescription(
 dragPath,
 0L,
 DRAG_DURATION_MS
 );

 GestureDescription gesture =
 new GestureDescription.Builder()
.addStroke(stroke)
.build();

 dispatchGesture(gesture, null, null);
 }

 private void removeFloatingButton() {
 handler.removeCallbacks(dragRunnable);
 isRunning = false;

 if (floatingButton != null && windowManager != null) {
 windowManager.removeView(floatingButton);
 floatingButton = null;
 }
 }

 @Override
 public void onAccessibilityEvent(AccessibilityEvent event) {
 // Floating button aur gesture injection ke liye events ki zaroorat nahi hai.
 }

 @Override
 public void onInterrupt() {
 stopHeadDrag();
 }

 @Override
 public boolean onUnbind(android.content.Intent intent) {
 removeFloatingButton();
 return super.onUnbind(intent);
 }

 @Override
 public void onDestroy() {
 removeFloatingButton();
 super.onDestroy();
 }
}
