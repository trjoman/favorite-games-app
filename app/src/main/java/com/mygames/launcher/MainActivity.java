package com.mygames.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    private WebView webView;
    private LinearLayout menuLayout;

    private final String[] gameNames = {
        "1. Jack the Giant Hunter (PG Soft)",
        "2. Wonders of Giza Pyramid (Live 22)",
        "3. Aviator (Spribe)",
        "4. Gates of Olympus (Pragmatic)",
        "5. Fortune Tiger (PG Soft)"
    };

    private final String[] gameUrls = {
        "https://mostbet.com",
        "https://mostbet.com",
        "https://mostbet.com",
        "https://mostbet.com",
        "https://mostbet.com"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        menuLayout = findViewById(R.id.menuLayout);
        webView = findViewById(R.id.webView);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setDatabaseEnabled(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        CookieManager.getInstance().setAcceptCookie(true);
        webView.setWebViewClient(new WebViewClient());

        int[] btnIds = {R.id.btnGame1, R.id.btnGame2, R.id.btnGame3, R.id.btnGame4, R.id.btnGame5};
        for (int i = 0; i < 5; i++) {
            Button btn = findViewById(btnIds[i]);
            btn.setText(gameNames[i]);
            final String url = gameUrls[i];
            btn.setOnClickListener(v -> openGame(url));
        }
    }

    private void openGame(String url) {
        menuLayout.setVisibility(View.GONE);
        webView.setVisibility(View.VISIBLE);
        webView.loadUrl(url);
    }

    @Override
    public void onBackPressed() {
        if (webView.getVisibility() == View.VISIBLE) {
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                webView.setVisibility(View.GONE);
                webView.loadUrl("about:blank");
                menuLayout.setVisibility(View.VISIBLE);
            }
        } else {
            super.onBackPressed();
        }
    }
}
