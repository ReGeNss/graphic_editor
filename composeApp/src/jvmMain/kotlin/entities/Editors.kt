package entities

import androidx.compose.runtime.MutableState
import editors.EllipseEditor
import editors.LineEditor
import editors.PointEditor
import editors.RectEditor
import interfaces.Editor
import interfaces.Shape

enum class Editors(val title: String) {
    POINT("Крапка") {
        override fun create(shapes: MutableState<List<Shape>>): Editor {
            return PointEditor(shapes)
        }
    },
    RECT("Прямокутник") {
        override fun create(shapes: MutableState<List<Shape>>): Editor {
            return RectEditor(shapes)
        }
    },
    ELLIPSE("Еліпс") {
        override fun create(shapes: MutableState<List<Shape>>): Editor {
            return EllipseEditor(shapes)
        }
    },
    LINE("Лінія") {
        override fun create(shapes: MutableState<List<Shape>>): Editor {
            return LineEditor(shapes)
        }
    };

    abstract fun create(shapes: MutableState<List<Shape>>): Editor
}