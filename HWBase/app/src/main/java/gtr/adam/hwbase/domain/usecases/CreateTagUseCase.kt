package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class CreateTagUseCase (
    private val repository: HWRepository
) {
    suspend operator fun invoke(name: String) =
        repository.addTag(name)
}