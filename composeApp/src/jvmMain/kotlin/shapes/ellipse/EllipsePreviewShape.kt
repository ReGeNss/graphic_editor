package shapes.ellipse

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class EllipsePreviewShape: BaseShape(), IEllipse {
    override val color: Color = Color.Red
    override val fillColor: Color = Color.Transparent
    override val style: DrawStyle = Stroke(
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
    )
}