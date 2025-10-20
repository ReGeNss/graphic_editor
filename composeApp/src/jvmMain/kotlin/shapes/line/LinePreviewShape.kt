package shapes.line

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape

class LinePreviewShape: LineGeometry() {
    override fun DrawScope.show() {
        drawLine(
            brush = SolidColor(Color.Companion.Red),
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
            start = x,
            end = y,
        )
    }
}