package com.example.smis

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class StudentDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_details)

        val nameTextView = findViewById<TextView>(R.id.studentNameTextView)
        val courseTextView = findViewById<TextView>(R.id.studentCourseTextView)

        nameTextView.text = intent.getStringExtra("STUDENT_NAME") ?: "No Name"
        courseTextView.text = intent.getStringExtra("STUDENT_COURSE") ?: "No Course"
    }
}