package com.mandeep.yamrajrunner;

import android.os.Bundle;
import android.webkit.JavascriptInterface;
import com.getcapacitor.BridgeActivity;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;

public class MainActivity extends BridgeActivity {
    private static final String GAME_ID = "800540512";
    private static final String INTER_ID = "BP_Interstitial_Android";
    private static final String REWARD_ID = "BP_Rewarded_Android";
    private boolean adsReady = false;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onStart() {
        super.onStart();
        try {
            if (!adsReady) {
                adsReady = true;
                UnityAds.initialize(getApplicationContext(), GAME_ID, false, new IUnityAdsInitializationListener() {
                    @Override public void onInitializationComplete() { loadAds(); }
                    @Override public void onInitializationFailed(UnityAds.UnityAdsInitializationError err, String msg) {}
                });
            }
            if (this.bridge != null && this.bridge.getWebView() != null) {
                this.bridge.getWebView().addJavascriptInterface(new Object() {
                    @JavascriptInterface
                    public void showInterstitial() {
                        runOnUiThread(() -> {
                            try {
                                UnityAds.show(MainActivity.this, INTER_ID, new IUnityAdsShowListener() {
                                    @Override public void onUnityAdsShowFailure(String p, UnityAds.UnityAdsShowError e, String m) { loadAds(); }
                                    @Override public void onUnityAdsShowStart(String p) {}
                                    @Override public void onUnityAdsShowClick(String p) {}
                                    @Override public void onUnityAdsShowComplete(String p, UnityAds.UnityAdsShowCompletionState s) { loadAds(); }
                                });
                            } catch (Throwable ignored) {}
                        });
                    }
                    @JavascriptInterface
                    public void showRewarded() {
                        runOnUiThread(() -> {
                            try {
                                UnityAds.show(MainActivity.this, REWARD_ID, new IUnityAdsShowListener() {
                                    @Override public void onUnityAdsShowFailure(String p, UnityAds.UnityAdsShowError e, String m) { loadAds(); }
                                    @Override public void onUnityAdsShowStart(String p) {}
                                    @Override public void onUnityAdsShowClick(String p) {}
                                    @Override public void onUnityAdsShowComplete(String p, UnityAds.UnityAdsShowCompletionState s) { loadAds(); }
                                });
                            } catch (Throwable ignored) {}
                        });
                    }
                }, "AndroidAds");
            }
        } catch (Throwable ignored) {}
    }

    private void loadAds() {
        try {
            UnityAds.load(INTER_ID, new IUnityAdsLoadListener() {
                @Override public void onUnityAdsAdLoaded(String p) {}
                @Override public void onUnityAdsFailedToLoad(String p, UnityAds.UnityAdsLoadError e, String m) {}
            });
            UnityAds.load(REWARD_ID, new IUnityAdsLoadListener() {
                @Override public void onUnityAdsAdLoaded(String p) {}
                @Override public void onUnityAdsFailedToLoad(String p, UnityAds.UnityAdsLoadError e, String m) {}
            });
        } catch (Throwable ignored) {}
    }
}
