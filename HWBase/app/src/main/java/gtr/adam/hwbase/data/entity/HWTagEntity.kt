package gtr.adam.hwbase.data.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "hw_tag",
    indices = [Index(value = ["name"], unique = true)]
)
data class HWTagEntity(
    @PrimaryKey(autoGenerate = true) val tagId: Long = 0,
    val name: String
)