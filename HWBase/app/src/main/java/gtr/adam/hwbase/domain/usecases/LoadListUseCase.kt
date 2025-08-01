package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.dataconverters.asHWModelUI
import gtr.adam.hwbase.ui.model.HWModelUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LoadListUseCase (
    private val repository: HWRepository
){
    suspend operator fun invoke(query: String, owned: Boolean): Flow<List<HWModelUI>> {
        val cars = repository.getCarsWithQuery(query, query, owned)
        return cars.map {  list -> list.map { it.asHWModelUI() } }
    }
}