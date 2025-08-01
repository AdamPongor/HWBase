package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.dataconverters.asHWModelUI
import gtr.adam.hwbase.ui.model.HWModelUI
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LoadCarUseCase (
    private val repository: HWRepository
){
    suspend operator fun invoke(id: Long): HWModelUI {
        val car = repository.getCar(id)
        return car.asHWModelUI()
    }
}