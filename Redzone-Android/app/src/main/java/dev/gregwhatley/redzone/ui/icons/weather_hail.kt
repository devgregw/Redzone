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
val weather_hail: ImageVector
  get() {
    if (_weather_hail != null) {
      return _weather_hail!!
    }
    _weather_hail =
      ImageVector.Builder(
          name = "weather_hail",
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
            moveTo(13.65f, 21.85f)
            lineToRelative(-0.8f, 0.8f)
            quadTo(12.7f, 22.8f, 12.5f, 22.8f)
            reflectiveQuadTo(12.15f, 22.65f)
            lineToRelative(-0.8f, -0.8f)
            quadTo(11.2f, 21.7f, 11.2f, 21.5f)
            reflectiveQuadToRelative(0.15f, -0.35f)
            lineToRelative(0.8f, -0.8f)
            quadTo(12.3f, 20.2f, 12.5f, 20.2f)
            reflectiveQuadToRelative(0.35f, 0.15f)
            lineToRelative(0.8f, 0.8f)
            quadTo(13.8f, 21.3f, 13.8f, 21.5f)
            reflectiveQuadToRelative(-0.15f, 0.35f)
            close()
            moveTo(8.53f, 20.98f)
            quadTo(8.3f, 20.75f, 8.3f, 20.45f)
            reflectiveQuadTo(8.53f, 19.93f)
            lineToRelative(1.9f, -1.9f)
            quadTo(10.65f, 17.8f, 10.95f, 17.8f)
            reflectiveQuadToRelative(0.53f, 0.22f)
            reflectiveQuadToRelative(0.22f, 0.53f)
            reflectiveQuadToRelative(-0.22f, 0.52f)
            lineToRelative(-1.9f, 1.9f)
            quadTo(9.35f, 21.2f, 9.05f, 21.2f)
            reflectiveQuadTo(8.53f, 20.98f)
            close()
            moveToRelative(8.13f, -2.13f)
            lineToRelative(-0.8f, 0.8f)
            quadTo(15.7f, 19.8f, 15.5f, 19.8f)
            reflectiveQuadTo(15.15f, 19.65f)
            lineToRelative(-0.8f, -0.8f)
            quadTo(14.2f, 18.7f, 14.2f, 18.5f)
            reflectiveQuadToRelative(0.15f, -0.35f)
            lineToRelative(0.8f, -0.8f)
            quadTo(15.3f, 17.2f, 15.5f, 17.2f)
            reflectiveQuadToRelative(0.35f, 0.15f)
            lineToRelative(0.8f, 0.8f)
            quadTo(16.8f, 18.3f, 16.8f, 18.5f)
            reflectiveQuadToRelative(-0.15f, 0.35f)
            close()
            moveToRelative(-9f, 0f)
            lineToRelative(-0.8f, 0.8f)
            quadTo(6.7f, 19.8f, 6.5f, 19.8f)
            reflectiveQuadTo(6.15f, 19.65f)
            lineToRelative(-0.8f, -0.8f)
            quadTo(5.2f, 18.7f, 5.2f, 18.5f)
            reflectiveQuadTo(5.35f, 18.15f)
            lineToRelative(0.8f, -0.8f)
            quadTo(6.3f, 17.2f, 6.5f, 17.2f)
            reflectiveQuadToRelative(0.35f, 0.15f)
            lineToRelative(0.8f, 0.8f)
            quadTo(7.8f, 18.3f, 7.8f, 18.5f)
            reflectiveQuadTo(7.65f, 18.85f)
            close()
            moveTo(7.5f, 16f)
            quadTo(5.23f, 16f, 3.61f, 14.39f)
            reflectiveQuadTo(2f, 10.5f)
            quadTo(2f, 8.42f, 3.38f, 6.88f)
            quadTo(4.75f, 5.32f, 6.78f, 5.05f)
            quadTo(7.58f, 3.63f, 8.96f, 2.81f)
            reflectiveQuadTo(12f, 2f)
            quadToRelative(2.25f, 0f, 3.91f, 1.44f)
            reflectiveQuadToRelative(2.01f, 3.59f)
            quadToRelative(1.73f, 0.15f, 2.9f, 1.43f)
            quadTo(22f, 9.73f, 22f, 11.5f)
            quadToRelative(0f, 1.88f, -1.31f, 3.19f)
            reflectiveQuadTo(17.5f, 16f)
            horizontalLineTo(7.5f)
            close()
            moveToRelative(0f, -2f)
            horizontalLineToRelative(10f)
            quadToRelative(1.05f, 0f, 1.78f, -0.73f)
            reflectiveQuadTo(20f, 11.5f)
            reflectiveQuadTo(19.28f, 9.73f)
            reflectiveQuadTo(17.5f, 9f)
            horizontalLineTo(16f)
            verticalLineTo(8f)
            quadTo(16f, 6.35f, 14.83f, 5.18f)
            reflectiveQuadTo(12f, 4f)
            quadTo(10.8f, 4f, 9.81f, 4.65f)
            quadTo(8.83f, 5.3f, 8.33f, 6.4f)
            lineTo(8.08f, 7f)
            horizontalLineTo(7.45f)
            quadTo(6.03f, 7.05f, 5.01f, 8.06f)
            reflectiveQuadTo(4f, 10.5f)
            quadToRelative(0f, 1.45f, 1.03f, 2.47f)
            reflectiveQuadTo(7.5f, 14f)
            close()
            moveTo(12f, 9f)
            close()
          }
        }
        .build()
    return _weather_hail!!
  }

private var _weather_hail: ImageVector? = null
