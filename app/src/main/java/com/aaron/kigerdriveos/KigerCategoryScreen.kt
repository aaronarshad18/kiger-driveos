package com.aaron.kigerdriveos

import androidx.car.app.CarContext
import androidx.car.app.Screen
import androidx.car.app.model.ItemList
import androidx.car.app.model.PlaceListMapTemplate
import androidx.car.app.model.Row
import androidx.car.app.model.Template

class KigerCategoryScreen(
    carContext: CarContext,
    private val category: String
) : Screen(carContext) {

    override fun onGetTemplate(): Template {

        val itemList = ItemList.Builder()
            .setNoItemsMessage("Nearby places will appear here")

            .addItem(
                Row.Builder()
                    .setTitle("Search $category")
                    .addText("Open Google Maps to find nearby places")
                    .setOnClickListener {
                        val query = category.replace(" ", "+")
                        val uri = android.net.Uri.parse(
                            "geo:0,0?q=$query"
                        )

                        val intent = android.content.Intent(
                            android.content.Intent.ACTION_VIEW,
                            uri
                        ).setPackage("com.google.android.apps.maps")

                        carContext.startActivity(intent)
                    }
                    .build()
            )
            .build()

        return PlaceListMapTemplate.Builder()
            .setTitle(category)
            .setItemList(itemList)
            .build()
    }
} 
