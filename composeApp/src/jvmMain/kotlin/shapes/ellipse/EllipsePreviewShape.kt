package shapes.ellipse

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

class EllipsePreviewShape: EllipseGeometry() {
    override fun DrawScope.show() {
        val rect = calcRect()

        drawOval(
            color = Color.Red,
            topLeft = rect.topLeft,
            size = rect.size,
            style = Stroke()
        )
    }
}