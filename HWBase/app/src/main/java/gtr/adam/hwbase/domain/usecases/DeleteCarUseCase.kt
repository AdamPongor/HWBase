package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository
import gtr.adam.hwbase.domain.dataconverters.asHWEntity
import gtr.adam.hwbase.ui.model.HWModelUI
import gtr.adam.hwbase.ui.util.deleteImageFile

class DeleteCarUseCase (
    private val repository: HWRepository
){
    suspend operator fun invoke(car: HWModelUI) {
        deleteImageFile(car.path)
        repository.deleteCar(car.asHWEntity(true))
    }
}