package com.robloxmobilestudio

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val view = WebView(this)
        view.settings.javaScriptEnabled = true
        view.settings.domStorageEnabled = true\n        // Allow the local editor page to load its HTTPS-hosted Three.js modules.\n        view.settings.allowUniversalAccessFromFileURLs = true
        view.webViewClient = WebViewClient()
        view.webChromeClient = WebChromeClient()
        setContentView(view)
        view.loadUrl("file:///android_asset/index.html")
    }
}
