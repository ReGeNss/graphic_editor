package interfaces

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope

interface IShape {
    val x: Offset
    val y: Offset

    fun set(x:Offset, y: Offset): Unit
    fun show(scope: DrawScope): Unit
}
