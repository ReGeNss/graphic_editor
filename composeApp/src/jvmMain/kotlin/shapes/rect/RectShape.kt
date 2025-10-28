package shapes.rect

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import shapes.BaseShape

class RectShape(): BaseShape(), IRect {
    override var color: Color = Color.Companion.Black
    override var style: DrawStyle = Stroke()
}