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
val location_off: ImageVector
  get() {
    if (_location_off != null) {
      return _location_off!!
    }
    _location_off =
      ImageVector.Builder(
          name = "location_off",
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
            moveTo(11.3f, 21.2f)
            quadTo(10.95f, 21.08f, 10.68f, 20.83f)
            quadTo(9.05f, 19.33f, 7.8f, 17.9f)
            quadTo(6.55f, 16.48f, 5.71f, 15.14f)
            reflectiveQuadTo(4.44f, 12.56f)
            reflectiveQuadTo(4f, 10.2f)
            quadTo(4f, 9.4f, 4.13f, 8.67f)
            reflectiveQuadTo(4.48f, 7.3f)
            lineTo(1.38f, 4.2f)
            quadTo(1.08f, 3.9f, 1.08f, 3.49f)
            reflectiveQuadTo(1.38f, 2.77f)
            reflectiveQuadTo(2.09f, 2.47f)
            reflectiveQuadTo(2.8f, 2.77f)
            lineToRelative(18.4f, 18.4f)
            quadToRelative(0.3f, 0.3f, 0.3f, 0.71f)
            reflectiveQuadTo(21.2f, 22.6f)
            reflectiveQuadToRelative(-0.71f, 0.3f)
            reflectiveQuadTo(19.78f, 22.6f)
            lineToRelative(-4.1f, -4.1f)
            quadToRelative(-0.63f, 0.65f, -1.25f, 1.29f)
            reflectiveQuadToRelative(-1.1f, 1.04f)
            quadTo(13.05f, 21.08f, 12.7f, 21.2f)
            reflectiveQuadTo(12f, 21.33f)
            reflectiveQuadTo(11.3f, 21.2f)
            close()
            moveTo(12f, 2f)
            quadToRelative(3.18f, 0f, 5.59f, 2.22f)
            reflectiveQuadTo(20f, 10.2f)
            quadToRelative(0f, 0.88f, -0.25f, 1.81f)
            reflectiveQuadTo(19f, 13.95f)
            quadToRelative(-0.27f, 0.55f, -0.89f, 0.61f)
            reflectiveQuadTo(17.08f, 14.2f)
            lineToRelative(-3.3f, -3.3f)
            quadToRelative(0.13f, -0.2f, 0.18f, -0.42f)
            reflectiveQuadTo(14f, 10f)
            quadTo(14f, 9.57f, 13.85f, 9.21f)
            reflectiveQuadTo(13.43f, 8.57f)
            reflectiveQuadTo(12.79f, 8.15f)
            reflectiveQuadTo(12f, 8f)
            quadTo(11.75f, 8f, 11.53f, 8.05f)
            reflectiveQuadTo(11.1f, 8.23f)
            lineTo(7.88f, 5f)
            quadTo(7.43f, 4.55f, 7.49f, 3.94f)
            quadTo(7.55f, 3.32f, 8.08f, 3f)
            quadTo(8.95f, 2.5f, 9.95f, 2.25f)
            reflectiveQuadTo(12f, 2f)
            close()
          }
        }
        .build()
    return _location_off!!
  }

private var _location_off: ImageVector? = null
