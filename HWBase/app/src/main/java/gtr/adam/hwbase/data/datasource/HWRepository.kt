package gtr.adam.hwbase.data.datasource

import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.entity.HWTagEntity
import gtr.adam.hwbase.data.relation.HWTagWithStatus
import kotlinx.coroutines.flow.Flow

interface HWRepository {
    // CARS
    suspend fun getCars(owned: Boolean): Flow<List<HWEntity>>

    suspend fun getCarsWithQuery(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<HWEntity>>

    suspend fun getBrands(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<String>>

    suspend fun getCar(id: Long): HWEntity

    suspend fun saveCar(car: HWEntity): Long

    suspend fun updateCar(car: HWEntity)

    suspend fun deleteCar(car: HWEntity)

    // TAGS

    fun getAllTags(): Flow<List<HWTagEntity>>

    suspend fun addTag(name: String): Long

    // Car <-> Tag

    fun getTagsForCar(carId: Long): Flow<List<HWTagWithStatus>>

    suspend fun addTagToCar(carId: Long, tagId: Long)

    suspend fun setTagCompleted(carId: Long, tagId: Long, completed: Boolean)
}