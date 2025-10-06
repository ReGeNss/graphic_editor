package shapes.rect

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

class RectShape() : RectGeometry() {
    override fun DrawScope.show() {
        val rect = calcRect()

        drawRect(
            color = Color.Companion.Black,
            topLeft = rect.topLeft,
            size = rect.size,
            style = Stroke()
        )
    }

}