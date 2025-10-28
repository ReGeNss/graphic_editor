package editors

import androidx.compose.runtime.MutableState
import interfaces.IShape
import shapes.BaseShape
import shapes.rect.RectPreviewShape
import shapes.rect.RectShape

class RectEditor(shapes: MutableState<List<IShape>>): ShapeEditor(shapes) {
    override fun createShape(): IShape {
        return RectShape()
    }

    override fun createPreviewShape(): IShape {
        return RectPreviewShape()
    }
}