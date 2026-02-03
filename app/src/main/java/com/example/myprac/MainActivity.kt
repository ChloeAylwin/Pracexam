}package com.vc.mypacapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.vc.mypacapp.R

class MainActivity : AppCompatActivity() {

    companion object {
        val itemNames = mutableListOf<String>()
        val comments = mutableListOf<String>()
        val  rating = mutableListOf<Int>()
        val title = mutableListOf<String>()

        val availableComments = listOf("poety", "fiction", "academic", "romance", "comady")
        val availableQuantities = (1..5).map { it.toString() }

        fun preloadItems() {
            if (itemNames.isNotEmpty()) return
            itemNames.addAll(listOf("Collen Hover", "Nathan", "Rockstar ", "Aurthur Morgan"))
            comments.addAll(listOf("poety", "fiction", "academic", "romance", "comady"))
            ratings.addAll(listOf(5, 1, 2, 1))
            title.addAll(
                listOf(
                    "It ends with us, it Starts with us, The Last of us,Rise"
                )
            )
        }
    }

    private lateinit var etItemName: AutoCompleteTextView
    private lateinit var etComments: AutoCompleteTextView
    private lateinit var spinnerRatings: Spinner
    private lateinit var etTitle: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnPreload: Button
    private lateinit var btnViewList: Button

    private lateinit var itemNameAdapter: ArrayAdapter<String>
    private lateinit var commentAdapter: ArrayAdapter<String>

    private var selectedValidItem = false
    private var selectedValidComments = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etItemName = findViewById(R.id.etItemName)
        etComments = findViewById(R.id.etComments)
        spinnerRatings= findViewById(R.id.spinnerRatings)
        etTitle = findViewById(R.id.etTitle)
        btnAdd = findViewById(R.id.btnAdd)
        btnPreload = findViewById(R.id.btnPreload)
        btnViewList = findViewById(R.id.btnViewList)

        // Preload items on startup
        preloadItems()

        // Setup item name dropdown
        itemNameAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, itemNames)
        etItemName.setAdapter(itemNameAdapter)
        etItemName.threshold = 1
        etItemName.setOnItemClickListener { _, _, _, _ ->
            selectedValidItem = true
            etItemName.error = null
        }
        etItemName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                selectedValidItem = false
                etItemName.error = null
            }
            override fun afterTextChanged(s: Editable?) {}
        })
        etItemName.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val text = etItemName.text.toString().trim()
                selectedValidItem = itemNames.any { it.equals(text, ignoreCase = true) }
                if (!selectedValidItem) etItemName.error = "Select a valid item from the dropdown"
            }
        }

        // Setup category dropdown
        categoryAdapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, availableCategories)
        etCategory.setAdapter(categoryAdapter)
        etCategory.threshold = 1
        etCategory.setOnItemClickListener { _, _, _, _ ->
            selectedValidCategory = true
            etCategory.error = null
        }
        etCategory.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                selectedValidCategory = false
                etCategory.error = null
            }
            override fun afterTextChanged(s: Editable?) {}
        })
        etCategory.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val text = etComments.text.toString().trim()
                selectedValidCategory = availableComments.any { it.equals(text, ignoreCase = true) }
                if (!selectedValidCategory) etComments.error = "Select a valid category from the dropdown"
            }
        }

        // Setup quantity spinner
        val ratingAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, availableQuantities)
        ratingAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerRatings.adapter = ratingAdapter

        // Add button click listener
        btnAdd.setOnClickListener {
            val name = etItemName.text.toString().trim()
            val Comment = etComments.text.toString().trim()
            val RatingStr = spinnerRatings.selectedItem.toString()
            val title= etTitle.text.toString().trim()

            var hasError = false
            etItemName.error = null
            etComments.error = null

            if (name.isEmpty()) {
                etItemName.error = "Item name is required"
                hasError = true
            } else if (!selectedValidItem) {
                etItemName.error = "Select a valid item from the dropdown"
                hasError = true
            }

            if (comments.isEmpty()) {
                etComments.error = "Comment is required"
                hasError = true
            } else if (!selectedValidComments) {
                etComments.error = "Select a valid comment from the dropdown"
                hasError = true
            }

            val rating = rating.toIntOrNull()
            if (rating == null || rating <= 0) {
                Toast.makeText(this, "Please select a valid rating", Toast.LENGTH_SHORT).show()
                hasError = true
            }

            if (hasError) return@setOnClickListener

            // Avoid duplicate entries (optional)
            if (!itemNames.any { it.equals(name, ignoreCase = true) }) {
                itemNames.add(name)
                itemNameAdapter.notifyDataSetChanged()
            }
            if (!comments.any { it.equals(comments, ignoreCase = true) }) {
                comments.add(comments)
            }
            rating.add(rating!!)
            title.add(title)

            Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()

            // Reset form fields
            etItemName.text.clear()
            etComments.text.clear()
            spinnerRatings.setSelection(0)
            etTitle.text.clear()
            selectedValidItem = false
            selectedValidComments = false
        }

        // Preload button click listener
        btnPreload.setOnClickListener {
            preloadItems()
            itemNameAdapter.notifyDataSetChanged()
            Toast.makeText(this, "Packing list loaded. Please select from dropdown.", Toast.LENGTH_SHORT).show()
        }

        // View list button click listener
        btnViewList.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}