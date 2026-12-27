package com.kin.easynotes.presentation.screens.edit

import android.graphics.BitmapFactory

fun coverColors(path: String): List<Int> {
    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeFile(path, options)
    options.inSampleSize = (maxOf(options.outWidth, options.outHeight) / 96).coerceAtLeast(1)
    options.inJustDecodeBounds = false
    val bitmap = BitmapFactory.decodeFile(path, options) ?: return emptyList()
    val pixels = IntArray(bitmap.width * bitmap.height)
    bitmap.getPixels(pixels, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
    val ranked = pixels.filter { it ushr 24 == 255 }.groupBy { it and 0xF0F0F0 }.values
        .sortedByDescending { it.size }
        .map { group ->
            fun avg(shift: Int) = group.sumOf { (it shr shift) and 255 } / group.size
            val hsv = FloatArray(3); android.graphics.Color.RGBToHSV(avg(16), avg(8), avg(0), hsv); hsv[1] = minOf(hsv[1] * 0.6f, 0.3f); hsv[2] = 0.85f + hsv[2] * 0.1f; android.graphics.Color.HSVToColor(hsv)
        }
    val picked = mutableListOf<Int>()
    for (c in ranked) {
        val distinct = picked.all { p -> listOf(16, 8, 0).sumOf { kotlin.math.abs(((p shr it) and 255) - ((c shr it) and 255)) } > 24 }
        if (distinct) picked.add(c)
        if (picked.size == 6) break
    }
    return picked
}
