package gtr.adam.hwbase.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "hw_car",
    indices = [Index(value = ["brand"]), Index(value = ["model"])])

data class HWEntity (
    @ColumnInfo(name = "id") @PrimaryKey(autoGenerate = true) var id: Long? = null,
    @ColumnInfo(name = "brand") var brand: String,
    @ColumnInfo(name = "model") var model: String,
    @ColumnInfo(name = "color") var color: Int,
    @ColumnInfo(name = "description") var description: String? = null,
    @ColumnInfo(name = "edition") var edition: String,
    @ColumnInfo(name = "condition") var condition: Int,
    @ColumnInfo(name = "imagepath") var imagePath: String? = null,
    @ColumnInfo(name = "owned") var owned: Boolean,
)