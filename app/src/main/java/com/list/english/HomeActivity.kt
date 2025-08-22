package com.list.english

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.home)
        val enter: Button = findViewById(R.id.memorize)
        enter.setOnClickListener {
            val intent = Intent(this, listActivity::class.java)
            startActivity(intent)
        }
    }


}