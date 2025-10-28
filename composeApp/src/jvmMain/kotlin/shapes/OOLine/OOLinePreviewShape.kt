package shapes.OOLine

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class OOLinePreviewShape(override val circleRadius: Float = 25f): BaseShape(), IOOLine {
    override val brush: Brush = SolidColor(Color.Companion.Red)
    override val pathEffect: PathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))
    override val color: Color = Color.Red
    override val fillColor: Color = Color.Transparent
    override val style: DrawStyle = Stroke(
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
    )
}
