package gtr.adam.hwbase.ui.model

import android.graphics.Bitmap
import androidx.camera.core.ImageProxy

data class ListUI (
    val query: String = "",
    val hwCars: List<HWModelUI> = emptyList(),
    val owned: Boolean = true,
    val expanded: Int? = null,

    val selectedCar: HWModelUI = HWModelUI(),
    val conditionExpanded: Boolean = false,
    val showColorDialog: Boolean = false,
    //val queryResults: List<String> = emptyList()
    val cameraView: Boolean = false
    )