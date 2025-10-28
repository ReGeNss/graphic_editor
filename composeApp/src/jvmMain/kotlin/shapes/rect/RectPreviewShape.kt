package shapes.rect

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class RectPreviewShape: BaseShape(), IRect {
    override var color: Color = Color.Red
    override var style: DrawStyle = Stroke(
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
    )
}