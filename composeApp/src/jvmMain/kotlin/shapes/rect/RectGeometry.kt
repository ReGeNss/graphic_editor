package shapes.rect

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import interfaces.Shape
import kotlin.math.abs

abstract class RectGeometry: Shape() {
    protected fun calcRect(): Rect {
        val opposite = Offset(2 * x.x - y.x, 2 * x.y - y.y)

        val left = minOf(y.x, opposite.x)
        val top = minOf(y.y, opposite.y)
        val right = maxOf(y.x, opposite.x)
        val bottom = maxOf(y.y, opposite.y)

        return Rect(left, top, right, bottom)
    }
}