package com.example.luontopeli

import android.app.Application
import com.example.luontopeli.data.local.AppDatabase
import dagger.hilt.android.HiltAndroidApp

// @HiltAndroidApp generoi Hilt-koodin — pakollinen Hiltin käytölle
@HiltAndroidApp
class LuontopeliApplication : Application() {
    // Luodaan tietokantainstanssi laiskan alustuksen (lazy) avulla
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
}
