package gtr.adam.hwbase.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gtr.adam.hwbase.data.entity.HWTagEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HWTagDao {

    @Query("SELECT * FROM hw_tag ORDER BY name")
    fun getAllTags(): Flow<List<HWTagEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(tag: HWTagEntity): Long

    @Query("SELECT * FROM hw_tag WHERE name = :name LIMIT 1")
    suspend fun getByName(name: String): HWTagEntity?
}