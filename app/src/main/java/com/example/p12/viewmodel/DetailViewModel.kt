package com.example.p12.viewmodel

sealed interface StatusUiDetail {
    data class Success(val detailSiswa: DetailSiswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}