package com.droiddesk.os

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(15, 23, 42)
    private val accent = Color.rgb(37, 99, 235)
    private val white = Color.WHITE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(18), dp(18), dp(18), dp(12))
        }

        val header = TextView(this).apply {
            text = "DROIDDESK OS"
            textSize = 22f
            setTextColor(white)
            gravity = Gravity.CENTER_VERTICAL
        }
        root.addView(header)

        val welcome = TextView(this).apply {
            text = "\n\nWelcome to your desktop.\n\nYour phone. Your workspace."
            textSize = 24f
            setTextColor(white)
            gravity = Gravity.CENTER
        }
        root.addView(welcome, LinearLayout.LayoutParams(
            -1, 0, 1f
        ))

        val menu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(8), dp(12), dp(8))
            setBackgroundColor(Color.rgb(30, 41, 59))
            visibility = View.GONE
        }

        fun menuButton(label: String, action: () -> Unit) {
            val button = Button(this).apply {
                text = label
                setTextColor(white)
                setBackgroundColor(Color.rgb(51, 65, 85))
                setOnClickListener { action() }
            }
            menu.addView(button)
        }

        menuButton("Settings") {
            startActivity(Intent(android.provider.Settings.ACTION_SETTINGS))
        }

        menuButton("Open Files") {
            val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                type = "*/*"
                addCategory(Intent.CATEGORY_OPENABLE)
            }
            startActivity(Intent.createChooser(intent, "Choose a file"))
        }

        menuButton("Open Browser") {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(intent)
        }

        root.addView(menu)

        val taskbar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(4), dp(6), dp(4), dp(6))
            setBackgroundColor(Color.rgb(30, 41, 59))
        }

        val start = Button(this).apply {
            text = "START"
            setTextColor(white)
            setBackgroundColor(accent)
            setOnClickListener {
                menu.visibility =
                    if (menu.visibility == View.VISIBLE) View.GONE
                    else View.VISIBLE
            }
        }

        taskbar.addView(start)

        val clock = TextView(this).apply {
            text = "  DroidDesk 1.0"
            textSize = 13f
            setTextColor(white)
            gravity = Gravity.CENTER_VERTICAL
        }

        taskbar.addView(clock, LinearLayout.LayoutParams(
            0, dp(48), 1f
        ))

        root.addView(taskbar)

        setContentView(root)
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
