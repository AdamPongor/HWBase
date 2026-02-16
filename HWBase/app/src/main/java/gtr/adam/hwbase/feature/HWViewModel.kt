package gtr.adam.hwbase.feature

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.camera.core.ImageProxy
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import gtr.adam.hwbase.data.util.Condition
import gtr.adam.hwbase.domain.usecases.HWUseCases
import gtr.adam.hwbase.ui.model.HWModelUI
import gtr.adam.hwbase.ui.model.ListUI
import gtr.adam.hwbase.ui.util.UiEvent
import gtr.adam.hwbase.ui.util.deleteImageFile
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HWViewModel  @Inject constructor(
    private val useCases: HWUseCases
)  : ViewModel() {
    private val _state = MutableStateFlow(HWState())
    val state = _state.asStateFlow()

    private val _uiEvent = Channel<UiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

//    init {
//        loadList(null)
//    }

    fun onEvent(event: HWEvent){
        when (event) {
            is HWEvent.LoadList -> {
                loadList(event.query)
            }
            is HWEvent.ChangeQuery -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            query = event.query
                        )
                    )
                }
            }
            is HWEvent.ExpandConditionMenu -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            conditionExpanded = event.expand
                        )
                    )
                }
            }
            is HWEvent.UpdateSelectedCar -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            selectedCar = it.hwData.selectedCar.copy(
                                brand = event.brand ?: it.hwData.selectedCar.brand,
                                model = event.model ?: it.hwData.selectedCar.model,
                                color = event.color ?: it.hwData.selectedCar.color,
                                condition = event.condition ?: it.hwData.selectedCar.condition,
                                description = event.description ?: it.hwData.selectedCar.description,
                                edition = event.edition ?: it.hwData.selectedCar.edition
                            )
                        )
                    )
                }
            }
            is HWEvent.LoadSelectedCar -> {
                viewModelScope.launch {
                    val car = useCases.loadCar(event.id)
                    val tags = useCases.loadAllTags().first()
                    val carTags = useCases.loadTagsForCar(event.id).first()
                    _state.update {
                        it.copy(
                            hwData = it.hwData.copy(
                                selectedCar = car,
                                allCarTags = tags,
                                selectedCarTags = carTags
                            )
                        )
                    }
                }
            }
            is HWEvent.SetSelectedCar -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            selectedCar = event.car
                        )
                    )
                }
            }
            is HWEvent.SetOwned -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            owned = event.owned
                        )
                    )
                }
            }
            is HWEvent.SaveSelectedCar -> {
                viewModelScope.launch {
                    //val car = useCases.loadCarUseCase(event.id)
                    useCases.saveCar(state.value.hwData.selectedCar, state.value.hwData.owned)
                }
            }
            is HWEvent.DeleteCar -> {
                viewModelScope.launch {
                    useCases.deleteCar(event.car)
                }
            }
            is HWEvent.ShowColorSelector -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            showColorDialog = event.show
                        )
                    )
                }
            }
            is HWEvent.ImageTaken -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            selectedCar = it.hwData.selectedCar.copy(
                                path = event.path ?: it.hwData.selectedCar.path,
                            ),
                            cameraView = false
                        )
                    )
                }
            }
            is HWEvent.DeleteImage -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            selectedCar = it.hwData.selectedCar.copy(
                                path = null,
                            ),
                        )
                    )
                }
            }
            is HWEvent.CancelImage -> {
                if (_state.value.hwData.selectedCar.id == null){
                    deleteImageFile(event.path)
                    return
                } else {
                    viewModelScope.launch {
                        val savedPath = useCases.loadCar(_state.value.hwData.selectedCar.id!!).path
                        if (savedPath != event.path) {
                            deleteImageFile(event.path)
                        }
                    }
                }
            }
            is HWEvent.ShowCamera -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            cameraView = event.show
                        )
                    )
                }
            }
            is HWEvent.Collect -> {
                viewModelScope.launch {
                    val car = useCases.loadCar(event.id)
                    _state.update {
                        it.copy(
                            hwData = it.hwData.copy(
                                selectedCar = car
                            )
                        )
                    }
                    useCases.saveCar(state.value.hwData.selectedCar, true)
                }
            }
            is HWEvent.ExpandItem -> {
                _state.update {
                    it.copy(
                        hwData = it.hwData.copy(
                            expanded = if (event.id == _state.value.hwData.expanded) null else event.id
                        )
                    )
                }
            }
            is HWEvent.AddNewTag -> {
                viewModelScope.launch {
                    useCases.createTag(event.name)
                }
            }
            is HWEvent.AddTagToCar -> {
                if (state.value.hwData.selectedCar.id != null) {
                    viewModelScope.launch {
                        useCases.addTagToCar(carId = state.value.hwData.selectedCar.id!!, tagId = event.tagId)
                    }
                }
            }
            is HWEvent.SetTagCompletion -> {
                if (state.value.hwData.selectedCar.id != null) {
                    viewModelScope.launch {
                        useCases.setTagCompleted(carId = state.value.hwData.selectedCar.id!!, tagId = event.tagId, completed = true)
                    }
                }
            }
            else -> {}
        }
    }
    private fun loadList(query: String){
        viewModelScope.launch {
            useCases.loadList(query, state.value.hwData.owned).collect { cars ->
                _state.update {
                    it.copy(hwData = it.hwData.copy(
                        hwCars = cars
                    ))
                }
            }
        }
    }
}

fun imageProxyToBitmap(imageProxy: ImageProxy): Bitmap? {
    val planeProxy = imageProxy.planes.firstOrNull() ?: return null
    val buffer = planeProxy.buffer
    val bytes = ByteArray(buffer.remaining())
    buffer.get(bytes)
    return BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
}

data class HWState(
    val hwData: ListUI = ListUI()
)

sealed class HWEvent {
    data class ChangeQuery(val query: String): HWEvent()
    data class LoadList(val query: String): HWEvent()
    data class LoadSelectedCar(val id: Long): HWEvent()
    data class DeleteCar(val car: HWModelUI): HWEvent()
    object SaveSelectedCar: HWEvent()
    data class ExpandConditionMenu(val expand: Boolean): HWEvent()
    data class SetOwned(val owned: Boolean): HWEvent()
    data class SetSelectedCar(val car: HWModelUI): HWEvent()
    data class UpdateSelectedCar(val brand: String? = null, val model: String? = null, val color: Color? = null, val condition: Condition? = null, val description: String? = null, val edition: String? = null): HWEvent()
    data class ShowColorSelector(val show: Boolean): HWEvent()
    data class ImageTaken(val path: String?): HWEvent()
    data class DeleteImage(val path: String?): HWEvent()
    data class CancelImage(val path: String?): HWEvent()
    data class ShowCamera(val show: Boolean): HWEvent()
    data class Collect(val id: Long): HWEvent()
    data class ExpandItem(val id: Int?): HWEvent()
    data class AddNewTag(val name: String): HWEvent()
    data class AddTagToCar(val tagId: Long): HWEvent()
    data class SetTagCompletion(val tagId: Long): HWEvent()
}