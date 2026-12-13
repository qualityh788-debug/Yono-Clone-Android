
package com.yonoclone.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
            setBackgroundColor(Color.rgb(247, 245, 255))
        }

        val title = TextView(this).apply {
            text = "Yono Clone"
            textSize = 30f
            setTextColor(Color.rgb(75, 45, 150))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Your separate app workspace"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 30)
        }

        val button = Button(this).apply {
            text = "View setup guide"
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Android Work Profile setup will be available here.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
