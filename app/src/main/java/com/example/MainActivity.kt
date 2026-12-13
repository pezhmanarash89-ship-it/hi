package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.ui.theme.SalamTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SalamTheme {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
          Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
          ) { innerPadding ->
            SalamScreen(modifier = Modifier.padding(innerPadding))
          }
        }
      }
    }
  }
}

@Composable
fun SalamScreen(modifier: Modifier = Modifier) {
  var visible by remember { mutableStateOf(false) }
  var emphasized by remember { mutableStateOf(false) }

  LaunchedEffect(Unit) {
    visible = true
  }

  LaunchedEffect(emphasized) {
    if (emphasized) {
      delay(220)
      emphasized = false
    }
  }

  val cardScale by animateFloatAsState(
    targetValue = if (emphasized) 1.04f else 1f,
    animationSpec = spring(
      dampingRatio = Spring.DampingRatioMediumBouncy,
      stiffness = Spring.StiffnessMediumLow,
    ),
    label = "greetingCardScale",
  )

  val backgroundColor = MaterialTheme.colorScheme.background
  val primaryGlowColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
  val secondaryGlowColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
  val archLineColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
  val accentLineColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.16f)

  val greetingText = stringResource(id = R.string.greeting_salam)
  val greetingAccessibility = stringResource(id = R.string.greeting_accessibility_label)

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(backgroundColor)
      .windowInsetsPadding(WindowInsets.safeDrawing),
    contentAlignment = Alignment.Center,
  ) {
    // Atmospheric gradient glow and subtle pointed-arch geometric frame
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawRect(
        brush = Brush.radialGradient(
          colors = listOf(primaryGlowColor, backgroundColor.copy(alpha = 0f)),
          center = Offset(size.width * 0.25f, size.height * 0.22f),
          radius = size.maxDimension * 0.65f,
        )
      )
      drawRect(
        brush = Brush.radialGradient(
          colors = listOf(secondaryGlowColor, backgroundColor.copy(alpha = 0f)),
          center = Offset(size.width * 0.82f, size.height * 0.78f),
          radius = size.maxDimension * 0.55f,
        )
      )

      val centerX = size.width / 2f
      val centerY = size.height / 2f
      val archHalfWidth = (size.minDimension * 0.36f).coerceAtMost(240.dp.toPx())
      val archTop = centerY - archHalfWidth * 1.38f
      val archShoulderY = centerY - archHalfWidth * 0.52f
      val archBottom = centerY + archHalfWidth * 1.25f

      val archPath = Path().apply {
        moveTo(centerX - archHalfWidth, archBottom)
        lineTo(centerX - archHalfWidth, archShoulderY)
        quadraticTo(
          centerX - archHalfWidth * 0.88f,
          archTop + archHalfWidth * 0.32f,
          centerX,
          archTop,
        )
        quadraticTo(
          centerX + archHalfWidth * 0.88f,
          archTop + archHalfWidth * 0.32f,
          centerX + archHalfWidth,
          archShoulderY,
        )
        lineTo(centerX + archHalfWidth, archBottom)
      }

      drawPath(
        path = archPath,
        color = archLineColor,
        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
      )

      drawCircle(
        color = accentLineColor,
        radius = archHalfWidth * 0.22f,
        center = Offset(centerX, archTop + archHalfWidth * 0.42f),
        style = Stroke(width = 1.5.dp.toPx()),
      )
    }

    AnimatedVisibility(
      visible = visible,
      enter = fadeIn(animationSpec = spring(stiffness = Spring.StiffnessLow)) +
        scaleIn(
          initialScale = 0.92f,
          animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow,
          ),
        ),
    ) {
      Surface(
        modifier = Modifier
          .padding(horizontal = 24.dp)
          .widthIn(max = 420.dp)
          .fillMaxWidth()
          .graphicsLayer {
            scaleX = cardScale
            scaleY = cardScale
          }
          .clip(MaterialTheme.shapes.large)
          .minimumInteractiveComponentSize()
          .clickable { emphasized = true }
          .semantics(mergeDescendants = true) {
            contentDescription = greetingAccessibility
          }
          .testTag("salam_greeting_card"),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f),
        tonalElevation = 4.dp,
        shadowElevation = 8.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.6f)),
      ) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp, vertical = 48.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.Center,
        ) {
          Box(
            modifier = Modifier
              .size(64.dp)
              .clip(CircleShape)
              .background(MaterialTheme.colorScheme.secondaryContainer),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Rounded.WavingHand,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSecondaryContainer,
              modifier = Modifier.size(30.dp),
            )
          }

          Spacer(modifier = Modifier.height(24.dp))

          Text(
            text = greetingText,
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.testTag("salam_greeting_text"),
          )
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun SalamScreenPreview() {
  SalamTheme {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
      SalamScreen()
    }
  }
}
