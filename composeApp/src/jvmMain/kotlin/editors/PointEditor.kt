package editors

import androidx.compose.runtime.MutableState
import androidx.compose.ui.geometry.Offset
import interfaces.Editor
import interfaces.Shape
import shapes.PointShape

class PointEditor(shapes: MutableState<List<Shape>>): Editor(shapes) {
    override fun onLBDown(position: Offset) {}

    override fun onLBUp(position: Offset) {
        addShape(PointShape().apply {set(position, position)})
    }

    override fun onMouseMove(curMousePosition: Offset) {}
}