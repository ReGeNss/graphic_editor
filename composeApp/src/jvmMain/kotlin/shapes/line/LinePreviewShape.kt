package shapes.line

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape

class LinePreviewShape: Shape() {
    override fun DrawScope.show() {
        drawLine(
            brush = SolidColor(Color.Companion.Red),
            start = x,
            end = y,
        )
    }
}