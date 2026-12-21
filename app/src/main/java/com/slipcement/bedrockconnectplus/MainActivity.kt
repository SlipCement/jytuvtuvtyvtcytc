package com.slipcement.bedrockconnectplus

import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 32, 28, 32)
        }

        val title = TextView(this).apply {
            text = "BedrockConnect+"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Project scaffold installed. Connection features are not ready yet."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 18, 0, 0)
        }

        root.addView(title)
        root.addView(status)
        setContentView(root)
    }
}
