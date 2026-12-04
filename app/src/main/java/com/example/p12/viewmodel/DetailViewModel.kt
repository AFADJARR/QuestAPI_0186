package com.example.p12.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.p12.repositori.RepositoryDataSiswa
import com.example.p12.uiicontroller.route.DestinasiDetail

sealed interface StatusUiDetail {
    data class Success(val detailSiswa: DetailSiswa) : StatusUiDetail
    object Error : StatusUiDetail
    object Loading : StatusUiDetail
}

class DetailViewModel(savedStateHandle: SavedStateHandle, private val repositoryDataSiswa
: RepositoryDataSiswa) : ViewModel(){

    private val idSiswa: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])
    var statusUiDetail: StatusUiDetail by mutableStateOf(StatusUiDetail.Loading)
        private set

    init {
        getSatuSiswa()
    }


}