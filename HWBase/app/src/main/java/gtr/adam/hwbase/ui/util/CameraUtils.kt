package gtr.adam.hwbase.ui.util

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import java.io.File

fun decodeAndFixOrientation(file: String): Bitmap {
    val originalBitmap = BitmapFactory.decodeFile(file)

    val exif = ExifInterface(file)
    val rotation = when (exif.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)) {
        ExifInterface.ORIENTATION_ROTATE_90 -> 90f
        ExifInterface.ORIENTATION_ROTATE_180 -> 180f
        ExifInterface.ORIENTATION_ROTATE_270 -> 270f
        else -> 0f
    }

    val matrix = Matrix().apply { postRotate(rotation) }
    return Bitmap.createBitmap(originalBitmap, 0, 0, originalBitmap.width, originalBitmap.height, matrix, true)
}

fun deleteImageFile(path: String?): Boolean {
    if (path != null) {
        val file = File(path)
        return file.exists() && file.delete()
    }
    return false
}

fun existsImageFile(path: String?): Boolean {
    if (path != null) {
        val file = File(path)
        return file.exists()
    }
    return false
}

const val tempImgDir = "IMG_TEMP.jpg"

fun getImgDir(carId: Long?): String {
    return if (carId != null) "IMG_${carId}.jpg" else tempImgDir
}