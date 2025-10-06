package shapes.ellipse

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

class EllipseShape() : EllipseGeometry() {
    override fun DrawScope.show() {
        val rect = calcRect()

        drawOval(
            color = Color.Black,
            topLeft = rect.topLeft,
            size = rect.size,
            style = Stroke()
        )
        drawOval(
            color = Color.Yellow,
            topLeft = rect.topLeft,
            size = rect.size,
        )

    }

}