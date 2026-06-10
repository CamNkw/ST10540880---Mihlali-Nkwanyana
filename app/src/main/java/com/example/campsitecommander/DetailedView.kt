package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

private val Unit.indicies: Any
    get() {
        TODO()
    }
private val DetailedView.comments: Any
    get() {
        TODO()
    }
private val DetailedView.quantites: Any
    get() {
        TODO()
    }
private val DetailedView.categories: Any
    get() {
        TODO()
    }
private var Any.text: String
    get() {
        TODO()
    }
    set(value) {}
private val DetailedView.txtDetails: Any
    get() {
        TODO()
    }
private val Any.setOnClickListener: Any
    get() {
        TODO()
    }
private val DetailedView.btnBack: Any
    get() {
        TODO()
    }

private fun Intent.getStringArrayListOfExtra(string: String) {
    TODO("Not yet implemented")
}

class DetailedView : AppCompatActivity()
{
    override fun onCreate(savedInstanceState : Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed)

        intent.getStringArrayListOfExtra("items")
        intent.getStringArrayListOfExtra("categories")
        intent.getStringArrayListOfExtra("quantities")
        val items = intent.getStringArrayListOfExtra("comments")

        var displayText = ""

        if (items !=null && categories !=null && quantites !=null && comments !=null &&)
        {
            for (i in items.indicies) {
                displayText += "Item: ${items[i]}\n" + "Category: ${categories[i]}\n" + "Quantity: ${quantites[i]}\n" + "Comments: ${comments[i]}\n\n"
            }
        }
        txtDetails.text = displayText

        btnBack.setOnClickListener
        {
            finish()
        }
    }
}
