package entities

import androidx.compose.runtime.Composable

data class  ToolBarData<T> (
    val onClick: () -> Unit,
    val trip: String,
    val content: @Composable () -> Unit,
    val value: T,
)