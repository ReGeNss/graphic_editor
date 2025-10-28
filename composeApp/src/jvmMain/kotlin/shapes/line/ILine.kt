package shapes.line

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.IShape

interface ILine: IShape {
    val brush: Brush
    val pathEffect: PathEffect?
    override fun show(scope: DrawScope) {
        scope.drawLine(
            brush = brush,
            pathEffect = pathEffect,
            start = x,
            end = y,
        )
    }
}