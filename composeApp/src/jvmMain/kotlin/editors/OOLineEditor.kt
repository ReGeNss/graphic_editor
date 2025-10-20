package editors

import androidx.compose.runtime.MutableState
import androidx.compose.ui.geometry.Offset
import interfaces.Editor
import interfaces.Shape
import shapes.OOLine.OOLineShape
import shapes.ellipse.EllipsePreviewShape
import shapes.ellipse.EllipseShape
import shapes.line.LinePreviewShape
import shapes.line.LineShape

class OOLineEditor(shapes: MutableState<List<Shape>>) : ShapeEditor(shapes) {
    override fun createShape(): Shape {
        return OOLineShape(
            { LineShape() },
            { EllipseShape() }
        )
    }

    override fun createPreviewShape(): Shape {
        return OOLineShape(
            { LinePreviewShape() },
            { EllipsePreviewShape() }
        )
    }

}