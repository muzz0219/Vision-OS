package com.nexus.visionos.xr

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import java.io.File

/** Virtual places: real 360° panoramas, each with a day and a real-dark night version. */
object Places {
    /** Environments with a day/night pair, then the cinema hall, then the user's own photo. */
    const val ENVIRONMENTS = 14
    const val CINEMA = ENVIRONMENTS
    const val BUILT_IN = ENVIRONMENTS + 1
    const val PHOTO = BUILT_IN
    /** Scene index -> bundled panorama base name; the file is "<base>_day.jpg" or "<base>_night.jpg". */
    val PANORAMAS = mapOf(
        0 to "swiss_spring", 1 to "swiss_peaks", 2 to "alpine_lake", 3 to "alpine_meadow",
        4 to "beach", 5 to "venice", 6 to "times_square", 7 to "dubai", 8 to "city",
        9 to "forest", 10 to "canyon", 11 to "room", 12 to "universe", 13 to "ebenalp"
    )
    /** One number for a place in one mode, so a day picture is never shown for night. */
    fun key(scene: Int, night: Boolean) = scene * 2 + if (night) 1 else 0

    fun loadBuiltIn(context: Context, scene: Int, night: Boolean): Bitmap? =
        PANORAMAS[scene]?.let { base ->
            val file = "scenes/" + base + if (night) "_night.jpg" else "_day.jpg"
            runCatching { context.assets.open(file).use(BitmapFactory::decodeStream) }.getOrNull()
        }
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
