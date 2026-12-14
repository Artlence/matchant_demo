package com.attrace.demo;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.mmp.attribution.AttributionResult;
import com.mmp.attribution.MmpAttribution;

public final class MainActivity extends Activity {
    private TextView trackingCode;
    private TextView attributionSource;
    private boolean hasDeepLinkResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MmpAttribution.init(this, "oodsgfbth37dga");

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(237, 245, 240));
        root.setPadding(dp(24), dp(24), dp(24), dp(24));

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(32), dp(32), dp(32), dp(32));
        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.WHITE);
        background.setCornerRadius(dp(28));
        card.setBackground(background);

        ImageView icon = new ImageView(this);
        icon.setImageResource(R.drawable.ic_matchant);
        card.addView(icon, new LinearLayout.LayoutParams(dp(56), dp(56)));

        TextView title = addText(card, getApplicationInfo().loadLabel(getPackageManager()), 34, 16);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        addText(card, getString(R.string.launch_success), 17, 16);
        TextView trackingTitle = addText(card, getString(R.string.tracking_code), 17, 16);
        trackingTitle.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        trackingCode = addText(card, getString(R.string.attribution_pending), 17, 4);
        attributionSource = addText(card, "", 15, 4);
        attributionSource.setVisibility(View.GONE);

        int availableWidth = getResources().getConfiguration().screenWidthDp - 48;
        int cardWidth = availableWidth > 0 ? dp(Math.min(380, availableWidth)) : FrameLayout.LayoutParams.WRAP_CONTENT;
        root.addView(card, new FrameLayout.LayoutParams(cardWidth, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER));
        setContentView(root);

        handleAttributionIntent(getIntent());
        MmpAttribution.getResult(result -> runOnUiThread(() -> {
            if (!isFinishing() && !isDestroyed() && !hasDeepLinkResult) {
                showAttribution(result);
            }
        }));
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleAttributionIntent(intent);
    }

    private void handleAttributionIntent(Intent intent) {
        Uri uri = intent.getData();
        if(uri != null){
            AttributionResult result = MmpAttribution.handleUri(uri);
            if (result != null && result.isAttributed()) {
                hasDeepLinkResult = true;
                showAttribution(result);
            }
        }
    }

    private void showAttribution(AttributionResult result) {
        if (result != null && result.isAttributed()) {
            trackingCode.setText(result.getTrackingCode());
            trackingCode.setTypeface(Typeface.MONOSPACE);
            trackingCode.setTextIsSelectable(true);
            attributionSource.setText(result.isDeepLink()
                    ? R.string.attribution_deep_link : R.string.attribution_resolve);
            attributionSource.setVisibility(View.VISIBLE);
        } else {
            trackingCode.setText(R.string.attribution_unavailable);
            trackingCode.setTypeface(Typeface.DEFAULT);
            trackingCode.setTextIsSelectable(false);
            attributionSource.setVisibility(View.GONE);
        }
    }

    private TextView addText(LinearLayout parent, CharSequence label, int size, int topMargin) {
        TextView text = new TextView(this);
        text.setText(label);
        text.setTextSize(size);
        text.setTextColor(Color.rgb(20, 46, 38));
        text.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams placement = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        placement.topMargin = dp(topMargin);
        parent.addView(text, placement);
        return text;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
