package com.example.p12.uiicontroller.route

import com.example.p12.R

object DestinasiEdit: DestinasiNavigasi {
    override val route = "detail_siswa"
    override val titleRes = R.string.edit_siswa
    const val itemIdArg = "IdSiswa"
    val routeWithArgs = "$route/{$itemIdArg}"
}