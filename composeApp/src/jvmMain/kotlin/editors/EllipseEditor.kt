package editors

import androidx.compose.runtime.MutableState
import interfaces.Shape
import shapes.ellipse.EllipsePreviewShape
import shapes.ellipse.EllipseShape

class EllipseEditor(shapes: MutableState<List<Shape>>): ShapeEditor(shapes) {
    override fun createShape(): Shape {
        return EllipseShape()
    }

    override fun createPreviewShape(): Shape {
        return EllipsePreviewShape()
    }
}