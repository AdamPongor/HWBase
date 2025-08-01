package gtr.adam.hwbase.ui.util

sealed class UiEvent {
    data class Failure(val message: String) : UiEvent()
    object GameStart: UiEvent()
    object Success : UiEvent()
}