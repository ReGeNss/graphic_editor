package shapes.ellipse

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class EllipseShape() : BaseShape(), IEllipse {
    override val color: Color = Color.Black
    override val fillColor: Color = Color.Yellow
    override val style: DrawStyle = Stroke()
}