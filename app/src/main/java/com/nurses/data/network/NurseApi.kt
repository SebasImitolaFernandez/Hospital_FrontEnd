package com.nurses.data.network

import com.nurses.data.model.LoginRequest
import com.nurses.data.model.Nurse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface NurseApi {

    // LOGIN (hecho): 200 + true = ok, 401 + false = incorrecto
    @POST("nurse/login")
    suspend fun login(@Body request: LoginRequest): Response<Boolean>

    @GET("nurse/index")
    suspend fun getAll(): Response<List<Nurse>>

    @GET("nurse/name/{name}")
    suspend fun findByName(@Path("name") name: String): Response<Nurse>

    @GET("nurse/id/{id}")
    suspend fun getById(@Path("id") id: Int): Response<Nurse>

    // 201 creado / 400 faltan campos / 409 user repetido
    @POST("nurse/create")
    suspend fun create(@Body nurse: Nurse): Response<Nurse>

    // 200 / 400 / 404 / 409
    @PUT("nurse/{id}")
    suspend fun update(@Path("id") id: Int, @Body nurse: Nurse): Response<Nurse>

    // 200 / 404
    @DELETE("nurse/{id}")
    suspend fun delete(@Path("id") id: Int): Response<Unit>
}