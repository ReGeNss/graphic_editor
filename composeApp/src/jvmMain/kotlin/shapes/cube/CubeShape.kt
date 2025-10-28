package shapes.cube

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.DrawStyle
import androidx.compose.ui.graphics.drawscope.Stroke
import interfaces.IShape
import shapes.BaseShape

class CubeShape(override val depth: Offset = Offset(50f,-50f)): BaseShape(), ICubeShape {
    override var color: Color = Color.Companion.Black
    override var style: DrawStyle = Stroke()
    override val brush: Brush = SolidColor(Color.Companion.Red)
    override val pathEffect: PathEffect? = null
}