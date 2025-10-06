package shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape

class PointShape(val alpha: Float? = null): Shape() {
    override fun DrawScope.show() {
        drawPoints(
            listOf(Offset(y.x, y.y)),
            pointMode = PointMode.Companion.Points,
            color = Color.Companion.Black.copy(alpha = alpha ?: 1f),
            strokeWidth = 8f
        )
    }
}