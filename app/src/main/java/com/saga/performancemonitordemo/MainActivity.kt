package com.saga.performancemonitordemo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btn_anr).setOnClickListener {
            val start = System.currentTimeMillis()
            //模拟卡顿
            while (System.currentTimeMillis() - start < 8000) {
                Math.sqrt(Math.random())
            }
        }
    }
}