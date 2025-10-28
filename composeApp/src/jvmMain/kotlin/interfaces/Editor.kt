package interfaces

import androidx.compose.runtime.MutableState
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.DrawScope
import shapes.BaseShape


abstract class Editor(protected var shapes: MutableState<List<IShape>>){
    abstract fun onLBDown(position: Offset): Unit
    abstract fun onLBUp(position: Offset): Unit
    abstract fun onMouseMove(curMousePosition: Offset): Unit
    fun DrawScope.onPaint() {
        for (shape in shapes.value) {shape.run {show(this@onPaint)}}
    }

    protected fun addShape(shape: IShape): Unit {
        if(shapes.value.size == 113) {
            shapes.value -= shapes.value.first()
        }
        shapes.value += shape
    }
}
