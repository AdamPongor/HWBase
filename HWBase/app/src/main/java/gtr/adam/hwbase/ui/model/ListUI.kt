package gtr.adam.hwbase.ui.model

import android.graphics.Bitmap
import androidx.camera.core.ImageProxy
import gtr.adam.hwbase.data.entity.HWTagEntity
import gtr.adam.hwbase.data.relation.HWTagWithStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

data class ListUI (
    val query: String = "",
    val hwCars: List<HWModelUI> = emptyList(),
    val owned: Boolean = true,
    val expanded: Int? = null,

    val selectedCar: HWModelUI = HWModelUI(),
    val selectedCarTags: List<HWTagWithStatus> = emptyList(),
    val allCarTags: List<HWTagEntity> = emptyList(),
    val conditionExpanded: Boolean = false,
    val showColorDialog: Boolean = false,
    //val queryResults: List<String> = emptyList()
    val cameraView: Boolean = false
    )