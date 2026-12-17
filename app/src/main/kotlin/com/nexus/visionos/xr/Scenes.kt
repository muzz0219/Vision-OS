package com.nexus.visionos.xr

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File

/** Virtual places: real 360° panoramas (Poly Haven, CC0), a cinema hall, then the user's own photo. */
object Places {
    const val BUILT_IN = 12
    const val PHOTO = BUILT_IN
    /**
     * Scene index -> bundled 4096x2048 panorama asset (Poly Haven CC0, from 8K originals).
     * Day: sunset, lake, beach, forest, alps, venice. Night: night, lake night, moonlit, city.
     * Index 11 (cinema) is drawn, not photographed.
     */
    val PANORAMAS = mapOf(
        0 to "scenes/sunset.jpg", 1 to "scenes/night.jpg", 2 to "scenes/lake.jpg",
        3 to "scenes/beach.jpg", 4 to "scenes/room.jpg", 5 to "scenes/forest.jpg",
        6 to "scenes/alps.jpg", 7 to "scenes/venice.jpg", 8 to "scenes/lake_night.jpg",
        9 to "scenes/moonlit.jpg", 10 to "scenes/city_night.jpg"
    )
    const val CINEMA = 11

    fun loadBuiltIn(context: Context, scene: Int): Bitmap? =
        PANORAMAS[scene]?.let { runCatching { context.assets.open(it).use(BitmapFactory::decodeStream) }.getOrNull() }
    private const val WIDTH = 4096

    private fun file(context: Context) = File(context.filesDir, "panorama.jpg")
    fun hasPhoto(context: Context) = file(context).exists()
    fun count(context: Context) = BUILT_IN + if (hasPhoto(context)) 1 else 0
    fun next(context: Context, current: Int) = (current + 1) % count(context)

    fun load(context: Context): Bitmap? = if (hasPhoto(context)) BitmapFactory.decodeFile(file(context).path) else null

    /** Keeps a private copy sized for the graphics chip. Returns false if it is not a picture. */
    fun save(context: Context, uri: Uri): Boolean = runCatching {
        fun open() = requireNotNull(context.contentResolver.openInputStream(uri))
        val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        open().use { BitmapFactory.decodeStream(it, null, bounds) }
        if (bounds.outWidth <= 0) return false
        var sample = 1
        while (bounds.outWidth / (sample * 2) >= WIDTH) sample *= 2
        val decoded = open().use { BitmapFactory.decodeStream(it, null, BitmapFactory.Options().apply { inSampleSize = sample }) } ?: return false
        // A 360° picture covers twice as much sideways as up and down.
        val scaled = Bitmap.createScaledBitmap(decoded, WIDTH, WIDTH / 2, true)
        file(context).outputStream().use { scaled.compress(Bitmap.CompressFormat.JPEG, 90, it) }
    }.getOrDefault(false)
}
