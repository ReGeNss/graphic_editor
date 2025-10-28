package editors

import androidx.compose.runtime.MutableState
import interfaces.IShape
import shapes.BaseShape
import shapes.ellipse.EllipsePreviewShape
import shapes.ellipse.EllipseShape

class EllipseEditor(shapes: MutableState<List<IShape>>): ShapeEditor(shapes) {
    override fun createShape(): IShape {
        return EllipseShape()
    }

    override fun createPreviewShape(): IShape {
        return EllipsePreviewShape()
    }
}