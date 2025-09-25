package com.example.smis

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.registerButton).setOnClickListener {
            startActivity(Intent(this, RegisterStudentActivity::class.java))
        }

        findViewById<Button>(R.id.viewStudentsButton).setOnClickListener {
            startActivity(Intent(this, ViewStudentsActivity::class.java))
        }

        findViewById<Button>(R.id.generateReportButton).setOnClickListener {
            // Placeholder for GenerateReportActivity (implement if needed)
            startActivity(Intent(this, GenerateReportActivity::class.java))
        }

        findViewById<Button>(R.id.loginButton).setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        findViewById<Button>(R.id.resultsButton).setOnClickListener {
            startActivity(Intent(this, ResultsActivity::class.java))
        }
    }
}