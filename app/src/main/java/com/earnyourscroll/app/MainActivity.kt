package com.earnyourscroll.app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val prefs by lazy { getSharedPreferences("focus_lock", MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (20 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad * 2, pad, pad)
            setBackgroundColor(0xFFFFF7FC.toInt())
        }
        fun text(value: String, size: Float, bold: Boolean = false) =
            TextView(this).apply {
                this.text = value
                textSize = size
                setTextColor(0xFF302638.toInt())
                if (bold) setTypeface(null, android.graphics.Typeface.BOLD)
                setPadding(0, pad / 2, 0, pad / 2)
            }
        val taskInput = EditText(this).apply {
            hint = "Example: Read for 30 minutes"
            setText(prefs.getString("task", ""))
            textSize = 16f
        }
        val proofInput = EditText(this).apply {
            hint = "Write what you completed (AI review is not connected yet)"
            minLines = 3
            gravity = Gravity.TOP
        }
        val status = text("", 14f)
        fun refresh() {
            status.text = if (prefs.getBoolean("locked", false)) {
                "🔒 TikTok lock is ON — finish your task and submit proof."
            } else {
                "🔓 Focus lock is OFF."
            }
        }
        root.addView(text("Earn Your Scroll ✨", 28f, true))
        root.addView(text("Complete your task before opening TikTok.", 16f))
        root.addView(text("Your task", 18f, true))
        root.addView(taskInput)
        root.addView(Button(this).apply {
            this.text = "Save task & turn on TikTok lock"
            setOnClickListener {
                val task = taskInput.text.toString().trim()
                if (task.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Enter a task first.", Toast.LENGTH_SHORT).show()
                } else {
                    prefs.edit().putString("task", task).putBoolean("locked", true).apply()
                    refresh()
                    Toast.makeText(this@MainActivity, "Task saved. Enable the blocker below.", Toast.LENGTH_LONG).show()
                }
            }
        })
        root.addView(Button(this).apply {
            this.text = "Enable app-blocking permission"
            setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        })
        root.addView(text("Proof submission", 18f, true))
        root.addView(proofInput)
        root.addView(Button(this).apply {
            this.text = "Save proof for review"
            setOnClickListener {
                val proof = proofInput.text.toString().trim()
                if (proof.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Write your proof first.", Toast.LENGTH_SHORT).show()
                } else {
                    prefs.edit().putString("proof", proof).apply()
                    Toast.makeText(this@MainActivity, "Proof saved. It has NOT been approved; AI review still needs to be connected.", Toast.LENGTH_LONG).show()
                }
            }
        })
        root.addView(status)
        root.addView(text("Important: this starter build does not yet include AI proof checking, photo uploads, notifications or timed reward access. Android may also allow determined users to bypass accessibility-based blocking.", 13f))
        refresh()
        setContentView(root)
    }
}
