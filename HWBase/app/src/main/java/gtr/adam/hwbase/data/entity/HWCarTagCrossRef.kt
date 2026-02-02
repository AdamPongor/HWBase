package gtr.adam.hwbase.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "hw_car_tag",
    primaryKeys = ["carId", "tagId"],
    foreignKeys = [
        ForeignKey(
            entity = HWEntity::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = HWTagEntity::class,
            parentColumns = ["tagId"],
            childColumns = ["tagId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("carId"),
        Index("tagId")
    ]
)
data class HWCarTagCrossRef(
    val carId: Long,
    val tagId: Long,
    val isCompleted: Boolean = false
)