package com.app.dailydiamondguide

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

object AppConfig {
    // Default to true, will be updated from Remote Config
    var showAds by mutableStateOf(true)
    var configEnable by mutableStateOf(true)
    
    var splashUrl by mutableStateOf("https://www.wtskora.com")
    var langUrl by mutableStateOf("https://www.wtskora.com")
    var introUrl by mutableStateOf("https://www.wtskora.com")
    var homeUrl by mutableStateOf("https://www.wtskora.com")
    var settingUrl by mutableStateOf("https://www.wtskora.com")
    var mapsUrl by mutableStateOf("https://www.wtskora.com")
    var skinsUrl by mutableStateOf("https://www.wtskora.com")
    var textureUrl by mutableStateOf("https://www.wtskora.com")
    var bedrocksUrl by mutableStateOf("https://www.wtskora.com")
    var skinholderUrl by mutableStateOf("https://www.wtskora.com")
    var itemholderUrl by mutableStateOf("https://www.wtskora.com")
    var emotesUrl by mutableStateOf("https://www.wtskora.com")
    var bundlesUrl by mutableStateOf("https://www.wtskora.com")
    var weaponsUrl by mutableStateOf("https://www.wtskora.com")
    var vehiclesUrl by mutableStateOf("https://www.wtskora.com")
    var petsUrl by mutableStateOf("https://www.wtskora.com")
    var charactersUrl by mutableStateOf("https://www.wtskora.com")
    var tipsUrl by mutableStateOf("https://www.wtskora.com")
    var calculatorUrl by mutableStateOf("https://www.wtskora.com")
    var parachuteUrl by mutableStateOf("https://www.wtskora.com")
    var claimFlowUrl by mutableStateOf("https://www.wtskora.com")
}
