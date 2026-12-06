package com.ayalaw.screen

import android.app.Activity
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.view.ViewGroup
import android.content.Context
import android.animation.ValueAnimator
import android.view.animation.LinearInterpolator
import kotlin.math.min

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_FULLSCREEN
            or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION)
        setContentView(LawDisplayView(this))
    }

    @Suppress("DEPRECATION")
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            window.decorView.systemUiVisibility =
                (View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION)
        }
    }
}

private class LawDisplayView(context: Context) : View(context) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create("sans-serif", Typeface.BOLD)
    }
    private val colors = intArrayOf(
        Color.rgb(232, 190, 92), Color.rgb(75, 190, 235),
        Color.rgb(190, 130, 245), Color.rgb(90, 210, 160),
        Color.rgb(255, 130, 145), Color.rgb(235, 225, 150)
    )
    private var cycle = 0
    private var progress = 0f
    private val animator = ValueAnimator.ofFloat(0f, 1f).apply {
        duration = 9000L
        repeatCount = ValueAnimator.INFINITE
        interpolator = LinearInterpolator()
        addUpdateListener {
            val p = it.animatedValue as Float
            if (p < progress) cycle++
            progress = p
            invalidate()
        }
    }

    init {
        setLayerType(View.LAYER_TYPE_SOFTWARE, null)
        animator.start()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        canvas.drawColor(Color.rgb(10, 20, 38))

        // Soft decorative rings
        val decor = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.STROKE
            strokeWidth = 2f
            color = Color.argb(35, 218, 183, 112)
        }
        canvas.drawCircle(w / 2f, h / 2f, min(w, h) * 0.43f, decor)
        canvas.drawCircle(w / 2f, h / 2f, min(w, h) * 0.46f, decor)

        val chosen = colors[cycle % colors.size]
        val pulse = 0.88f + 0.12f * kotlin.math.sin(progress * Math.PI).toFloat()
        paint.color = chosen
        paint.textSize = thirtySp(w)
        paint.alpha = 255

        val centerY = h * 0.39f + (1f - pulse) * 18f
        val lines = listOf(
            "الأستاذة",
            "آية حمادة عبد الفتاح حسين",
            "المحامية",
            "بالاستئناف العالي ومجلس الدولة",
            "ومحاكم النقض والمحكمة الدستورية العليا",
            "والمحاكم الاقتصادية والمدنية والجنائية"
        )
        val sizes = floatArrayOf(
            w * 0.060f, w * 0.064f, w * 0.052f,
            w * 0.040f, w * 0.036f, w * 0.036f
        )
        val gap = h * 0.075f
        val total = gap * (lines.size - 1)
        var y = centerY - total / 2f
        lines.forEachIndexed { index, line ->
            paint.textSize = sizes[index].coerceAtMost(58f)
            paint.color = if (index == 2) Color.WHITE else chosen
            paint.setShadowLayer(18f, 0f, 0f, chosen)
            canvas.drawText(line, w / 2f, y, paint)
            paint.clearShadowLayer()
            y += gap
        }

        val small = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(190, 164, 111)
            textAlign = Paint.Align.CENTER
            textSize = w * 0.032f
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        }
        canvas.drawText("⚖", w / 2f, h * 0.16f, small.apply { textSize = w * 0.12f })
        canvas.drawText("مكتب المحاماة", w / 2f, h * 0.82f, small.apply { textSize = w * 0.032f })
    }

    private fun thirtySp(width: Float): Float = (width * 0.06f).coerceAtMost(52f)

    override fun onDetachedFromWindow() {
        animator.cancel()
        super.onDetachedFromWindow()
    }
}
