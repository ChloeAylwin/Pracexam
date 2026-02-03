#!/usr/bin/env kotlin

package com.vc.mypacapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.vc.mypacapp.R

class SecondActivity : AppCompatActivity() {

    private lateinit var tvPackingList: TextView
    private lateinit var btnExitList: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        tvPackingList = findViewById(R.id.tvPackingList)
        btnExitList = findViewById(R.id.btnExitList)

        if (MainActivity.itemNames.isEmpty()) {
            tvPackingList.text = "No items added yet."
        } else {
            val builder = StringBuilder()
            for (i in MainActivity.itemNames.indices) {
                builder.append("Name: ${MainActivity.itemNames[i]}\n")
                builder.append("Comments: ${MainActivity.comments.getOrNull(i) ?: "N/A"}\n")
                builder.append("Rating: ${MainActivity.rating.getOrNull(i) ?: "N/A"}\n")
                builder.append("Title: ${MainActivity.title.getOrNull(i) ?: "N/A"}\n\n")
            }
            tvPackingList.text = builder.toString()
        }

        btnExitList.setOnClickListener {
            finish()
        }
    }
}