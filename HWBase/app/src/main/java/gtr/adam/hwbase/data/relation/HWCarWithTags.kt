package gtr.adam.hwbase.data.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import gtr.adam.hwbase.data.entity.HWCarTagCrossRef
import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.entity.HWTagEntity

data class HWCarWithTags(
    @Embedded val car: HWEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "tagId",
        associateBy = Junction(
            value = HWCarTagCrossRef::class,
            parentColumn = "carId",
            entityColumn = "tagId"
        )
    )
    val tags: List<HWTagEntity>
)