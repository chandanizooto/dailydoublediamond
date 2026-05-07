package com.app.dailydiamondguide

import android.util.Log
import com.google.firebase.ktx.Firebase
import com.google.firebase.remoteconfig.ktx.remoteConfig
import com.google.firebase.remoteconfig.ktx.remoteConfigSettings
import org.json.JSONArray
import org.json.JSONObject

object RemoteConfig {
    private const val TAG = "RemoteConfig"

    fun fetchConfig() {
        val remoteConfig = Firebase.remoteConfig
        val configSettings = remoteConfigSettings {
            minimumFetchIntervalInSeconds = 0 // Immediate updates for testing
        }
        remoteConfig.setConfigSettingsAsync(configSettings)

        remoteConfig.fetchAndActivate()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Log.d(TAG, "Config fetched successfully")
                    
                    // 1. First, check if individual keys exist and update from them
                    val allKeys = remoteConfig.all
                    if (allKeys.containsKey("show_ads")) {
                        AppConfig.showAds = remoteConfig.getBoolean("show_ads")
                        Log.d(TAG, "show_ads set from individual key: ${AppConfig.showAds}")
                    }
                    if (allKeys.containsKey("config_enable")) {
                        AppConfig.configEnable = remoteConfig.getBoolean("config_enable")
                        Log.d(TAG, "config_enable set from individual key: ${AppConfig.configEnable}")
                    }

                    // 2. Then, check the 'config' JSON string which can override individual keys
                    val configJson = remoteConfig.getString("config")
                    if (configJson == "true") {
                        AppConfig.showAds = true
                        AppConfig.configEnable = true
                        Log.d(TAG, "'config' is 'true', forced enable")
                    } else if (configJson == "false") {
                        AppConfig.showAds = false
                        AppConfig.configEnable = false
                        Log.d(TAG, "'config' is 'false', forced disable")
                    } else if (configJson.isNotEmpty()) {
                        parseConfig(configJson)
                    }
                    
                    // 3. Update any specific URLs if present as individual keys
                    if (allKeys.containsKey("home_fn")) AppConfig.homeUrl = remoteConfig.getString("home_fn")
                    if (allKeys.containsKey("splash_fn")) AppConfig.splashUrl = remoteConfig.getString("splash_fn")
                } else {
                    Log.e(TAG, "Fetch failed")
                }
            }
    }

    private fun parseConfig(jsonString: String) {
        try {
            Log.d(TAG, "Parsing JSON config: $jsonString")
            val config = if (jsonString.trim().startsWith("[")) {
                val array = JSONArray(jsonString)
                if (array.length() > 0) array.getJSONObject(0) else return
            } else {
                JSONObject(jsonString)
            }

            // optBoolean will use the CURRENT value as default if the key is missing in JSON
            AppConfig.showAds = config.optBoolean("show_ads", AppConfig.showAds)
            AppConfig.configEnable = config.optBoolean("config_enable", AppConfig.configEnable)
            
            AppConfig.splashUrl = config.optString("splash_fn", AppConfig.splashUrl)
            AppConfig.langUrl = config.optString("lang_fn", AppConfig.langUrl)
            AppConfig.introUrl = config.optString("intro_fn", AppConfig.introUrl)
            AppConfig.homeUrl = config.optString("home_fn", AppConfig.homeUrl)
            AppConfig.settingUrl = config.optString("setting_fn", AppConfig.settingUrl)
            AppConfig.mapsUrl = config.optString("maps_fn", AppConfig.mapsUrl)
            AppConfig.skinsUrl = config.optString("skins_fn", AppConfig.skinsUrl)
            AppConfig.textureUrl = config.optString("texture_fn", AppConfig.textureUrl)
            AppConfig.bedrocksUrl = config.optString("bedrocks_fn", AppConfig.bedrocksUrl)
            AppConfig.skinholderUrl = config.optString("skinholder_fn", AppConfig.skinholderUrl)
            AppConfig.itemholderUrl = config.optString("itemholder_fn", AppConfig.itemholderUrl)
            AppConfig.emotesUrl = config.optString("emotes_fn", AppConfig.emotesUrl)
            AppConfig.bundlesUrl = config.optString("bundles_fn", AppConfig.bundlesUrl)
            AppConfig.weaponsUrl = config.optString("weapons_fn", AppConfig.weaponsUrl)
            AppConfig.vehiclesUrl = config.optString("vehicles_fn", AppConfig.vehiclesUrl)
            AppConfig.petsUrl = config.optString("pets_fn", AppConfig.petsUrl)
            AppConfig.charactersUrl = config.optString("characters_fn", AppConfig.charactersUrl)
            AppConfig.tipsUrl = config.optString("tips_fn", AppConfig.tipsUrl)
            AppConfig.calculatorUrl = config.optString("calculator_fn", AppConfig.calculatorUrl)
            AppConfig.parachuteUrl = config.optString("parachute_fn", AppConfig.parachuteUrl)
            AppConfig.claimFlowUrl = config.optString("claim_flow_fn", AppConfig.claimFlowUrl)

            Log.d(TAG, "Config updated from JSON: showAds=${AppConfig.showAds}, configEnable=${AppConfig.configEnable}")
        } catch (e: Exception) {
            Log.e(TAG, "Error parsing config JSON", e)
        }
    }
}
