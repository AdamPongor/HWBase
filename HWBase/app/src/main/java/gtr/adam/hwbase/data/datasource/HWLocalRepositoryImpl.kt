package gtr.adam.hwbase.data.datasource

import gtr.adam.hwbase.data.dao.HWCarDao
import gtr.adam.hwbase.data.dao.HWCarTagDao
import gtr.adam.hwbase.data.dao.HWTagDao
import gtr.adam.hwbase.data.entity.HWCarTagCrossRef
import gtr.adam.hwbase.data.entity.HWEntity
import gtr.adam.hwbase.data.entity.HWTagEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import javax.inject.Inject

class HWLocalRepositoryImpl@Inject constructor(
    private val HWdao: HWCarDao,
    private val tagDao: HWTagDao,
    private val carTagDao: HWCarTagDao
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

    override suspend fun updateCar(car: HWEntity) {
        HWdao.update(car)
    }

    override suspend fun deleteCar(car: HWEntity) {
        return HWdao.delete(car)
    }

    // --- Tags ---
    override fun getAllTags() =
        tagDao.getAllTags()

    override suspend fun addTag(name: String): Long =
        tagDao.insert(HWTagEntity(name = name))

    // --- Car <-> Tag ---
    override fun getTagsForCar(carId: Long) =
        carTagDao.getTagsForCar(carId)

    override suspend fun addTagToCar(carId: Long, tagId: Long) =
        carTagDao.addTagToCar(
            HWCarTagCrossRef(carId, tagId)
        )

    override suspend fun setTagCompleted(
        carId: Long,
        tagId: Long,
        completed: Boolean
    ) = carTagDao.setCompleted(carId, tagId, completed)
}