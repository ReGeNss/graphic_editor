package shapes.rect

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.window.WindowPosition.PlatformDefault.x
import interfaces.IShape
import shapes.BaseShape

interface IRect: IShape {
    val style: DrawStyle;
    val color: Color;

    override fun show(scope: DrawScope): Unit {
        val opposite = Offset(2 * x.x - y.x, 2 * x.y - y.y)

        val left = minOf(y.x, opposite.x)
        val top = minOf(y.y, opposite.y)
        val right = maxOf(y.x, opposite.x)
        val bottom = maxOf(y.y, opposite.y)

        val rect = Rect(left, top, right, bottom)

        scope.drawRect(
            color = color,
            topLeft = rect.topLeft,
            size = rect.size,
            style = style
        )
    }
}