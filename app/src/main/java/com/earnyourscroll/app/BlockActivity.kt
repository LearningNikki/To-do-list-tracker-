package com.earnyourscroll.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class BlockActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (24 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(0xFFFFEAF5.toInt())
        }
        root.addView(TextView(this).apply {
            text = "Not yet! 💗"
            textSize = 32f
            setTextColor(0xFF302638.toInt())
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "Your TikTok time unlocks after your task is completed and your proof is approved."
            textSize = 18f
            setTextColor(0xFF302638.toInt())
            gravity = Gravity.CENTER
            setPadding(0, pad, 0, pad)
        })
        root.addView(Button(this).apply {
            text = "Back to Earn Your Scroll"
            setOnClickListener { finish() }
        })
        setContentView(root)
    }
}
