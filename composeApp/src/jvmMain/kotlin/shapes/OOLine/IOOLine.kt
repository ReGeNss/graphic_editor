package shapes.OOLine

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.IShape
import shapes.ellipse.IEllipse
import shapes.line.ILine

interface IOOLine: ILine, IEllipse {
    val circleRadius: Float
    override fun show(scope: DrawScope) {
        val originX = x;
        val originY = y;
        super<ILine>.show(scope)
        set(Offset(originX.x-circleRadius, originX.y+circleRadius), Offset(originX.x+circleRadius, originX.y-circleRadius))
        super<IEllipse>.show(scope)
        set(Offset(originY.x-circleRadius, originY.y+circleRadius), Offset(originY.x+circleRadius, originY.y-circleRadius))
        super<IEllipse>.show(scope)
        set(originX, originY)
    }
}