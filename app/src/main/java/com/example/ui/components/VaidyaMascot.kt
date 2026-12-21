package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.VaidyaTheme

enum class MascotMood {
    HAPPY,
    THINKING,
    CELEBRATING,
    ENCOURAGING,
    LISTENING,
}

/**
 * Displays the user's official Vaidya pheta-doctor mascot logo (R.drawable.vaidya_mascot)
 * with refined breathing/float motion, subtle celebratory tilt, and optional royal emblem halo.
 */
@Composable
fun VaidyaMascot(
    mood: MascotMood = MascotMood.HAPPY,
    size: Dp = 88.dp,
    showHalo: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val infinite = rememberInfiniteTransition(label = "vaidya_logo_motion")
    val floatY by infinite.animateFloat(
        initialValue = -2.0f,
        targetValue = 2.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == MascotMood.CELEBRATING) 600 else 1900,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "float_y",
    )
    val tilt by infinite.animateFloat(
        initialValue = when (mood) {
            MascotMood.CELEBRATING -> -5.5f
            MascotMood.THINKING -> -3f
            MascotMood.LISTENING -> 2.5f
            else -> -1.5f
        },
        targetValue = when (mood) {
            MascotMood.CELEBRATING -> 5.5f
            MascotMood.THINKING -> 1f
            MascotMood.LISTENING -> -1.5f
            else -> 1.5f
        },
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == MascotMood.CELEBRATING) 480 else 2400,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "tilt",
    )
    val scalePulse by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = if (mood == MascotMood.CELEBRATING) 1.055f else 1.018f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = if (mood == MascotMood.CELEBRATING) 480 else 2200,
                easing = FastOutSlowInEasing,
            ),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scale_pulse",
    )

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        if (showHalo) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                VaidyaTheme.colors.saffron.copy(alpha = 0.22f),
                                VaidyaTheme.colors.sky.copy(alpha = 0.08f),
                                Color.Transparent,
                            ),
                        ),
                    )
                    .border(
                        width = 1.dp,
                        brush = Brush.linearGradient(
                            listOf(
                                VaidyaTheme.colors.gold.copy(alpha = 0.45f),
                                VaidyaTheme.colors.saffron.copy(alpha = 0.25f),
                                Color.Transparent,
                            ),
                        ),
                        shape = CircleShape,
                    ),
            )
        }

        // Ground shadow disc
        Box(
            modifier = Modifier
                .size(width = size * 0.46f, height = size * 0.06f)
                .align(Alignment.BottomCenter)
                .offset(y = (-size * 0.03f))
                .clip(CircleShape)
                .background(Color.Black.copy(alpha = 0.14f)),
        )

        Image(
            painter = painterResource(id = R.drawable.vaidya_mascot),
            contentDescription = "Vaidya mascot logo",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxSize()
                .padding(if (showHalo) size * 0.08f else 0.dp)
                .graphicsLayer {
                    translationY = floatY * (size.toPx() / 90f)
                    rotationZ = tilt
                    scaleX = scalePulse
                    scaleY = scalePulse
                },
        )
    }
}
