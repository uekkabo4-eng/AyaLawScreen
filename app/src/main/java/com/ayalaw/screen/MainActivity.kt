
package com.ayalaw.screen

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.TextView
import android.view.animation.AccelerateDecelerateInterpolator

class MainActivity : Activity() {

    private val handler = Handler(Looper.getMainLooper())
    private lateinit var container: LinearLayout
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

    private val colors = intArrayOf(
        Color.rgb(238, 190, 85),
        Color.rgb(80, 195, 245),
        Color.rgb(190, 135, 255),
        Color.rgb(90, 220, 165),
        Color.rgb(255, 130, 150),
        Color.rgb(245, 235, 180)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        hideSystemBars()

        container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(20), dp(25), dp(20), dp(25))
            setBackgroundColor(Color.rgb(8, 17, 32))
        }

        val symbol = TextView(this).apply {
            text = "⚖"
            textSize = 55f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(220, 185, 105))
        }

        container.addView(
            symbol,
            LinearLayout.LayoutParams(-1, dp(100))
        )

        lines.forEachIndexed { index, line ->
            val tv = TextView(this).apply {
                text = line
                gravity = Gravity.CENTER
                textDirection = View.TEXT_DIRECTION_RTL
                textAlignment = View.TEXT_ALIGNMENT_CENTER
                typeface = Typeface.create("sans-serif", Typeface.BOLD)
                setTextColor(Color.WHITE)
                textSize = when (index) {
                    1 -> 27f
                    2 -> 29f
                    0 -> 27f
                    else -> 20f
                }
                setLineSpacing(dp(5).toFloat(), 1f)
                alpha = 0f
                setShadowLayer(12f, 0f, 0f, Color.BLACK)
            }

            val params = LinearLayout.LayoutParams(
                -1,
                -2
            ).apply {
                topMargin = dp(9)
                bottomMargin = dp(9)
            }

            container.addView(tv, params)
            textViews.add(tv)
        }

        val footer = TextView(this).apply {
            text = "مكتب المحاماة"
            textSize = 17f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(205, 175, 110))
            typeface = Typeface.DEFAULT_BOLD
        }

        container.addView(
            footer,
            LinearLayout.LayoutParams(-1, dp(65))
        )

        setContentView(container)
        startSequence()
    }

    private fun startSequence() {
        if (!active) return

        val color = colors[cycle % colors.size]
        val mode = cycle % 4

        when (mode) {
            0 -> typeWriter(color)
            1 -> lineByLine(color)
            2 -> zoomEntrance(color)
            3 -> slideEntrance(color)
        }
    }

    // ظهور حرف حرف
    private fun typeWriter(color: Int) {
        var lineIndex = 0

        fun nextLine() {
            if (!active) return

            if (lineIndex >= lines.size) {
                finishSequence()
                return
            }

            val tv = textViews[lineIndex]
            val fullText = lines[lineIndex]
            var charIndex = 0

            tv.text = ""
            tv.setTextColor(color)
            tv.alpha = 1f

            fun nextChar() {
                if (!active) return

                if (charIndex < fullText.length) {
                    charIndex++
                    tv.text = fullText.substring(0, charIndex)
                    handler.postDelayed({ nextChar() }, 65)
                } else {
                    lineIndex++
                    handler.postDelayed({ nextLine() }, 350)
                }
            }

            nextChar()
        }

        nextLine()
    }

    // ظهور سطر سطر
    private fun lineByLine(color: Int) {
        textViews.forEach {
            it.alpha = 0f
            it.translationY = dp(35).toFloat()
            it.setTextColor(color)
        }

        var index = 0

        fun showNext() {
            if (!active) return

            if (index >= textViews.size) {
                finishSequence()
                return
            }

            val tv = textViews[index]

            tv.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(750)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .withEndAction {
                    index++
                    handler.postDelayed({ showNext() }, 350)
                }
                .start()
        }

        showNext()
    }

    // دخول بالتكبير والتوهج
    private fun zoomEntrance(color: Int) {
        textViews.forEach {
            it.alpha = 0f
            it.scaleX = 0.65f
            it.scaleY = 0.65f
            it.setTextColor(color)
        }

        var index = 0

        fun showNext() {
            if (!active) return

            if (index >= textViews.size) {
                finishSequence()
                return
            }

            val tv = textViews[index]

            tv.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(850)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .withEndAction {
                    index++
                    handler.postDelayed({ showNext() }, 300)
                }
                .start()
        }

        showNext()
    }

    // دخول انسيابي من الجوانب
    private fun slideEntrance(color: Int) {
        textViews.forEach {
            it.alpha = 0f
            it.translationX = dp(100).toFloat()
            it.setTextColor(color)
        }

        var index = 0

        fun showNext() {
            if (!active) return

            if (index >= textViews.size) {
                finishSequence()
                return
            }

            val tv = textViews[index]

            tv.animate()
                .alpha(1f)
                .translationX(0f)
                .setDuration(800)
                .setInterpolator(AccelerateDecelerateInterpolator())
                .withEndAction {
                    index++
                    handler.postDelayed({ showNext() }, 300)
                }
                .start()
        }

        showNext()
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
            }

            cycle++
            startSequence()
        }, 2200)
    }

    private fun dp(value: Int): Int {
        return (value * resources.displayMetrics.density).toInt()
    }

    @Suppress("DEPRECATION")
    private fun hideSystemBars() {
        window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_FULLSCREEN
            or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
            or View.SYSTEM_UI_FLAG_LAYOUT_STABLE)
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
}
