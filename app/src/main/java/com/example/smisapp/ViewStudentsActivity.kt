package com.example.smis

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import com.example.smis.data.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ViewStudentsActivity : AppCompatActivity() {
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_students)

        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "smis-database"
        ).build()

        val recyclerView = findViewById<RecyclerView>(R.id.studentRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        CoroutineScope(Dispatchers.IO).launch {
            val students = database.studentDao().getAllStudents()
            runOnUiThread {
                recyclerView.adapter = StudentAdapter(students)
            }
        }
    }
}