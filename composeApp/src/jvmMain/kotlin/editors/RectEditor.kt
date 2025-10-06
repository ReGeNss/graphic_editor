package editors

import androidx.compose.runtime.MutableState
import interfaces.Shape
import shapes.rect.RectPreviewShape
import shapes.rect.RectShape

class RectEditor(shapes: MutableState<List<Shape>>): ShapeEditor(shapes) {
    override fun createShape(): Shape {
        return RectShape()
    }

    override fun createPreviewShape(): Shape {
        return RectPreviewShape()
    }
}