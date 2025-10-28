package shapes.ellipse

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import interfaces.IShape

interface IEllipse: IShape {
    val color: Color
    val fillColor: Color
    val style: DrawStyle

    override fun show(scope: DrawScope) {
        val left = minOf(x.x, y.x)
        val top = minOf(x.y, y.y)
        val right = maxOf(x.x, y.x)
        val bottom = maxOf(x.y, y.y)

        val rect = Rect(left, top, right, bottom)

        scope.drawOval(
            color = color,
            topLeft = rect.topLeft,
            size = rect.size,
            style = style
        )
        scope.drawOval(
            color = fillColor,
            topLeft = rect.topLeft,
            size = rect.size,
        )

    }
}