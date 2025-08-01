package gtr.adam.hwbase.domain.usecases

import gtr.adam.hwbase.data.datasource.HWRepository

class HWUseCases (
    val repository: HWRepository,
    val loadListUseCase: LoadListUseCase,
    val saveCarUseCase: SaveCarUseCase,
    val loadCarUseCase: LoadCarUseCase,
    val deleteCarUseCase: DeleteCarUseCase,
    val searchHelpersUseCase: GetSearchHelpersUseCase
)