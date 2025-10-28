package editors

import androidx.compose.runtime.MutableState
import interfaces.IShape
import shapes.BaseShape
import shapes.line.LinePreviewShape
import shapes.line.LineShape

class LineEditor(shapes: MutableState<List<IShape>>): ShapeEditor(shapes) {
    override fun createShape(): IShape {
        return LineShape()
    }

    override fun createPreviewShape(): IShape {
        return LinePreviewShape()
    }

}