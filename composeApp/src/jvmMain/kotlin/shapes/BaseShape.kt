package shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.IShape

abstract class BaseShape(): IShape {
    override var x: Offset = Offset.Zero;
    override var y: Offset = Offset.Zero;

    override fun set(x:Offset, y: Offset): Unit {
        this.x = x
        this.y = y
    }
}