package editors

import androidx.compose.runtime.MutableState
import interfaces.IShape
import shapes.BaseShape
import shapes.OOLine.OOLinePreviewShape
import shapes.OOLine.OOLineShape
import shapes.ellipse.EllipsePreviewShape
import shapes.ellipse.EllipseShape
import shapes.line.LinePreviewShape
import shapes.line.LineShape
import shapes.rect.RectShape

class OOLineEditor(shapes: MutableState<List<IShape>>) : ShapeEditor(shapes) {
    override fun createShape(): IShape {
        return OOLineShape()
    }

    override fun createPreviewShape(): IShape {
        return OOLinePreviewShape()
    }

}