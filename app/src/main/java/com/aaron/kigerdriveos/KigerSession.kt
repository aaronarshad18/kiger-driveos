package com.aaron.kigerdriveos

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

class KigerSession : Session() {

    override fun onCreateScreen(intent: Intent): Screen {
        return KigerMainScreen(carContext)
    }
}
