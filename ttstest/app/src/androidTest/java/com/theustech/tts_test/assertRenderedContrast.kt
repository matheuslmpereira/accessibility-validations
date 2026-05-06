package com.theustech.tts_test

import android.graphics.Bitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.captureToImage
import org.junit.Assert.fail
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.sqrt

fun SemanticsNodeInteraction.assertRenderedContrast(
    minRatio: Double = 4.5,
    minForegroundPixels: Int = 8
) {
    val bitmap = captureToImage().asAndroidBitmap()

    val buckets = bitmap
        .collectColorBuckets()
        .filter { it.count >= minForegroundPixels }

    if (buckets.size < 2) {
        fail("Não foi possível detectar foreground/background suficientes no bitmap.")
    }

    val background = buckets.maxBy { it.count }

    val foregroundCandidates = buckets
        .filter { colorDistance(it.color, background.color) > 64.0 }

    if (foregroundCandidates.isEmpty()) {
        fail("Não foi possível detectar cor de foreground diferente do background.")
    }

    val worstCandidate = foregroundCandidates.minBy {
        contrastRatio(it.color, background.color)
    }

    val ratio = contrastRatio(worstCandidate.color, background.color)

    if (ratio < minRatio) {
        fail(
            """
            Contraste renderizado insuficiente.
            Ratio: $ratio
            Esperado: >= $minRatio
            Background: ${background.color.toHex()}
            Foreground provável: ${worstCandidate.color.toHex()}
            Pixels foreground: ${worstCandidate.count}
            """.trimIndent()
        )
    }
}

private data class ColorBucket(
    val color: Int,
    val count: Int
)

private fun Bitmap.collectColorBuckets(): List<ColorBucket> {
    val map = mutableMapOf<Int, Int>()

    for (y in 0 until height) {
        for (x in 0 until width) {
            val color = getPixel(x, y)

            val alpha = android.graphics.Color.alpha(color)
            if (alpha < 255) continue

            val quantized = quantizeColor(color)
            map[quantized] = (map[quantized] ?: 0) + 1
        }
    }

    return map.map { ColorBucket(it.key, it.value) }
}

private fun quantizeColor(color: Int): Int {
    val r = android.graphics.Color.red(color) / 8 * 8
    val g = android.graphics.Color.green(color) / 8 * 8
    val b = android.graphics.Color.blue(color) / 8 * 8

    return android.graphics.Color.rgb(r, g, b)
}

private fun contrastRatio(
    foreground: Int,
    background: Int
): Double {
    val foregroundLuminance = relativeLuminance(foreground)
    val backgroundLuminance = relativeLuminance(background)

    val lighter = max(foregroundLuminance, backgroundLuminance)
    val darker = min(foregroundLuminance, backgroundLuminance)

    return (lighter + 0.05) / (darker + 0.05)
}

private fun relativeLuminance(color: Int): Double {
    fun channel(value: Int): Double {
        val normalized = value / 255.0
        return if (normalized <= 0.03928) {
            normalized / 12.92
        } else {
            ((normalized + 0.055) / 1.055).pow(2.4)
        }
    }

    val r = channel(android.graphics.Color.red(color))
    val g = channel(android.graphics.Color.green(color))
    val b = channel(android.graphics.Color.blue(color))

    return 0.2126 * r + 0.7152 * g + 0.0722 * b
}

private fun colorDistance(
    a: Int,
    b: Int
): Double {
    val dr = android.graphics.Color.red(a) - android.graphics.Color.red(b)
    val dg = android.graphics.Color.green(a) - android.graphics.Color.green(b)
    val db = android.graphics.Color.blue(a) - android.graphics.Color.blue(b)

    return sqrt((dr * dr + dg * dg + db * db).toDouble())
}

private fun Int.toHex(): String {
    val r = android.graphics.Color.red(this)
    val g = android.graphics.Color.green(this)
    val b = android.graphics.Color.blue(this)

    return "#%02X%02X%02X".format(r, g, b)
}