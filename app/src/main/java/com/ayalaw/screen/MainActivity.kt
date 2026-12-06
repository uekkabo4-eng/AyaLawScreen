
package com.ayalaw.screen

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.*
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.view.animation.*
import android.widget.LinearLayout
import android.widget.TextView
import kotlin.math.*

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private lateinit var container: LinearLayout
    private lateinit var scaleView: JusticeScaleView
    private val textViews = mutableListOf<TextView>()
    private var cycle = 0
    private var active = true

    private val lines = listOf(
        "الأستاذة",
        "آية حمادة عبد الفتاح حسين",
        "المحامية",
        "بالاستئناف العالي ومجلس الدولة",
        "ومحاكم النقض والمحكمة الدستورية العليا",
        "والمحاكم الاقتصادية والمدنية والجنائية"
    )

    private val palettes = arrayOf(
        intArrayOf(
            Color.rgb(242, 199, 105),
            Color.rgb(255, 255, 255),
            Color.rgb(91, 205, 255)
        ),
        intArrayOf(
            Color.rgb(195, 160, 255),
            Color.WHITE,
            Color.rgb(105, 230, 210)
        ),
        intArrayOf(
            Color.rgb(255, 174, 145),
            Color.WHITE,
            Color.rgb(255, 218, 130)
        ),
        intArrayOf(
            Color.rgb(100, 220, 210),
            Color.WHITE,
            Color.rgb(180, 195, 255)
        ),
        intArrayOf(
            Color.rgb(255, 205, 120),
            Color.WHITE,
            Color.rgb(255, 145, 190)
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        hideSystemBars()

        container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(18), dp(12), dp(18), dp(12))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(5, 12, 29),
                    Color.rgb(13, 29, 55),
                    Color.rgb(8, 17, 35)
                )
            )
        }

        scaleView = JusticeScaleView(this)
        container.addView(
            scaleView,
            LinearLayout.LayoutParams(-1, dp(205))
        )

        lines.forEachIndexed { index, line ->
            val tv = TextView(this).apply {
                text = line
                gravity = Gravity.CENTER
                textDirection = View.TEXT_DIRECTION_RTL
                textAlignment = View.TEXT_ALIGNMENT_CENTER
                typeface = android.graphics.Typeface.create(
                    "sans-serif",
                    android.graphics.Typeface.BOLD
                )

                textSize = when (index) {
                    1 -> 25f
                    2 -> 27f
                    0 -> 23f
                    else -> 17f
                }

                setTextColor(Color.WHITE)
                setLineSpacing(dp(3).toFloat(), 1f)
                setShadowLayer(15f, 0f, 2f, Color.BLACK)
                alpha = 0f
            }

            val params = LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = dp(if (index == 1) 7 else 5)
                bottomMargin = dp(5)
            }

            container.addView(tv, params)
            textViews.add(tv)
        }

        val footer = TextView(this).apply {
            text = "مكتب المحاماة"
            textSize = 16f
            gravity = Gravity.CENTER
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            setTextColor(Color.rgb(225, 190, 112))
            letterSpacing = 0.08f
        }

        container.addView(
            footer,
            LinearLayout.LayoutParams(-1, dp(42))
        )

        setContentView(container)
        startSequence()
    }

    private fun startSequence() {
        if (!active) return

        val palette = palettes[cycle % palettes.size]
        val mode = cycle % 5

        textViews.forEachIndexed { index, tv ->
            tv.text = lines[index]
            tv.setTextColor(
                when (index) {
                    1 -> palette[0]
                    2 -> palette[2]
                    else -> Color.WHITE
                }
            )
            tv.alpha = 0f
            tv.translationX = 0f
            tv.translationY = 0f
            tv.scaleX = 1f
            tv.scaleY = 1f
            tv.rotationY = 0f
        }

        scaleView.setAccent(palette[0])

        when (mode) {
            0 -> cinematicRise()
            1 -> staggeredSlide()
            2 -> elegantZoom()
            3 -> threeDimensional()
            4 -> typeWriter()
        }
    }

    // حركة سينمائية صاعدة
    private fun cinematicRise() {
        animateSequentially { tv, index, next ->
            tv.translationY = dp(75).toFloat()
            tv.scaleX = 0.92f
            tv.scaleY = 0.92f

            tv.animate()
                .alpha(1f)
                .translationY(0f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(750)
                .setStartDelay(0)
                .setInterpolator(
                    PathInterpolator(0.18f, 0.85f, 0.25f, 1f)
                )
                .withEndAction { next() }
                .start()
        }
    }

    // دخول متتابع من الجانبين
    private fun staggeredSlide() {
        animateSequentially { tv, index, next ->
            val direction = if (index % 2 == 0) -1 else 1
            tv.translationX = dp(180 * direction).toFloat()
            tv.scaleX = 0.96f

            tv.animate()
                .alpha(1f)
                .translationX(0f)
                .scaleX(1f)
                .setDuration(850)
                .setInterpolator(
                    OvershootInterpolator(0.65f)
                )
                .withEndAction { next() }
                .start()
        }
    }

    // تكبير سينمائي ناعم
    private fun elegantZoom() {
        animateSequentially { tv, index, next ->
            tv.scaleX = 0.55f
            tv.scaleY = 0.55f
            tv.translationY = dp(12).toFloat()

            tv.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .translationY(0f)
                .setDuration(850)
                .setInterpolator(
                    DecelerateInterpolator(1.8f)
                )
                .withEndAction { next() }
                .start()
        }
    }

    // تأثير دخول ثلاثي الأبعاد
    private fun threeDimensional() {
        animateSequentially { tv, index, next ->
            tv.rotationY = if (index % 2 == 0) 85f else -85f
            tv.scaleX = 0.85f

            tv.animate()
                .alpha(1f)
                .rotationY(0f)
                .scaleX(1f)
                .setDuration(900)
                .setInterpolator(
                    DecelerateInterpolator(1.5f)
                )
                .withEndAction { next() }
                .start()
        }
    }

    // كتابة حرف حرف
    private fun typeWriter() {
        var lineIndex = 0

        fun showLine() {
            if (!active) return

            if (lineIndex >= lines.size) {
                finishSequence()
                return
            }

            val tv = textViews[lineIndex]
            val fullText = lines[lineIndex]
            var charIndex = 0

            tv.text = ""
            tv.alpha = 1f
            tv.translationY = dp(8).toFloat()

            tv.animate()
                .translationY(0f)
                .setDuration(250)
                .start()

            fun showChar() {
                if (!active) return

                if (charIndex < fullText.length) {
                    charIndex++
                    tv.text = fullText.substring(0, charIndex)
                    handler.postDelayed({ showChar() }, 48)
                } else {
                    lineIndex++
                    handler.postDelayed({ showLine() }, 300)
                }
            }

            showChar()
        }

        showLine()
    }

    private fun animateSequentially(
        animation: (TextView, Int, () -> Unit) -> Unit
    ) {
        var index = 0

        fun next() {
            if (!active) return

            if (index >= textViews.size) {
                finishSequence()
                return
            }

            val current = index++
            animation(textViews[current], current) {
                handler.postDelayed({ next() }, 110)
            }
        }

        next()
    }

    private fun finishSequence() {
        if (!active) return

        handler.postDelayed({
            if (!active) return@postDelayed

            textViews.forEach {
                it.animate().cancel()
                it.alpha = 0f
                it.translationX = 0f
                it.translationY = 0f
                it.scaleX = 1f
                it.scaleY = 1f
                it.rotationY = 0f
            }

            cycle++
            startSequence()
        }, 2800)
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    @Suppress("DEPRECATION")
    private fun hideSystemBars() {
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
    }

    @Suppress("DEPRECATION")
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) hideSystemBars()
    }

    override fun onDestroy() {
        active = false
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }

    // ميزان عدالة مرسوم بحجم كبير
    private inner class JusticeScaleView(
        context: android.content.Context
    ) : View(context) {

        private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
        private var accent = Color.rgb(242, 199, 105)

        fun setAccent(color: Int) {
            accent = color
            invalidate()
        }

        override fun onDraw(canvas: Canvas) {
            super.onDraw(canvas)

            val cx = width / 2f
            val top = dp(12).toFloat()
            val baseY = height - dp(12).toFloat()

            val gold = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.STROKE
                strokeWidth = dp(5).toFloat()
                strokeCap = Paint.Cap.ROUND
                strokeJoin = Paint.Join.ROUND
                color = accent
                setShadowLayer(dp(12).toFloat(), 0f, 0f, accent)
            }

            val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.FILL
                color = accent
                setShadowLayer(dp(12).toFloat(), 0f, 0f, accent)
            }

            // القمة
            canvas.drawCircle(cx, top + dp(8), dp(9).toFloat(), fill)

            // العمود الرئيسي
            canvas.drawLine(
                cx, top + dp(17),
                cx, baseY - dp(27), gold
            )

            // الذراع الأفقي
            val armY = top + dp(48)
            val armWidth = min(width * 0.76f, dp(260).toFloat())

            canvas.drawLine(
                cx - armWidth / 2, armY,
                cx + armWidth / 2, armY,
                gold
            )

            // مركز الميزان
            canvas.drawCircle(cx, armY, dp(6).toFloat(), fill)

            val left = cx - armWidth / 2
            val right = cx + armWidth / 2
            val bowlY = armY + dp(48)

            // حبال كفتي الميزان
            canvas.drawLine(left, armY, left, bowlY, gold)
            canvas.drawLine(right, armY, right, bowlY, gold)

            // كفتا الميزان
            val bowlWidth = armWidth * 0.34f

            val leftPath = Path().apply {
                moveTo(left - bowlWidth / 2, bowlY)
                quadTo(left, bowlY + dp(35), left + bowlWidth / 2, bowlY)
            }

            val rightPath = Path().apply {
                moveTo(right - bowlWidth / 2, bowlY)
                quadTo(right, bowlY + dp(35), right + bowlWidth / 2, bowlY)
            }

            gold.strokeWidth = dp(4).toFloat()
            canvas.drawPath(leftPath, gold)
            canvas.drawPath(rightPath, gold)

            // قاعدة الميزان
            canvas.drawLine(
                cx - dp(55), baseY - dp(22),
                cx + dp(55), baseY - dp(22),
                gold
            )

            canvas.drawRoundRect(
                cx - dp(40).toFloat(),
                baseY - dp(20).toFloat(),
                cx + dp(40).toFloat(),
                baseY - dp(10).toFloat(),
                dp(5).toFloat(),
                dp(5).toFloat(),
                fill
            )

            canvas.drawRoundRect(
                cx - dp(75).toFloat(),
                baseY - dp(9).toFloat(),
                cx + dp(75).toFloat(),
                baseY.toFloat(),
                dp(5).toFloat(),
                dp(5).toFloat(),
                fill
            )
        }
    }
}
