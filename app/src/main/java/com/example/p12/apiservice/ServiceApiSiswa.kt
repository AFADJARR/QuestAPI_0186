package com.example.p12.apiservice

import com.example.p12.modeldata.DataSiswa
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT


interface ServiceApiSiswa {
    @GET("bacateman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(@Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @GET("bacateman.php?id={id}")
    suspend fun getSatuSiswa(@Body id:Int): DataSiswa

    @PUT("EditTM.php?id={id}")
    suspend fun editSatuSiswa(@Body id:Int, @Body dataSiswa: DataSiswa):retrofit2.Response<Void>

    @DELETE("deleteTM.php?id={id}")
    suspend fun hapusSatuSiswa(@Body id:Int):retrofit2.Response<Void>
}
