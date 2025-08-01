package gtr.adam.hwbase.navigation

sealed class Screen(val route: String) {
    data object WishList : Screen("wish")
    data object OwnedList : Screen("owned")
    data object Detail : Screen("detail?carId={carId}") {
        fun createRoute(carId: Long?): String {
            val carIdPart = carId?.toString() ?: ""
            return "detail?carId=$carIdPart"
        }
    }
}