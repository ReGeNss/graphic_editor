package shapes.OOLine

import androidx.compose.foundation.OverscrollFactory
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape
import shapes.ellipse.EllipseGeometry
import shapes.line.LineGeometry

class OOLineShape(val lineFactory: () -> LineGeometry, val circleFactory: () -> EllipseGeometry, val circleRadius: Float = 25f): Shape() {
    override fun DrawScope.show() {
        with(lineFactory().apply { set(x, y) }) {
            show()
        }
        circleFactory().apply {set(
            Offset(x.x - circleRadius, x.y + circleRadius),
            Offset(x.x + circleRadius, x.y - circleRadius),
        );  show() }
        circleFactory().apply {set(
            Offset(y.x + circleRadius, y.y + circleRadius),
            Offset(y.x - circleRadius, y.y - circleRadius),
        );  show() }
    }
}