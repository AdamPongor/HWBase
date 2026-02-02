package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class AddTagToCarUseCase(
    private val repository: HWRepository
) {
    suspend operator fun invoke(carId: Long, tagId: Long) =
        repository.addTagToCar(carId, tagId)
}