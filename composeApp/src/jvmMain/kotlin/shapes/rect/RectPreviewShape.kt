package shapes.rect

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

class RectPreviewShape: RectGeometry() {
    override fun DrawScope.show() {
        val rect = calcRect()

        drawRect(
            color = Color.Red,
            topLeft = rect.topLeft,
            size = rect.size,
            style = Stroke(
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
            )
        )
    }
}