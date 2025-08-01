package gtr.adam.hwbase.ui.model

import androidx.camera.core.ImageProxy
import androidx.compose.ui.graphics.Color
import gtr.adam.hwbase.data.util.Condition

data class HWModelUI (
    val id: Long? = null,
    val brand: String = "",
    val model: String = "",
    val color: Color = Color.White,
    val description: String = "",
    val condition: Condition = Condition.UNOPENED,
    val edition: String = "",
    val path: String? = null
)

fun HWModelUI.asString(): String{
    return ""
}