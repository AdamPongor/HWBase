package gtr.adam.hwbase.data.datasource

import gtr.adam.hwbase.data.dao.HWDao
import gtr.adam.hwbase.data.entity.HWEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import javax.inject.Inject

class HWLocalRepositoryImpl@Inject constructor(
    private val HWdao: HWDao
): HWRepository {
    override suspend fun getCars(owned: Boolean): Flow<List<HWEntity>> {
        return HWdao.getAll(owned)
    }

    override suspend fun getCarsWithQuery(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<HWEntity>> {
        return HWdao.getCars(queryBrand, queryModel, owned)
    }

    override suspend fun getBrands(queryBrand: String, queryModel: String, owned: Boolean): Flow<List<String>>{
        return if (queryBrand.isBlank() && queryModel.isBlank()){
            emptyFlow()
        } else {
            HWdao.getBrands(queryBrand, queryModel, owned)
        }
    }

    override suspend fun getCar(id: Long): HWEntity {
        return HWdao.getCar(id)
    }

    override suspend fun saveCar(car: HWEntity): Long {
        return HWdao.insertOrUpdate(car)
    }

    override suspend fun deleteCar(car: HWEntity) {
        return HWdao.delete(car)
    }

}