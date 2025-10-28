package shapes.OOLine

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape
import shapes.ellipse.IEllipse
import shapes.line.ILine


class OOLineShape(override val circleRadius: Float = 25f): BaseShape(), IOOLine {
    override val color: Color = Color.Black
    override val fillColor: Color = Color.Yellow
    override val brush: Brush = SolidColor(Color.Companion.Black)
    override val pathEffect: PathEffect? = null
    override val style: DrawStyle = Stroke()
}