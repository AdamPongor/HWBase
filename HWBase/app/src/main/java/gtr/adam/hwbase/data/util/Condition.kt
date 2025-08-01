package gtr.adam.hwbase.data.util

import androidx.compose.ui.graphics.Color

enum class Condition {
    UNOPENED, MINT, SCRATCHED,  WORN, CUSTOM
}

fun Condition.toColor(): Color = when (this) {
    Condition.UNOPENED  -> Color(0xFF5DC4EC)
    Condition.MINT      -> Color(0xFFA0FF8B)
    Condition.SCRATCHED -> Color(0xFFD9DAAA)
    Condition.WORN      -> Color(0xFFF9A1A1)
    Condition.CUSTOM    -> Color(0xFFE675FC)
}

fun Condition.LightColor(): Color = when (this) {
    Condition.UNOPENED  -> Color(0xFF5DC4EC)
    Condition.MINT      -> Color(0xFF44CF6C)
    Condition.SCRATCHED -> Color(0xFFF7D488)
    Condition.WORN      -> Color(0xFFFF5E5B)
    Condition.CUSTOM    -> Color(0xFFEFABFF)
}

fun Condition.DarkColor(): Color = when (this) {
    Condition.UNOPENED  -> Color(0xFF156484)
    Condition.MINT      -> Color(0xFF1D6230)
    Condition.SCRATCHED -> Color(0xFF815D0E)
    Condition.WORN      -> Color(0xFF9A0806)
    Condition.CUSTOM    -> Color(0xFF59046C)
}