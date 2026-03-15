package com.example.travelapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    val trips = mutableListOf<String>()
    val expenses = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val destination = findViewById<EditText>(R.id.destinationInput)
        val hotel = findViewById<EditText>(R.id.hotelInput)
        val expense = findViewById<EditText>(R.id.expenseInput)

        val addTrip = findViewById<Button>(R.id.addTripButton)
        val calc = findViewById<Button>(R.id.calcButton)

        val tripList = findViewById<TextView>(R.id.tripList)
        val totalText = findViewById<TextView>(R.id.totalText)

        val prefs = getSharedPreferences("TravelData", MODE_PRIVATE)

        val savedTrips = prefs.getString("trips", "")
        if(savedTrips != ""){
            tripList.text = savedTrips
        }

        addTrip.setOnClickListener {

            val dest = destination.text.toString()
            val hotelName = hotel.text.toString()
            val cost = expense.text.toString().toIntOrNull() ?: 0

            trips.add("$dest - $hotelName - $$cost")
            expenses.add(cost)

            tripList.text = trips.joinToString("\n")

            val editor = prefs.edit()
            editor.putString("trips", tripList.text.toString())
            editor.apply()
        }

        calc.setOnClickListener {

            val total = expenses.sum()
            totalText.text = "Total Expense: $$total"
        }
    }
}