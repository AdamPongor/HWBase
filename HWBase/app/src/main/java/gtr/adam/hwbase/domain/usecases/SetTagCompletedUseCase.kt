package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class SetTagCompletedUseCase(
    private val repository: HWRepository
) {
    suspend operator fun invoke(
        carId: Long,
        tagId: Long,
        completed: Boolean
    ) = repository.setTagCompleted(carId, tagId, completed)
}