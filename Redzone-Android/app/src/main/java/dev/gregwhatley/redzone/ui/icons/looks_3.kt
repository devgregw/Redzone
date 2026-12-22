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
val looks_3: ImageVector
  get() {
    if (_looks_3 != null) {
      return _looks_3!!
    }
    _looks_3 =
      ImageVector.Builder(
          name = "looks_3",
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
            moveTo(13f, 17f)
            quadToRelative(0.83f, 0f, 1.41f, -0.59f)
            reflectiveQuadTo(15f, 15f)
            verticalLineTo(13.5f)
            quadToRelative(0f, -0.65f, -0.42f, -1.08f)
            reflectiveQuadTo(13.5f, 12f)
            quadToRelative(0.65f, 0f, 1.08f, -0.43f)
            reflectiveQuadTo(15f, 10.5f)
            verticalLineTo(9f)
            quadTo(15f, 8.17f, 14.41f, 7.59f)
            reflectiveQuadTo(13f, 7f)
            horizontalLineTo(10f)
            quadTo(9.58f, 7f, 9.29f, 7.29f)
            reflectiveQuadTo(9f, 8f)
            quadTo(9f, 8.42f, 9.29f, 8.71f)
            quadTo(9.58f, 9f, 10f, 9f)
            horizontalLineToRelative(3f)
            verticalLineToRelative(2f)
            horizontalLineTo(12f)
            quadToRelative(-0.42f, 0f, -0.71f, 0.29f)
            reflectiveQuadTo(11f, 12f)
            reflectiveQuadToRelative(0.29f, 0.71f)
            reflectiveQuadTo(12f, 13f)
            horizontalLineToRelative(1f)
            verticalLineToRelative(2f)
            horizontalLineTo(10f)
            quadTo(9.58f, 15f, 9.29f, 15.29f)
            reflectiveQuadTo(9f, 16f)
            reflectiveQuadToRelative(0.29f, 0.71f)
            quadTo(9.58f, 17f, 10f, 17f)
            horizontalLineToRelative(3f)
            close()
            moveTo(5f, 21f)
            quadTo(4.18f, 21f, 3.59f, 20.41f)
            reflectiveQuadTo(3f, 19f)
            verticalLineTo(5f)
            quadTo(3f, 4.17f, 3.59f, 3.59f)
            reflectiveQuadTo(5f, 3f)
            horizontalLineTo(19f)
            quadToRelative(0.83f, 0f, 1.41f, 0.59f)
            reflectiveQuadTo(21f, 5f)
            verticalLineTo(19f)
            quadToRelative(0f, 0.82f, -0.59f, 1.41f)
            reflectiveQuadTo(19f, 21f)
            horizontalLineTo(5f)
            close()
            moveTo(5f, 19f)
            horizontalLineTo(19f)
            verticalLineTo(5f)
            horizontalLineTo(5f)
            verticalLineTo(19f)
            close()
            moveTo(5f, 5f)
            verticalLineTo(19f)
            verticalLineTo(5f)
            close()
          }
        }
        .build()
    return _looks_3!!
  }

private var _looks_3: ImageVector? = null
