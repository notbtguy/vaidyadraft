package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.RoyalIndigo
import com.example.ui.theme.RoyalIndigoDeep
import com.example.ui.theme.VaidyaTheme
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

/**
 * Refined tactile royal button: crisp bevel, subtle brushed highlight, spring depression & haptic tap.
 */
@Composable
fun ChunkyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    lipColor: Color = VaidyaTheme.colors.primaryLip,
    contentColor: Color = Color.White,
    enabled: Boolean = true,
    height: Dp = 52.dp,
    lipDepth: Dp = 3.dp,
    cornerRadius: Dp = 14.dp,
    testTag: String? = null,
    leadingIcon: (@Composable () -> Unit)? = null,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val effectiveContainer = if (enabled) containerColor else MaterialTheme.colorScheme.surfaceVariant
    val effectiveLip = if (enabled) lipColor else VaidyaTheme.colors.cardBorder
    val effectiveContent = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f)

    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) lipDepth else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "button_press_offset",
    )

    val shape = RoundedCornerShape(cornerRadius)
    val baseModifier = if (testTag != null) modifier.testTag(testTag) else modifier

    Box(
        modifier = baseModifier
            .fillMaxWidth()
            .height(height + lipDepth)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    onClick()
                },
            ),
    ) {
        // Subtle bevel shadow base
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(effectiveLip),
        )
        // Top pressable face
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(shape)
                .background(effectiveContainer),
            contentAlignment = Alignment.Center,
        ) {
            if (enabled) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .align(Alignment.TopCenter)
                        .background(
                            Brush.horizontalGradient(
                                listOf(Color.Transparent, Color.White.copy(alpha = 0.35f), Color.Transparent),
                            ),
                        ),
                )
            }
            CompositionLocalProvider(LocalContentColor provides effectiveContent) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 18.dp),
                ) {
                    if (leadingIcon != null) {
                        leadingIcon()
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        text = text,
                        style = MaterialTheme.typography.labelLarge,
                        color = effectiveContent,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.0.sp,
                    )
                }
            }
        }
    }
}

/**
 * Regal ivory/obsidian bordered card with subtle elevation lip and tactile press response.
 */
@Composable
fun ChunkyCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = VaidyaTheme.colors.cardBorder,
    lipColor: Color = borderColor,
    cornerRadius: Dp = 18.dp,
    lipDepth: Dp = 2.dp,
    borderWidth: Dp = 1.dp,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val haptic = LocalHapticFeedback.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && onClick != null) lipDepth else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "card_press_offset",
    )
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onClick()
                        },
                    )
                } else {
                    Modifier
                },
            ),
    ) {
        if (lipDepth > 0.dp) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .padding(top = lipDepth)
                    .clip(shape)
                    .background(lipColor.copy(alpha = 0.72f)),
            )
        }
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = lipDepth)
                .offset(y = pressOffset),
            shape = shape,
            color = containerColor,
            border = BorderStroke(borderWidth, borderColor),
        ) {
            Column(modifier = Modifier.padding(contentPadding), content = content)
        }
    }
}

/**
 * Refined metallic-gradient progress bar with smooth spring transition.
 */
@Composable
fun GlossyProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    height: Dp = 10.dp,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    fillColor: Color = VaidyaTheme.colors.saffron,
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "royal_progress",
    )
    val endHighlight = VaidyaTheme.colors.gold
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(CircleShape)
            .background(trackColor),
    ) {
        if (animatedProgress > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(listOf(fillColor, endHighlight)),
                    ),
            )
        }
    }
}

/**
 * Animated equalizer wave bars used on Marathi audio buttons while speaking.
 */
