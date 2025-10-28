package entities

import androidx.compose.runtime.MutableState
import editors.CubeEditor
import editors.EllipseEditor
import editors.LineEditor
import editors.OOLineEditor
import editors.PointEditor
import editors.RectEditor
import interfaces.Editor
import interfaces.IShape
import shapes.BaseShape

enum class Editors(val title: String) {
    POINT("Крапка") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return PointEditor(shapes)
        }
    },
    RECT("Прямокутник") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return RectEditor(shapes)
        }
    },
    ELLIPSE("Еліпс") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return EllipseEditor(shapes)
        }
    },
    LINE("Лінія") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return LineEditor(shapes)
        }
    },
    CUBE("Куб") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return CubeEditor(shapes)
        }
    },
    OOLINE("ООлінія") {
        override fun create(shapes: MutableState<List<IShape>>): Editor {
            return OOLineEditor(shapes)
        }
    };

    abstract fun create(shapes: MutableState<List<IShape>>): Editor
}