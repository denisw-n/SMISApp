package com.example.smis.network

import retrofit2.http.GET

interface StudentApi {
    @GET("students/results")
    suspend fun getStudentResults(): List<StudentResult>
}

data class StudentResult(val studentId: Int, val grade: String)