package com.example.popu;

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var btnPopup: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        btnPopup = findViewById<Button?>(R.id.btn_popup)

        btnPopup!!.setOnClickListener(object : View.OnClickListener {
            override fun onClick(view: View?) {
                val popup = PopupMenu(this@MainActivity, view)
                popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu())

                popup.setOnMenuItemClickListener(object : PopupMenu.OnMenuItemClickListener {
                    @SuppressLint("NonConstantResourceId")
                    override fun onMenuItemClick(menuItem: MenuItem): Boolean {
                        when (menuItem.getItemId()) {
                            R.id.pm_share -> {
                                Toast.makeText(this@MainActivity, "Partager", Toast.LENGTH_SHORT)
                                    .show()
                                return true
                            }

                            R.id.pm_settings -> {
                                Toast.makeText(this@MainActivity, "Paramètres", Toast.LENGTH_SHORT)
                                    .show()
                                return true
                            }

                            else -> return false
                        }
                    }
                })

                popup.show()
            }
        })
    }
}