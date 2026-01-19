package com.FranciscoBaeza.parques.repository

import android.content.Context
import android.util.Log
import com.FranciscoBaeza.parques.model.Park
import org.json.JSONArray
import org.json.JSONObject
import org.json.JSONTokener
import java.util.Scanner

object Parks {

    // Lista principal de datos
    var parks: ArrayList<Park> = ArrayList()

    fun populate(context: Context, resource: Int) {
        parks.clear()
        try {
            val inputStream = context.resources.openRawResource(resource)
            val jsonString: String = Scanner(inputStream).useDelimiter("\\A").next()

            val obj = (JSONTokener(jsonString)).nextValue() as JSONObject
            val jsa = obj["parks"] as JSONArray

            for (i in 0 until jsa.length()) {
                val parkJson = jsa[i] as JSONObject
                parks.add(
                    Park(
                        name = parkJson["name"] as String,
                        desc = parkJson["desc"] as String,
                        phone = parkJson["phone"] as String,
                        webSite = parkJson["website"] as String,
                        openingTime = parkJson["openingTime"] as String,
                        closingTime = parkJson["closingTime"] as String,
                        sports = parkJson["sports"] as Boolean,
                        children = parkJson["children"] as Boolean,
                        bar = parkJson["bar"] as Boolean,
                        pets = parkJson["pets"] as Boolean
                    )
                )
            }
        } catch (e: Exception) {
            Log.e("Parks", "Error leyendo el JSON: $e")
        }
    }

    fun add(parc: Park) {
        parks.add(parc)
    }

    fun remove(originalPark: Park): Int {
        val index = parks.indexOf(originalPark)
        if (index >= 0) {
            parks.remove(originalPark)
        }
        return index
    }
}