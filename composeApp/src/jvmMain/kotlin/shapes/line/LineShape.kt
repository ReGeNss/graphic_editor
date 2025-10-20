package shapes.line

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape

class LineShape() : LineGeometry() {
    override fun DrawScope.show() {
        drawLine(
            brush = SolidColor(Color.Companion.Black),
            start = x,
            end = y,
        )
    }

}