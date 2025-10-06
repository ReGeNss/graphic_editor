package interfaces

import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope

abstract class Shape() {
    protected var x: Offset = Offset.Zero;
    protected var y: Offset = Offset.Zero;

    fun set(x:Offset, y: Offset): Unit {
        this.x = x
        this.y = y
    }

    abstract fun DrawScope.show(): Unit
}
