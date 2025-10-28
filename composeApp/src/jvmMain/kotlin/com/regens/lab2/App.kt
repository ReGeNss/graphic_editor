package com.regens.lab2

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.changedToDown
import androidx.compose.ui.input.pointer.pointerInput
import entities.Editors
import entities.MenuItem
import entities.ToolBarData
import interfaces.Editor
import interfaces.IShape
import shapes.BaseShape
import org.jetbrains.compose.ui.tooling.preview.Preview
import shapes.OOLine.OOLineShape
import shapes.ellipse.EllipseShape
import shapes.line.LineShape
import shapes.PointShape
import shapes.cube.CubeShape
import shapes.rect.RectShape

@Composable
@Preview
fun App(selectedEditor: MutableState<Editors>) {
    MaterialTheme {
        val shapes = remember { mutableStateOf(listOf<IShape>()) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Menu(title = "Обʼєкти", items = Editors.entries.map { editor ->
                MenuItem(
                    text = editor.title,
                    onClick = {selectedEditor.value = editor}
                )
            })
            HorizontalDivider()
            ToolBar(
                selected = selectedEditor,
                items = listOf(
                    ToolBarData(
                        value = Editors.POINT,
                        onClick = {selectedEditor.value = Editors.POINT},
                        trip = Editors.POINT.title,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = {
                                    PointShape().run {
                                        set(x = Offset(0f,0f), y = Offset(0f,0f))
                                        show(this@Canvas)
                                    }
                                }
                            )
                        }
                    ),
                    ToolBarData(
                        value = Editors.RECT,
                        onClick = {selectedEditor.value = Editors.RECT},
                        trip = Editors.RECT.title,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = { RectShape().run { set(
                                    x = Offset(0f, 0f),
                                    y = Offset(17f, 10f),
                                )
                                    show(this@Canvas)
                                }
                                         },
                            )
                        }
                    ),
                    ToolBarData(
                        onClick = {selectedEditor.value = Editors.LINE},
                        trip = Editors.LINE.title,
                        value = Editors.LINE,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = {
                                    LineShape().run {
                                        set(x=Offset(-15f,-15f), y=Offset(15f,15f))
                                        show(this@Canvas)
                                    }
                                }
                        ) }
                    ),
                    ToolBarData(
                        onClick = {selectedEditor.value = Editors.ELLIPSE},
                        trip = Editors.ELLIPSE.title,
                        value = Editors.ELLIPSE,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = {
                                    EllipseShape().run {
                                        set(x=Offset(-15f,-10f), y=Offset(15f,10f))
                                        show(this@Canvas)
                                    }
                                }
                            )
                        }
                    ),
                    ToolBarData(
                        onClick = {selectedEditor.value = Editors.CUBE},
                        trip = Editors.CUBE.title,
                        value = Editors.CUBE,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = {
                                    CubeShape(Offset(5f,-5f)).run {
                                        set(x=Offset(0f,0f), y=Offset(15f,15f))
                                        show(this@Canvas)
                                    }
                                }
                            )
                        }
                    ),
                    ToolBarData(
                        onClick = {selectedEditor.value = Editors.OOLINE},
                        trip = Editors.OOLINE.title,
                        value = Editors.OOLINE,
                        content = {
                            Canvas(
                                modifier = Modifier,
                                onDraw = {
                                    OOLineShape( 5f).run {
                                        set(x=Offset(-15f,-10f), y=Offset(15f,10f))
                                        show(this@Canvas)
                                    }
                                }
                            )
                        }
                    ),
                )

            )

            SelectionBoxDemo(selectedEditor.value.create(shapes))
        }
    }
}

@Composable
fun SelectionBoxDemo(editor: Editor) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clipToBounds()
            .pointerInput(editor) {
                awaitPointerEventScope {
                    while (true) {
                        val event = awaitPointerEvent()
                        val down = event.changes.firstOrNull { it.changedToDown() }
                        if (down != null) {
                            editor.onLBDown(down.position)

                            while (true) {
                                val move = awaitPointerEvent()
                                val change = move.changes.first()
                                editor.onMouseMove(change.position)
                                change.consume()

                                if (!change.pressed) {
                                    editor.onLBUp(change.position)
                                    break
                                }
                            }
                        }
                    }
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            editor.run { onPaint() }

        }
    }
}