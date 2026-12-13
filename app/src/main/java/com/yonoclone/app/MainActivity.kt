
package com.yonoclone.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(28, 32, 28, 32)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "Yono Clone"
        title.textSize = 32f
        title.setTextColor(Color.rgb(90, 55, 180))
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "Your App Workspace"
        subtitle.textSize = 17f
        subtitle.gravity = Gravity.CENTER
        subtitle.setPadding(0, 15, 0, 30)

        val button = Button(this)
        button.text = "Setup Work Profile"

        button.setOnClickListener {
            Toast.makeText(
                this,
                "Work Profile setup guide coming soon",
                Toast.LENGTH_LONG
            ).show()
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }
}
