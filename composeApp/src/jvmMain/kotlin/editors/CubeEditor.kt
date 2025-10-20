package editors

import androidx.compose.runtime.MutableState
import interfaces.Editor
import interfaces.Shape
import shapes.cube.CubeShape
import shapes.line.LinePreviewShape
import shapes.line.LineShape
import shapes.rect.RectPreviewShape
import shapes.rect.RectShape

class CubeEditor(shapes: MutableState<List<Shape>>): ShapeEditor(shapes) {
    override fun createShape(): Shape {
        return CubeShape(
            lineFactory = {LineShape()},
            rectFactory = {RectShape()},
        )
    }

    override fun createPreviewShape(): Shape {
        return CubeShape(
            lineFactory = { LinePreviewShape() },
            rectFactory = { RectPreviewShape() },
        )
    }
}