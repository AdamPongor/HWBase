package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class LoadAllTagsUseCase(
    private val repository: HWRepository
) {
    operator fun invoke() =
        repository.getAllTags()
}