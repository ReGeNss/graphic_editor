package shapes.line

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import shapes.BaseShape

class LineShape(): BaseShape(), ILine {
    override val brush: Brush = SolidColor(Color.Companion.Black)
    override val pathEffect: PathEffect? = null
}