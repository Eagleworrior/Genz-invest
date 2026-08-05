package com.genz.invest

import android.app.Activity
import android.util.Log
import com.google.android.gms.ads.*
import com.google.android.gms.ads.appopen.AppOpenAd
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback
import com.google.android.gms.ads.rewarded.RewardItem
import com.google.android.gms.ads.rewarded.RewardedAd
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback

class AdManager(private val activity: Activity) {

    private val TAG = "AdManager"

    private var interstitialAd: InterstitialAd? = null
    private var rewardedAd: RewardedAd? = null
    private var rewardedInterstitialAd: RewardedInterstitialAd? = null
    private var appOpenAd: AppOpenAd? = null

    companion object {
        const val BANNER_ID = "ca-app-pub-1658910825033742/5157252005"
        const val INTERSTITIAL_ID = "ca-app-pub-1658910825033742/8761455099"
        const val REWARDED_INTERSTITIAL_ID = "ca-app-pub-1658910825033742/7121799317"
        const val REWARDED_ID = "ca-app-pub-1658910825033742/7706609909"
        const val APP_OPEN_ID = "ca-app-pub-1658910825033742/6930227629"
    }

    fun loadInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(activity, INTERSTITIAL_ID, adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d(TAG, adError.message)
                    interstitialAd = null
                }

                override fun onAdLoaded(ad: InterstitialAd) {
                    Log.d(TAG, "Interstitial Ad was loaded.")
                    interstitialAd = ad
                }
            })
    }

    fun showInterstitialAd() {
        if (interstitialAd != null) {
            interstitialAd?.show(activity)
        } else {
            Log.d(TAG, "The interstitial ad wasn't ready yet.")
            loadInterstitialAd()
        }
    }

    fun loadRewardedAd() {
        val adRequest = AdRequest.Builder().build()
        RewardedAd.load(activity, REWARDED_ID, adRequest,
            object : RewardedAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d(TAG, adError.message)
                    rewardedAd = null
                }

                override fun onAdLoaded(ad: RewardedAd) {
                    Log.d(TAG, "Rewarded Ad was loaded.")
                    rewardedAd = ad
                }
            })
    }

    fun showRewardedAd(onUserEarnedReward: (RewardItem) -> Unit) {
        if (rewardedAd != null) {
            rewardedAd?.show(activity) { rewardItem ->
                onUserEarnedReward(rewardItem)
            }
        } else {
            Log.d(TAG, "The rewarded ad wasn't ready yet.")
            loadRewardedAd()
        }
    }

    fun loadRewardedInterstitialAd() {
        val adRequest = AdRequest.Builder().build()
        RewardedInterstitialAd.load(activity, REWARDED_INTERSTITIAL_ID, adRequest,
            object : RewardedInterstitialAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d(TAG, adError.message)
                    rewardedInterstitialAd = null
                }

                override fun onAdLoaded(ad: RewardedInterstitialAd) {
                    Log.d(TAG, "Rewarded Interstitial Ad was loaded.")
                    rewardedInterstitialAd = ad
                }
            })
    }

    fun showRewardedInterstitialAd(onUserEarnedReward: (RewardItem) -> Unit) {
        if (rewardedInterstitialAd != null) {
            rewardedInterstitialAd?.show(activity) { rewardItem ->
                onUserEarnedReward(rewardItem)
            }
        } else {
            Log.d(TAG, "The rewarded interstitial ad wasn't ready yet.")
            loadRewardedInterstitialAd()
        }
    }

    fun loadAppOpenAd() {
        val adRequest = AdRequest.Builder().build()
        AppOpenAd.load(activity, APP_OPEN_ID, adRequest,
            object : AppOpenAd.AppOpenAdLoadCallback() {
                override fun onAdFailedToLoad(adError: LoadAdError) {
                    Log.d(TAG, adError.message)
                    appOpenAd = null
                }

                override fun onAdLoaded(ad: AppOpenAd) {
                    Log.d(TAG, "App Open Ad was loaded.")
                    appOpenAd = ad
                }
            })
    }

    fun showAppOpenAd() {
        if (appOpenAd != null) {
            appOpenAd?.show(activity)
        } else {
            Log.d(TAG, "The app open ad wasn't ready yet.")
            loadAppOpenAd()
        }
    }
}
