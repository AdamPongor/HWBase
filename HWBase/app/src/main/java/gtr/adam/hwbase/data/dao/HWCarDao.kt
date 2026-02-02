package gtr.adam.hwbase.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.relation.HWCarWithTags
import kotlinx.coroutines.flow.Flow

@Dao
interface HWCarDao {
    @Query("SELECT id, brand, model, color, condition, edition, owned FROM hw_car WHERE owned = :owned ORDER BY brand, model")
    fun getAll(owned: Boolean): Flow<List<HWEntity>>

    @Query("""
    SELECT * FROM hw_car 
    WHERE owned = :owned 
    AND (
        brand LIKE '%' || :queryBrand || '%' 
        OR model LIKE '%' || :queryModel || '%'
    ) 
    ORDER BY brand, model
""")    fun getCars(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<HWEntity>>

    @Query("""
    SELECT brand FROM hw_car 
    WHERE owned = :owned 
    AND (
        brand LIKE '%' || :queryBrand || '%' 
        OR model LIKE '%' || :queryModel || '%'
    )
""")
    fun getBrands(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<String>>

    @Query("SELECT * FROM hw_car WHERE id = :id")
    suspend fun getCar(id: Long): HWEntity

    @Query("DELETE FROM hw_car")
    suspend fun clearAll(): Int

    @Delete
    suspend fun delete(newsEntity: HWEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(newsEntity: HWEntity): Long

    @Update
    suspend fun update(newsEntity: HWEntity)

    @Transaction
    @Query("SELECT * FROM hw_car WHERE id = :id")
    fun getCarWithTags(id: Long): Flow<HWCarWithTags>
}