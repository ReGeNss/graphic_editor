package shapes.cube

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class CubePreviewShape(override val depth: Offset = Offset(50f,-50f)): BaseShape(), ICubeShape {
    override val brush: Brush = SolidColor(Color.Companion.Red)
    override val pathEffect: PathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))
    override var color: Color = Color.Red
    override var style: DrawStyle = Stroke(
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f)),
    )
}