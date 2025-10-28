package shapes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PointMode
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.IShape

class PointShape(val alpha: Float? = null): BaseShape(), IShape {
    override fun show(scope: DrawScope) {
        scope.drawPoints(
            listOf(Offset(y.x, y.y)),
            pointMode = PointMode.Companion.Points,
            color = Color.Companion.Black.copy(alpha = alpha ?: 1f),
            strokeWidth = 8f
        )
    }
}