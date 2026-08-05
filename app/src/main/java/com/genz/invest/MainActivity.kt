package com.genz.invest

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.webkit.PermissionRequest
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

import androidx.activity.OnBackPressedCallback
import android.view.ViewGroup
import android.widget.LinearLayout
import com.google.android.gms.ads.*

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var adManager: AdManager
    private lateinit var adView: AdView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize Mobile Ads SDK
        MobileAds.initialize(this) {}

        adManager = AdManager(this)
        
        // Create root layout
        val rootLayout = LinearLayout(this)
        rootLayout.orientation = LinearLayout.VERTICAL
        rootLayout.layoutParams = ViewGroup.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )

        // Setup WebView
        webView = WebView(this)
        val webViewParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
        webView.layoutParams = webViewParams

        // Setup Banner Ad
        adView = AdView(this)
        adView.adUnitId = AdManager.BANNER_ID
        adView.setAdSize(AdSize.BANNER)
        val adParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        adView.layoutParams = adParams
        
        rootLayout.addView(webView)
        rootLayout.addView(adView)
        
        setContentView(rootLayout)

        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        // Load other ads in background
        adManager.loadInterstitialAd()
        adManager.loadAppOpenAd()

        val settings: WebSettings = webView.settings
        settings.javaScriptEnabled = true
        settings.domStorageEnabled = true
        settings.allowFileAccess = true
        settings.allowContentAccess = true

        webView.webViewClient = WebViewClient()
        
        webView.webChromeClient = object : WebChromeClient() {
            override fun onPermissionRequest(request: PermissionRequest) {
                val resources = request.resources
                for (resource in resources) {
                    if (PermissionRequest.RESOURCE_VIDEO_CAPTURE == resource) {
                        if (ContextCompat.checkSelfPermission(this@MainActivity, Manifest.permission.CAMERA) 
                            == PackageManager.PERMISSION_GRANTED) {
                            request.grant(arrayOf(resource))
                        } else {
                            ActivityCompat.requestPermissions(this@MainActivity, 
                                arrayOf(Manifest.permission.CAMERA), 101)
                        }
                    }
                }
            }
        }

        webView.loadUrl("file:///android_asset/index.html")

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack()
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    override fun onPause() {
        adView.pause()
        super.onPause()
    }

    override fun onResume() {
        super.onResume()
        adView.resume()
    }

    override fun onDestroy() {
        adView.destroy()
        super.onDestroy()
    }
}
