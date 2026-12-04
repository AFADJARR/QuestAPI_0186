package com.example.p12.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.p12.repositori.RepositoryDataSiswa

sealed interface StatusUiDetail {
    data class Success(val detailSiswa: DetailSiswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa
: RepositoryDataSiswa) : ViewModel(){

}