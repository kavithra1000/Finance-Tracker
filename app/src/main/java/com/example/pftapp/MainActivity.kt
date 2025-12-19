package com.example.pftapp
import androidx.appcompat.app.AppCompatActivity


import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private var count = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup the TextView and Button
        val textView = findViewById<TextView>(R.id.textView)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {
            count++
            textView.text = count.toString()
        }

        Log.d("LIFE", "onCreate called")
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFE", "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFE", "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFE", "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFE", "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFE", "onDestroy called")
    }
}
