package gtr.adam.hwbase.data.relation

data class HWTagWithStatus(
    val tagId: Long,
    val name: String,
    val isCompleted: Boolean
)