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
val heart_plus: ImageVector
  get() {
    if (_heart_plus != null) {
      return _heart_plus!!
    }
    _heart_plus =
      ImageVector.Builder(
          name = "heart_plus",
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
            moveTo(10.85f, 11.65f)
            close()
            moveTo(1f, 8.48f)
            quadTo(1f, 6.13f, 2.58f, 4.56f)
            reflectiveQuadTo(6.5f, 3f)
            quadTo(7.8f, 3f, 8.98f, 3.55f)
            reflectiveQuadTo(11f, 5.1f)
            quadToRelative(0.85f, -1f, 2.03f, -1.55f)
            reflectiveQuadTo(15.5f, 3f)
            quadToRelative(1.78f, 0f, 3.05f, 0.89f)
            reflectiveQuadToRelative(1.93f, 2.29f)
            quadToRelative(0.18f, 0.38f, 0.02f, 0.76f)
            reflectiveQuadTo(19.98f, 7.5f)
            reflectiveQuadTo(19.21f, 7.52f)
            quadTo(18.83f, 7.38f, 18.65f, 7f)
            quadTo(18.2f, 6f, 17.33f, 5.5f)
            reflectiveQuadTo(15.5f, 5f)
            quadTo(14.35f, 5f, 13.4f, 5.65f)
            reflectiveQuadToRelative(-1.65f, 1.6f)
            quadToRelative(-0.13f, 0.2f, -0.32f, 0.29f)
            quadTo(11.23f, 7.63f, 11f, 7.63f)
            quadToRelative(-0.22f, 0f, -0.42f, -0.1f)
            quadTo(10.38f, 7.43f, 10.25f, 7.25f)
            quadTo(9.55f, 6.3f, 8.6f, 5.65f)
            reflectiveQuadTo(6.5f, 5f)
            quadTo(5.08f, 5f, 4.04f, 5.99f)
            quadTo(3f, 6.97f, 3f, 8.48f)
            quadTo(3f, 9.3f, 3.35f, 10.15f)
            reflectiveQuadTo(4.6f, 12.11f)
            quadToRelative(0.9f, 1.11f, 2.45f, 2.6f)
            reflectiveQuadTo(11f, 18.3f)
            lineToRelative(2.23f, -1.95f)
            quadToRelative(0.3f, -0.28f, 0.7f, -0.25f)
            reflectiveQuadToRelative(0.68f, 0.3f)
            quadToRelative(0.3f, 0.3f, 0.29f, 0.74f)
            reflectiveQuadToRelative(-0.34f, 0.71f)
            lineToRelative(-2.22f, 1.97f)
            quadTo(12.05f, 20.08f, 11.7f, 20.2f)
            reflectiveQuadTo(11f, 20.33f)
            reflectiveQuadTo(10.3f, 20.2f)
            reflectiveQuadTo(9.68f, 19.8f)
            quadTo(8.55f, 18.8f, 7.06f, 17.52f)
            quadTo(5.58f, 16.25f, 4.23f, 14.79f)
            reflectiveQuadTo(1.94f, 11.73f)
            reflectiveQuadTo(1f, 8.48f)
            close()
            moveTo(18f, 14f)
            horizontalLineTo(16f)
            quadToRelative(-0.42f, 0f, -0.71f, -0.29f)
            quadTo(15f, 13.43f, 15f, 13f)
            reflectiveQuadToRelative(0.29f, -0.71f)
            reflectiveQuadTo(16f, 12f)
            horizontalLineToRelative(2f)
            verticalLineTo(10f)
            quadTo(18f, 9.57f, 18.29f, 9.29f)
            reflectiveQuadTo(19f, 9f)
            reflectiveQuadToRelative(0.71f, 0.29f)
            reflectiveQuadTo(20f, 10f)
            verticalLineToRelative(2f)
            horizontalLineToRelative(2f)
            quadToRelative(0.43f, 0f, 0.71f, 0.29f)
            reflectiveQuadTo(23f, 13f)
            reflectiveQuadToRelative(-0.29f, 0.71f)
            reflectiveQuadTo(22f, 14f)
            horizontalLineTo(20f)
            verticalLineToRelative(2f)
            quadToRelative(0f, 0.43f, -0.29f, 0.71f)
            reflectiveQuadTo(19f, 17f)
            reflectiveQuadTo(18.29f, 16.71f)
            quadTo(18f, 16.43f, 18f, 16f)
            verticalLineTo(14f)
            close()
          }
        }
        .build()
    return _heart_plus!!
  }

private var _heart_plus: ImageVector? = null
