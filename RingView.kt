package com.showcase

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.SweepGradient
import android.util.AttributeSet
import android.view.View

class RingView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs) {

    var progress: Float = 1f
        set(value) {
            field = value.coerceIn(0f, 1f)
            invalidate()
        }

    private val stroke = context.dp(14).toFloat()
    private val track = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = stroke
        color = 0xFFE6EEFB.toInt()
    }
    private val arc = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = stroke
        strokeCap = Paint.Cap.ROUND
    }
    private val rect = RectF()

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        val pad = stroke / 2f + context.dp(2)
        rect.set(pad, pad, w - pad, h - pad)
        arc.shader = SweepGradient(
            w / 2f, h / 2f,
            intArrayOf(0xFF0B2A6B.toInt(), 0xFF38BDF8.toInt(), 0xFF2563EB.toInt(), 0xFFC62828.toInt(), 0xFF0B2A6B.toInt()),
            floatArrayOf(0f, 0.35f, 0.6f, 0.82f, 1f)
        )
    }

    override fun onDraw(canvas: Canvas) {
        canvas.drawOval(rect, track)
        if (progress <= 0f) return
        canvas.save()
        canvas.rotate(-90f, width / 2f, height / 2f)
        canvas.drawArc(rect, 0f, 360f * progress, false, arc)
        canvas.restore()
    }
}
