package gtr.adam.hwbase.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import gtr.adam.hwbase.data.entity.HWCarTagCrossRef
import gtr.adam.hwbase.data.relation.HWTagWithStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface HWCarTagDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addTagToCar(crossRef: HWCarTagCrossRef)

    @Query("""
        DELETE FROM hw_car_tag
        WHERE carId = :carId AND tagId = :tagId
    """)
    suspend fun removeTagFromCar(carId: Long, tagId: Long)

    @Query("""
        UPDATE hw_car_tag
        SET isCompleted = :completed
        WHERE carId = :carId AND tagId = :tagId
    """)
    suspend fun setCompleted(
        carId: Long,
        tagId: Long,
        completed: Boolean
    )

    @Query("""
        SELECT t.tagId, t.name, c.isCompleted
        FROM hw_tag t
        JOIN hw_car_tag c ON t.tagId = c.tagId
        WHERE c.carId = :carId
        ORDER BY t.name
    """)
    fun getTagsForCar(carId: Long): Flow<List<HWTagWithStatus>>
}