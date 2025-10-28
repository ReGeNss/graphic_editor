package editors

import androidx.compose.runtime.MutableState
import androidx.compose.ui.geometry.Offset
import interfaces.Editor
import interfaces.IShape
import shapes.BaseShape
import kotlin.collections.plus

abstract class ShapeEditor(shapes: MutableState<List<IShape>>): Editor(shapes) {
    private var previewVisible: Boolean = false
    private var start: Offset = Offset.Zero

    override fun onLBDown(position: Offset) {
        start = position
    }

    override fun onLBUp(position: Offset) {
        shapes.value -= shapes.value.last()
        addShape(createShape().apply { set(start, position) })
        previewVisible = false
    }

    override fun onMouseMove(curMousePosition: Offset) {
        val preview = createPreviewShape().apply { set(start, curMousePosition) }
        if(!previewVisible) {
            previewVisible = true
            shapes.value += preview
            return
        }
        shapes.value -= shapes.value.last()
        shapes.value += preview
    }

    protected abstract fun createShape(): IShape
    protected abstract fun createPreviewShape(): IShape

}