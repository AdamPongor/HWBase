package gtr.adam.hwbase.domain.dataconverters

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.util.Condition
import gtr.adam.hwbase.ui.model.HWModelUI

fun HWEntity.asHWModelUI(): HWModelUI {
    return HWModelUI(
        id = this.id,
        brand = this.brand,
        model = this.model,
        color = Color(this.color),
        description = this.description ?: "",
        condition = Condition.entries[this.condition],
        edition = this.edition,
        path = this.imagePath,
    )
}

fun HWModelUI.asHWEntity(owned: Boolean): HWEntity {
    return HWEntity(
        id = this.id,
        brand = this.brand,
        model = this.model,
        color = this.color.toArgb(),
        description = this.description,
        condition = this.condition.ordinal,
        owned = owned,
        edition = this.edition,
        imagePath = this.path
    )
}