package com.example.smis

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.room.Room
import com.example.smis.data.AppDatabase
import com.example.smis.data.Student
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RegisterStudentActivity : AppCompatActivity() {
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register_student)

        database = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "smis-database").build()

        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val regNumberEditText = findViewById<EditText>(R.id.regNumberEditText)
        val courseEditText = findViewById<EditText>(R.id.courseEditText)
        val registerButton = findViewById<Button>(R.id.registerButton)

        registerButton.setOnClickListener {
            val student = Student(
                name = nameEditText.text.toString(),
                regNumber = regNumberEditText.text.toString(),
                course = courseEditText.text.toString()
            )

            CoroutineScope(Dispatchers.IO).launch {
                database.studentDao().insert(student)
                runOnUiThread {
                    startActivity(Intent(this@RegisterStudentActivity, ViewStudentsActivity::class.java))
                    finish()  // Optional: Close this activity
                }
            }
        }
    }
}