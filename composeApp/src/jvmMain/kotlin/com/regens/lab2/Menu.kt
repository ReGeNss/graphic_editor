package com.regens.lab2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.DropdownMenuItem
import androidx.compose.material.Icon
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import entities.MenuItem

@Composable
fun Menu(title: String, items: List<MenuItem>, alignment: Alignment = Alignment.CenterStart) {
    var open by remember { mutableStateOf(false) }
//    var selected by remember { mutableStateOf(0) }
    Box(Modifier.fillMaxWidth(),alignment) {
        TextButton(onClick = { open = !open }) {
            Text(title)
        }
        DropdownMenu(
            modifier = Modifier.padding(0.dp).defaultMinSize(minWidth = 175.dp),
            expanded = open,
            onDismissRequest = { open = false }
        ) {
            items.mapIndexed { i, item ->
                DropdownMenuItem(
                    onClick = {
                        open = false; item.onClick()
//                        selected = i
                      },
                ) {
                    Row {
//                        if(selected == i) {
//                            Checkbox(checked = true, onCheckedChange = null)
//                            Box(Modifier.width(10.dp)) {}
//                        }
                        Text(item.text)
                    }
                }
            }
        }
    }
}
