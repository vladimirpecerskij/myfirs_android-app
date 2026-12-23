package com.bignerdranch.android.draganddraw

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.PointF
import android.os.Bundle
import android.os.Parcelable
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import java.io.Serializable
import kotlin.math.max
import kotlin.math.min

data class Box(val origin: PointF) : Serializable {
    var current: PointF = origin
    val left: Float get() = min(origin.x, current.x)
    val right: Float get() = max(origin.x, current.x)
    val top: Float get() = min(origin.y, current.y)
    val bottom: Float get() = max(origin.y, current.y)
}

/**
 * Модуль 7 (BNR гл. 30; O'Reilly гл. 3–4): Кастомный View с обработкой событий касания
 * и сохранением нарисованных фигур при изменении конфигурации (повороте экрана).
 */
class BoxDrawingView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var currentBox: Box? = null
    private val boxen = mutableListOf<Box>()

    private val boxPaint = Paint().apply {
        color = 0x22ff0000
    }
    private val backgroundPaint = Paint().apply {
        color = 0xfff8efe0.toInt()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val current = PointF(event.x, event.y)
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                currentBox = Box(current).also { boxen.add(it) }
            }
            MotionEvent.ACTION_MOVE -> {
                currentBox?.let {
                    it.current = current
                    invalidate()
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                currentBox = null
            }
        }
        return true
    }

    override fun onDraw(canvas: Canvas) {
        canvas.drawPaint(backgroundPaint)
        for (box in boxen) {
            canvas.drawRect(box.left, box.top, box.right, box.bottom, boxPaint)
        }
    }

    override fun onSaveInstanceState(): Parcelable {
        val superState = super.onSaveInstanceState()
        return Bundle().apply {
            putParcelable(KEY_SUPER_STATE, superState)
            putSerializable(KEY_BOXEN, ArrayList(boxen))
        }
    }

    override fun onRestoreInstanceState(state: Parcelable?) {
        if (state is Bundle) {
            @Suppress("DEPRECATION")
            super.onRestoreInstanceState(state.getParcelable(KEY_SUPER_STATE))
            @Suppress("DEPRECATION", "UNCHECKED_CAST")
            val saved = state.getSerializable(KEY_BOXEN) as? ArrayList<Box>
            if (saved != null) {
                boxen.clear()
                boxen.addAll(saved)
            }
        } else {
            super.onRestoreInstanceState(state)
        }
    }

    companion object {
        private const val KEY_SUPER_STATE = "super_state"
        private const val KEY_BOXEN = "saved_boxen"
    }
}
