package gtr.adam.hwbase.data.datasource

import gtr.adam.hwbase.data.entity.HWEntity
import kotlinx.coroutines.flow.Flow

interface HWRepository {
    suspend fun getCars(owned: Boolean): Flow<List<HWEntity>>

    suspend fun getCarsWithQuery(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<HWEntity>>

    suspend fun getBrands(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<String>>

    suspend fun getCar(id: Long): HWEntity

    suspend fun saveCar(car: HWEntity): Long

    suspend fun deleteCar(car: HWEntity)
}