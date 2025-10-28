package shapes.line

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import shapes.BaseShape

class LinePreviewShape(): BaseShape(), ILine {
    override val brush: Brush = SolidColor(Color.Companion.Red)
    override val pathEffect: PathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f))
}