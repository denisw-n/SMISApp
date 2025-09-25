package com.example.smis.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smis.network.StudentApi
import com.example.smis.network.StudentResult
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class StudentViewModel : ViewModel() {
    private val _results = MutableLiveData<List<StudentResult>>(emptyList())
    val results: LiveData<List<StudentResult>> = _results

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://your-laravel-backend.com/api/") // replace with your real URL
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(StudentApi::class.java)

    fun fetchResults() {
        viewModelScope.launch {
            try {
                val studentResults = api.getStudentResults()
                _results.value = studentResults
            } catch (e: Exception) {
                _results.value = emptyList()
            }
        }
    }
}
