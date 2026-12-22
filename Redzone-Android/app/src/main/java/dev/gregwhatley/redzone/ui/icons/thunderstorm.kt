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
val thunderstorm: ImageVector
  get() {
    if (_thunderstorm != null) {
      return _thunderstorm!!
    }
    _thunderstorm =
      ImageVector.Builder(
          name = "thunderstorm",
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
            moveTo(8.18f, 23f)
            quadTo(7.93f, 23f, 7.79f, 22.8f)
            reflectiveQuadTo(7.73f, 22.38f)
            lineTo(8.4f, 20.5f)
            horizontalLineTo(6.85f)
            quadToRelative(-0.13f, 0f, -0.2f, -0.1f)
            reflectiveQuadTo(6.63f, 20.18f)
            lineTo(7.58f, 17.5f)
            quadTo(7.65f, 17.27f, 7.84f, 17.14f)
            reflectiveQuadTo(8.28f, 17f)
            horizontalLineTo(9.5f)
            quadToRelative(0.28f, 0f, 0.43f, 0.23f)
            reflectiveQuadTo(9.95f, 17.7f)
            lineTo(9.18f, 19.5f)
            horizontalLineToRelative(1.55f)
            quadToRelative(0.15f, 0f, 0.22f, 0.14f)
            reflectiveQuadTo(10.93f, 19.9f)
            lineTo(8.65f, 22.83f)
            quadToRelative(-0.07f, 0.1f, -0.18f, 0.14f)
            quadTo(8.38f, 23f, 8.18f, 23f)
            close()
            moveToRelative(6.75f, -1f)
            quadToRelative(-0.25f, 0f, -0.39f, -0.2f)
            reflectiveQuadTo(14.48f, 21.38f)
            lineTo(14.95f, 20f)
            horizontalLineToRelative(-1.6f)
            quadToRelative(-0.13f, 0f, -0.2f, -0.1f)
            reflectiveQuadTo(13.13f, 19.68f)
            lineTo(13.9f, 17.5f)
            quadToRelative(0.08f, -0.23f, 0.26f, -0.36f)
            reflectiveQuadTo(14.6f, 17f)
            horizontalLineToRelative(1.2f)
            quadToRelative(0.27f, 0f, 0.44f, 0.23f)
            reflectiveQuadToRelative(0.04f, 0.47f)
            lineTo(15.7f, 19f)
            horizontalLineToRelative(1.53f)
            quadToRelative(0.15f, 0f, 0.21f, 0.14f)
            reflectiveQuadTo(17.4f, 19.4f)
            lineToRelative(-2f, 2.43f)
            quadTo(15.38f, 21.85f, 14.93f, 22f)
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
    return _thunderstorm!!
  }

private var _thunderstorm: ImageVector? = null
