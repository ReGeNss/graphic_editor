package editors

import androidx.compose.runtime.MutableState
import interfaces.IShape
import shapes.BaseShape
import shapes.cube.CubePreviewShape
import shapes.cube.CubeShape
import shapes.line.LinePreviewShape
import shapes.line.LineShape
import shapes.rect.RectPreviewShape
import shapes.rect.RectShape

class CubeEditor(shapes: MutableState<List<IShape>>): ShapeEditor(shapes) {
    override fun createShape(): IShape {
        return CubeShape()
    }

    override fun createPreviewShape(): IShape {
        return CubePreviewShape()
    }
}