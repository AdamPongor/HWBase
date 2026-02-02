package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class LoadTagsForCarUseCase(
    private val repository: HWRepository
) {
    operator fun invoke(carId: Long) =
        repository.getTagsForCar(carId)
}