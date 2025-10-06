package shapes.ellipse

import androidx.compose.ui.geometry.Rect
import interfaces.Shape

abstract class EllipseGeometry: Shape() {
    protected fun calcRect(): Rect {
        val left = minOf(x.x, y.x)
        val top = minOf(x.y, y.y)
        val right = maxOf(x.x, y.x)
        val bottom = maxOf(x.y, y.y)

        return Rect(left, top, right, bottom)
    }
}