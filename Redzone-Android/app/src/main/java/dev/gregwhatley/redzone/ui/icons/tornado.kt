package dev.gregwhatley.redzone.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
val tornado: ImageVector
  get() {
    if (_tornado != null) {
      return _tornado!!
    }
    _tornado =
      ImageVector.Builder(
          name = "tornado",
          defaultWidth = 24.dp,
          defaultHeight = 24.dp,
          viewportWidth = 24f,
          viewportHeight = 24f,
        )
        .apply {
          path(
            fill = SolidColor(Color.Black),
            fillAlpha = 1f,
            stroke = null,
            strokeAlpha = 1f,
            strokeLineWidth = 1f,
            strokeLineCap = StrokeCap.Butt,
            strokeLineJoin = StrokeJoin.Bevel,
            strokeLineMiter = 1f,
            pathFillType = PathFillType.NonZero,
          ) {
            moveTo(4.48f, 3f)
            horizontalLineTo(19.53f)
            quadToRelative(1.18f, 0f, 1.74f, 1f)
            reflectiveQuadTo(21.25f, 6f)
            lineTo(13.73f, 19f)
            quadTo(13.15f, 20f, 12f, 20f)
            reflectiveQuadTo(10.28f, 19f)
            lineTo(2.75f, 6f)
            quadTo(2.18f, 5f, 2.74f, 4f)
            reflectiveQuadTo(4.48f, 3f)
            close()
            moveToRelative(0f, 2f)
            lineTo(6.2f, 8f)
            horizontalLineTo(17.8f)
            lineTo(19.53f, 5f)
            horizontalLineTo(4.48f)
            close()
            moveToRelative(2.9f, 5f)
            lineTo(9.1f, 13f)
            horizontalLineToRelative(5.8f)
            lineToRelative(1.72f, -3f)
            horizontalLineTo(7.38f)
            close()
            moveToRelative(2.9f, 5f)
            lineTo(12f, 18f)
            lineToRelative(1.73f, -3f)
            horizontalLineTo(10.28f)
            close()
          }
        }
        .build()
    return _tornado!!
  }

private var _tornado: ImageVector? = null
