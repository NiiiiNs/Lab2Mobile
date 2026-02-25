package com.example.lab2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var titleTextView: TextView
    private lateinit var authorTextView: TextView
    private lateinit var prevButton: Button
    private lateinit var nextButton: Button

    private var currentIndex = 0

    private val artworks = listOf(
        Artwork(R.drawable.baikal, R.string.baikal_title, R.string.baikal_author, R.string.baikal_desc),
        Artwork(R.drawable.big_ben, R.string.big_ben_title, R.string.big_ben_author, R.string.big_ben_desc),
        Artwork(R.drawable.colosseum, R.string.colosseum_title, R.string.colosseum_author, R.string.colosseum_desc),
        Artwork(R.drawable.louvre, R.string.louvre_title, R.string.louvre_author, R.string.louvre_desc),
        Artwork(R.drawable.taj_mahal, R.string.taj_mahal_title, R.string.taj_mahal_author, R.string.taj_mahal_desc)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        titleTextView = findViewById(R.id.titleTextView)
        authorTextView = findViewById(R.id.authorTextView)
        prevButton = findViewById(R.id.prevButton)
        nextButton = findViewById(R.id.nextButton)

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt("currentIndex", 0)
        }

        updateUI()

        prevButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateUI()
            }
        }

        nextButton.setOnClickListener {
            if (currentIndex < artworks.lastIndex) {
                currentIndex++
                updateUI()
            }
        }
    }

    private fun updateUI() {
        val artwork = artworks[currentIndex]

        imageView.setImageResource(artwork.imageResId)
        imageView.contentDescription = getString(artwork.descriptionResId)

        titleTextView.setText(artwork.titleResId)
        authorTextView.setText(artwork.authorResId)

        prevButton.isEnabled = currentIndex > 0
        nextButton.isEnabled = currentIndex < artworks.lastIndex
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("currentIndex", currentIndex)
    }
}