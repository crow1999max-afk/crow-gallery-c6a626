package com.crowbuilt.app

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.core.provider.FontRequest
import androidx.core.provider.FontsContractCompat

object CrowDesign {
    val bg = Color.rgb(11, 5, 7)
    val surface = Color.rgb(28, 16, 22)
    val surfaceHigh = Color.rgb(42, 24, 32)
    val accent = Color.rgb(224, 27, 60)
    val gold = Color.rgb(212, 175, 55)
    val text = Color.WHITE
    val dim = Color.rgb(190, 175, 182)
    val success = Color.rgb(155, 231, 196)
    val primary = Color.rgb(224, 27, 60)
    val hero = Color.rgb(42, 24, 32)
    val chip = Color.rgb(55, 30, 42)
    val art = Color.rgb(80, 40, 60)
    val ghost = Color.rgb(100, 100, 100)
    val array = intArrayOf(224, 27, 60)

    const val spaceS = 8; const val spaceM = 16; const val spaceL = 24
    const val radius = 20f; const val touchMin = 48

    var arabicFont: Typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
    var arabicFontBold: Typeface = Typeface.create("sans-serif-medium", Typeface.BOLD)

    fun loadArabicFont(context: Context) {
        try {
            val request = FontRequest(
                "com.google.android.gms.fonts",
                "com.google.android.gms",
                "name=Cairo&weight=400&italic=0",
                androidx.core.R.array.com_google_android_gms_fonts_certs)
            FontsContractCompat.requestFont(context, request,
                object : FontsContractCompat.FontRequestCallback() {
                    override fun onTypefaceRetrieved(typeface: Typeface) {
                        arabicFont = typeface
                        arabicFontBold = Typeface.create(typeface, Typeface.BOLD)
                    }
                    override fun onTypefaceRequestFailed(reason: Int) {}
                }, Handler(Looper.getMainLooper()))
        } catch (e: Exception) {}
    }

    fun rtl(view: View) {
        view.textDirection = View.TEXT_DIRECTION_RTL
    }

    fun card(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = radius
            setColor(surface)
        }
    }

    fun input(): GradientDrawable {
        return GradientDrawable().apply {
            shape = GradientDrawable.RECTANGLE
            cornerRadius = radius
            setColor(surfaceHigh)
        }
    }

    fun iconDrawable(kind: String, sizePx: Int = 56): Drawable {
        return object : Drawable() {
            private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.WHITE
                style = Paint.Style.STROKE
                strokeWidth = sizePx * 0.09f
                strokeCap = Paint.Cap.ROUND
                strokeJoin = Paint.Join.ROUND
            }
            private val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = gold
                style = Paint.Style.FILL
            }
            override fun draw(canvas: Canvas) {
                val w = bounds.width().toFloat()
                val h = bounds.height().toFloat()
                val u = minOf(w, h) / 24f
                when (kind) {
                    "search" -> {
                        canvas.drawCircle(10.5f * u, 10.5f * u, 6.5f * u, paint)
                        canvas.drawLine(15.5f * u, 15.5f * u, 21f * u, 21f * u, paint)
                    }
                    "home" -> {
                        val p = Path()
                        p.moveTo(3f * u, 11f * u)
                        p.lineTo(12f * u, 3f * u)
                        p.lineTo(21f * u, 11f * u)
                        p.lineTo(19f * u, 11f * u)
                        p.lineTo(19f * u, 21f * u)
                        p.lineTo(5f * u, 21f * u)
                        p.lineTo(5f * u, 11f * u)
                        p.close()
                        canvas.drawPath(p, paint)
                    }
                    "heart" -> {
                        val p = Path()
                        p.moveTo(12f * u, 20f * u)
                        p.cubicTo(4f * u, 14f * u, 3f * u, 9f * u, 6.5f * u, 5.5f * u)
                        p.cubicTo(9f * u, 3f * u, 12f * u, 5f * u, 12f * u, 7f * u)
                        p.cubicTo(12f * u, 5f * u, 15f * u, 3f * u, 17.5f * u, 5.5f * u)
                        p.cubicTo(21f * u, 9f * u, 20f * u, 14f * u, 12f * u, 20f * u)
                        canvas.drawPath(p, paint)
                    }
                    else -> {
                        canvas.drawCircle(12f * u, 12f * u, 8f * u, paint)
                    }
                }
            }
            override fun setAlpha(alpha: Int) {}
            override fun setColorFilter(colorFilter: android.graphics.ColorFilter?) {}
            override fun getOpacity(): Int = android.graphics.PixelFormat.TRANSLUCENT
        }
    }
}