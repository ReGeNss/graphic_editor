package shapes.cube

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import shapes.line.ILine
import shapes.rect.IRect

interface ICubeShape: ILine, IRect {
    val depth: Offset

    override fun show(scope: DrawScope) {
        val originalX = this.x
        val originalY = this.y

        val f_center = originalX
        val f_corner = originalY
        val f_opposite = Offset(2 * f_center.x - f_corner.x, 2 * f_center.y - f_corner.y)
        val frontTopLeft = Offset(minOf(f_corner.x, f_opposite.x), minOf(f_corner.y, f_opposite.y))
        val frontBottomRight = Offset(maxOf(f_corner.x, f_opposite.x), maxOf(f_corner.y, f_opposite.y))
        val frontTopRight = Offset(frontBottomRight.x, frontTopLeft.y)
        val frontBottomLeft = Offset(frontTopLeft.x, frontBottomRight.y)

        val b_center = originalX + depth
        val b_corner = originalY + depth
        val b_opposite = Offset(2 * b_center.x - b_corner.x, 2 * b_center.y - b_corner.y)
        val backTopLeft = Offset(minOf(b_corner.x, b_opposite.x), minOf(b_corner.y, b_opposite.y))
        val backBottomRight = Offset(maxOf(b_corner.x, b_opposite.x), maxOf(b_corner.y, b_opposite.y))
        val backTopRight = Offset(backBottomRight.x, backTopLeft.y)
        val backBottomLeft = Offset(backTopLeft.x, backBottomRight.y)

        this.set(b_center, b_corner)
        super<IRect>.show(scope)

        this.set(frontTopLeft, backTopLeft)
        super<ILine>.show(scope)

        this.set(frontTopRight, backTopRight)
        super<ILine>.show(scope)

        this.set(frontBottomLeft, backBottomLeft)
        super<ILine>.show(scope)

        this.set(frontBottomRight, backBottomRight)
        super<ILine>.show(scope)

        this.set(originalX, originalY)
        super<IRect>.show(scope)
    }
}