package editors

import androidx.compose.runtime.MutableState
import interfaces.Shape
import shapes.line.LinePreviewShape
import shapes.line.LineShape

class LineEditor(shapes: MutableState<List<Shape>>): ShapeEditor(shapes) {
    override fun createShape(): Shape {
        return LineShape()
    }

    override fun createPreviewShape(): Shape {
        return LinePreviewShape()
    }

}