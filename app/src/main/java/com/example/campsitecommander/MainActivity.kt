package com.example.campsitecommander

import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.graphics.findFirstRoot
import com.example.campsitecommander.txtTotal

private val Unit.btnAddGear: Int
    get() {
        TODO()
    }
private val Unit.txtTotal: Any
    get() {
        TODO()
    }
private val MainActivity.Items: Any
    get() {
        TODO()
    }
private val MainActivity.arraysListOf: Any
    get() {
        TODO()
    }

class MainActivity : AppCompatActivity()
{
    private val itemNames = arraysListOf
    (
            "Tent",
            "Marshmellows",
            "Flashlight"
    )
    private val categories = arraysListOf
    (
            "Shelter",
            "Food",
            "Safety",
    )
    private val quantities = arraysListOf
    (
            1,
            3,
            2
    )
    private val comments = arraysListOf
    (
            "4-person waterproof",
            "For S'mores (Mega size)",
            "Check Batteries"
    )

    override fun onCreate(savedInstanceState : Bundle?)
    {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val txtTotalItems = findViewById<TextView>(R.id.txtTotal-Items)
        val btnAddGear = findViewById<Button>(R.id.btnAddGear)
        val btnViewGear = findViewById<Button>(R.id.btnViewGear)

        var totalItems = 0

        for (quantity in this.quantities)
        {
            totalItems += quantity
        }
        txtTotalItems.text = "Total items packed: $totalItems"
        btnViewGear.setOnClickListener
        {
            val intent = intent (this, DetailedActivity::class.java)
            intent.putStringArrayListExtra("items", itemNames)
            intent.putStringArrayListExtra("categories", categories)
            intent.putStringArrayListExtra("quantites", quantities)
            intent.putStringArrayListExtra("comments", comments)

            startActivity(intent)
        }
    }
}