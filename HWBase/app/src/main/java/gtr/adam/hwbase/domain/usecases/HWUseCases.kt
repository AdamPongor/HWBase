package gtr.adam.hwbase.domain.usecases

class HWUseCases (
    val loadList: LoadListUseCase,
    val saveCar: SaveCarUseCase,
    val loadCar: LoadCarUseCase,
    val deleteCar: DeleteCarUseCase,
    val searchHelpers: GetSearchHelpersUseCase,

    val loadAllTags: LoadAllTagsUseCase,
    val createTag: CreateTagUseCase,
    val loadTagsForCar: LoadTagsForCarUseCase,
    val addTagToCar: AddTagToCarUseCase,
    val setTagCompleted: SetTagCompletedUseCase
)