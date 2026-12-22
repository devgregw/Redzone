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
val single_arrow: ImageVector
  get() {
    if (_single_arrow != null) {
      return _single_arrow!!
    }
    _single_arrow =
      ImageVector.Builder(
          name = "single_arrow",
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
            moveTo(12.78f, 12f)
            lineTo(8.9f, 6.57f)
            quadTo(8.55f, 6.07f, 8.81f, 5.54f)
            quadTo(9.08f, 5f, 9.7f, 5f)
            quadToRelative(0.25f, 0f, 0.47f, 0.11f)
            quadToRelative(0.22f, 0.11f, 0.35f, 0.31f)
            lineTo(15.23f, 12f)
            lineToRelative(-4.7f, 6.57f)
            quadToRelative(-0.13f, 0.2f, -0.35f, 0.31f)
            reflectiveQuadTo(9.7f, 19f)
            quadTo(9.1f, 19f, 8.83f, 18.46f)
            quadTo(8.55f, 17.93f, 8.9f, 17.43f)
            lineTo(12.78f, 12f)
            close()
          }
        }
        .build()
    return _single_arrow!!
  }

private var _single_arrow: ImageVector? = null
