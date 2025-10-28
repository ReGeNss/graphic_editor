package editors

import androidx.compose.runtime.MutableState
import androidx.compose.ui.geometry.Offset
import interfaces.Editor
import interfaces.IShape
import shapes.BaseShape
import shapes.PointShape

class PointEditor(shapes: MutableState<List<IShape>>): Editor(shapes) {
    override fun onLBDown(position: Offset) {}

    override fun onLBUp(position: Offset) {
        addShape(PointShape().apply {set(position, position)})
    }

    override fun onMouseMove(curMousePosition: Offset) {}
}