package com.regens.lab2

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.TooltipArea
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import entities.ToolBarData
import org.jetbrains.skia.Surface
import java.awt.Color

@Composable
fun <T> ToolBar(items: List<ToolBarData<T>>, selected: MutableState<T>) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Box(Modifier.width(10.dp)) {}
        items.mapIndexed { i, item ->
            val isSelected = selected.value == item.value
            ToolBar(
                modifier = Modifier.border(1.dp, androidx.compose.ui.graphics.Color.run { if(isSelected) Gray else Black }),
                trip = item.trip,
                onClick = {
                    if(!isSelected) {
                        selected.value = item.value
                    }
                    item.onClick()
                },
                content = {item.content()},
            )
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ToolBar(modifier: Modifier = Modifier, trip: String,  onClick: () -> Unit, content: @Composable () -> Unit) {
    Box(modifier = Modifier.padding(4.dp)) {
        TooltipArea(
            tooltip = {Text(trip)},
        ) {
            IconButton(
                modifier = modifier.size(25.dp, 25.dp),
                onClick = onClick,
            ) {
                content()
            }
        }
    }
}