@Composable
fun AudioWaveBars(
    isPlaying: Boolean,
    color: Color = Color.White,
    modifier: Modifier = Modifier,
) {
    val infinite = rememberInfiniteTransition(label = "audio_wave")
    val bar1 by infinite.animateFloat(
        initialValue = 0.35f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(340, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bar1",
    )
    val bar2 by infinite.animateFloat(
        initialValue = 0.95f,
        targetValue = 0.30f,
        animationSpec = infiniteRepeatable(tween(290, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bar2",
    )
    val bar3 by infinite.animateFloat(
        initialValue = 0.45f,
        targetValue = 0.92f,
        animationSpec = infiniteRepeatable(tween(380, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "bar3",
    )

    Row(
        modifier = modifier.height(16.dp),
        horizontalArrangement = Arrangement.spacedBy(2.5.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        val heights = if (isPlaying) listOf(bar1, bar2, bar3) else listOf(0.42f, 0.85f, 0.58f)
        heights.forEach { frac ->
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .fillMaxHeight(frac)
                    .clip(CircleShape)
                    .background(color),
            )
        }
    }
}

private data class ConfettiPiece(
    val startX: Float,
    val angle: Float,
    val speed: Float,
    val spin: Float,
    val size: Float,
    val colorIndex: Int,
    val isCircle: Boolean,
)

/**
 * Regal gold, saffron, sapphire, and ivory celebratory burst on lesson completion.
 */
@Composable
fun ConfettiOverlay(
    triggerKey: Any,
    modifier: Modifier = Modifier,
) {
    val progress = remember(triggerKey) { Animatable(0f) }
    val palette = listOf(
        VaidyaTheme.colors.gold,
        VaidyaTheme.colors.saffron,
        MaterialTheme.colorScheme.primary,
        VaidyaTheme.colors.sky,
        Color(0xFFF6E8D0),
    )
    val pieces = remember(triggerKey) {
        val rng = Random(triggerKey.hashCode())
        List(48) {
            ConfettiPiece(
                startX = 0.12f + rng.nextFloat() * 0.76f,
                angle = (-PI * 0.85 + rng.nextDouble() * PI * 0.7).toFloat(),
                speed = 0.45f + rng.nextFloat() * 0.72f,
                spin = (rng.nextFloat() - 0.5f) * 720f,
                size = 6f + rng.nextFloat() * 7f,
                colorIndex = rng.nextInt(5),
                isCircle = rng.nextBoolean(),
            )
        }
    }

    LaunchedEffect(triggerKey) {
        progress.snapTo(0f)
        progress.animateTo(1f, animationSpec = tween(1900, easing = LinearEasing))
    }

    if (progress.value < 1f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val t = progress.value
            val alpha = (1f - (t - 0.65f).coerceAtLeast(0f) / 0.35f).coerceIn(0f, 1f)
            pieces.forEach { p ->
                val vx = cos(p.angle) * p.speed * size.width * 0.46f
                val vy = sin(p.angle) * p.speed * size.height * 0.40f
                val gravity = 0.88f * size.height * t * t
                val x = p.startX * size.width + vx * t
                val y = size.height * 0.24f + vy * t + gravity
                val color = palette[p.colorIndex].copy(alpha = alpha)

                rotate(degrees = p.spin * t, pivot = Offset(x, y)) {
                    if (p.isCircle) {
                        drawCircle(color = color, radius = p.size * 0.6f, center = Offset(x, y))
                    } else {
                        drawRoundRect(
                            color = color,
                            topLeft = Offset(x - p.size, y - p.size * 0.38f),
                            size = Size(p.size * 2f, p.size * 0.76f),
                            cornerRadius = CornerRadius(2f, 2f),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Refined small pill label with uppercase editorial tracking.
 */
@Composable
fun VaidyaBadge(
    text: String,
    backgroundColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier,
    borderColor: Color? = null,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .then(
                if (borderColor != null) Modifier.border(0.8.dp, borderColor, RoundedCornerShape(8.dp)) else Modifier,
            )
            .padding(horizontal = 9.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.8.sp,
        )
    }
}

/**
 * Royal animated splash / loading screen showcasing the Vaidya mascot logo with rotating gold filigree halo.
 */
@Composable
fun RoyalSplashScreen(modifier: Modifier = Modifier) {
    val infinite = rememberInfiniteTransition(label = "royal_splash_spin")
    val ringAngle by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(7000, easing = LinearEasing)),
        label = "ring_angle",
    )
    val dotPulse by infinite.animateFloat(
        initialValue = 0.35f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(900, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "dot_pulse",
    )

    val gold = VaidyaTheme.colors.gold
    val saffron = VaidyaTheme.colors.saffron

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(RoyalIndigoDeep, RoyalIndigo, Color(0xFF142744)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(196.dp),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    rotate(ringAngle) {
                        drawCircle(
                            brush = Brush.sweepGradient(
                                listOf(
                                    Color.Transparent,
                                    gold.copy(alpha = 0.65f),
                                    saffron.copy(alpha = 0.55f),
                                    Color.Transparent,
                                ),
                            ),
                            style = Stroke(width = 2.5f),
                        )
                    }
                    drawCircle(
                        color = Color.White.copy(alpha = 0.08f),
                        radius = size.minDimension * 0.44f,
                        style = Stroke(width = 1.2f),
                    )
                }
                VaidyaMascot(
                    mood = MascotMood.HAPPY,
                    size = 148.dp,
                )
            }
            Spacer(Modifier.height(22.dp))
            Text(
                text = "VAIDYA",
                style = MaterialTheme.typography.displayLarge,
                color = Color(0xFFF6EFE2),
                letterSpacing = 6.sp,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "CLINICAL MARATHI ATELIER",
                style = MaterialTheme.typography.labelSmall,
                color = gold.copy(alpha = 0.92f),
                letterSpacing = 2.4.sp,
            )
            Spacer(Modifier.height(32.dp))
            // Minimal royal triple-dot loader
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(3) { idx ->
                    val alpha = if (idx == 1) dotPulse else 1.25f - dotPulse
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(saffron.copy(alpha = alpha.coerceIn(0.25f, 1f))),
                    )
                }
            }
        }
    }
}
