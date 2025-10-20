package shapes.cube

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import interfaces.Shape
import shapes.line.LineGeometry
import shapes.line.LineShape
import shapes.rect.RectGeometry
import shapes.rect.RectShape
import kotlin.math.abs

class CubeShape(val lineFactory: () -> LineGeometry, val rectFactory: () -> RectGeometry, val depth: Offset = Offset(50f, -50f)): Shape() {
    override fun DrawScope.show() {
        val frontFace = rectFactory()
        val backFace = rectFactory()
        val connectingLines = List(4) { lineFactory() }

        frontFace.set(x, y)
        val backCenter = x + depth
        val backCorner = y + depth
        backFace.set(backCenter, backCorner)

        val f_center = x
        val f_corner = y
        val f_opposite = Offset(2 * f_center.x - f_corner.x, 2 * f_center.y - f_corner.y)
        val frontTopLeft = Offset(minOf(f_corner.x, f_opposite.x), minOf(f_corner.y, f_opposite.y))
        val frontBottomRight = Offset(maxOf(f_corner.x, f_opposite.x), maxOf(f_corner.y, f_opposite.y))
        val frontTopRight = Offset(frontBottomRight.x, frontTopLeft.y)
        val frontBottomLeft = Offset(frontTopLeft.x, frontBottomRight.y)

        val b_center = backCenter
        val b_corner = backCorner
        val b_opposite = Offset(2 * b_center.x - b_corner.x, 2 * b_center.y - b_corner.y)
        val backTopLeft = Offset(minOf(b_corner.x, b_opposite.x), minOf(b_corner.y, b_opposite.y))
        val backBottomRight = Offset(maxOf(b_corner.x, b_opposite.x), maxOf(b_corner.y, b_opposite.y))
        val backTopRight = Offset(backBottomRight.x, backTopLeft.y)
        val backBottomLeft = Offset(backTopLeft.x, backBottomRight.y)

        connectingLines[0].set(frontTopLeft, backTopLeft)
        connectingLines[1].set(frontTopRight, backTopRight)
        connectingLines[2].set(frontBottomLeft, backBottomLeft)
        connectingLines[3].set(frontBottomRight, backBottomRight)

        with(backFace) {
            show()
        }
        connectingLines.forEach { line ->
            with(line) {
                show()
            }
        }
        with(frontFace) {
            show()
        }
    }
}