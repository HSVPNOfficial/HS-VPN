
package com.hsvpn.app

import android.app.Activity
import android.net.VpnService
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity
import android.graphics.Color

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
            setBackgroundColor(Color.rgb(8, 20, 42))
        }

        val title = TextView(this).apply {
            text = "H S VPN"
            textSize = 34f
            setTextColor(Color.GREEN)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "HIGH SPEED • SECURE • GLOBAL"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "Not Connected"
            textSize = 20f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val connectButton = Button(this).apply {
            text = "CONNECT"
            setOnClickListener {
                val intent = VpnService.prepare(this@MainActivity)
                if (intent != null) {
                    startActivityForResult(intent, 100)
                } else {
                    status.text = "Permission granted — server setup pending"
                }
            }
        }

        val server = TextView(this).apply {
            text = "Select Server Location\n\nPakistan 🇵🇰\nUnited States 🇺🇸\nUnited Kingdom 🇬🇧\nGermany 🇩🇪\nSingapore 🇸🇬"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(connectButton)
        layout.addView(server)

        setContentView(layout)
    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100) {
            status.text = if (resultCode == RESULT_OK) {
                "Permission granted — server setup pending"
            } else {
                "VPN permission denied"
            }
        }
    }
}
