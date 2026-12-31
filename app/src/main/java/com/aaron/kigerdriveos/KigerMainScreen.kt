package com.aaron.kigerdriveos

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.ItemList
import androidx.car.app.model.PlaceListMapTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class KigerMainScreen(carContext: CarContext) : Screen(carContext) {

    override fun onGetTemplate(): Template {

        val itemList = ItemList.Builder()
            .setNoItemsMessage("Choose a nearby place")

            .addItem(
                Row.Builder()
                    .setTitle("Petrol Stations")
                    .addText("Find fuel stations nearby")
                    .setBrowsable(true)
                    .setOnClickListener {
                        screenManager.push(
                            KigerCategoryScreen(carContext, "Petrol Stations")
                        )
                    }
                    .build()
            )

            .addItem(
                Row.Builder()
                    .setTitle("Parking")
                    .addText("Find parking nearby")
                    .setBrowsable(true)
                    .setOnClickListener {
                        screenManager.push(
                            KigerCategoryScreen(carContext, "Parking")
                        )
                    }
                    .build()
            )

            .addItem(
                Row.Builder()
                    .setTitle("Car Service")
                    .addText("Find nearby service centres")
                    .setBrowsable(true)
                    .setOnClickListener {
                        screenManager.push(
                            KigerCategoryScreen(carContext, "Car Service")
                        )
                    }
                    .build()
            )

            .build()

        return PlaceListMapTemplate.Builder()
            .setTitle("Kiger DriveOS")
            .setItemList(itemList)
            .build()
    }
} 
