package com.kyant.backdrop.catalog.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.droid.dolphy.LiquidGlassStyle
import com.droid.dolphy.LocalLiquidGlassStyle
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy

/**
 * Real Liquid Glass components built on top of the `io.github.kyant0:backdrop` library,
 * tuned live from [LocalLiquidGlassStyle] (Settings > Interface > Liquid Glass > Advanced).
 *
 * These replace an earlier placeholder of the same name that only drew a flat Material
 * surface; call sites throughout the app were written against this exact API already and
 * are unchanged.
 */

private fun liquidShape(roundnessPercent: Int) =
    RoundedCornerShape(percent = (roundnessPercent / 2).coerceIn(0, 50))

@Composable
fun LiquidButton(
    onClick: () -> Unit,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    tint: Color = MaterialTheme.colorScheme.primary,
    surfaceColor: Color = tint,
    applyDefaultHeight: Boolean = true,
    contentPaddingHorizontal: Dp = 24.dp,
    isInteractive: Boolean = true,
    content: @Composable RowScope.() -> Unit,
) {
    val style = LocalLiquidGlassStyle.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && isInteractive) 0.94f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "liquidButtonScale",
    )

    Row(
        modifier
            .scale(scale)
            .drawBackdrop(
                backdrop = backdrop,
                shape = { liquidShape(style.buttonRoundness) },
                effects = { applyGlassEffects(style, tint = tint) },
                onDrawSurface = {
                    if (tint.isSpecified) {
                        drawRect(tint, blendMode = BlendMode.Hue)
                    }
                    if (surfaceColor.isSpecified) {
                        drawRect(surfaceColor.copy(alpha = surfaceColor.alpha * style.surfaceOpacity))
                    }
                },
            )
            .then(
                if (isInteractive) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = LocalIndication.current,
                        role = Role.Button,
                        onClick = onClick,
                    )
                } else {
                    Modifier
                }
            )
            .then(if (applyDefaultHeight) Modifier.defaultMinSize(minHeight = 56.dp) else Modifier)
            .padding(horizontal = contentPaddingHorizontal, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
        content = content,
    )
}

/** Shared blur + refraction recipe so every glass surface responds to the same settings. */
private fun com.kyant.backdrop.BackdropEffectScope.applyGlassEffects(
    style: LiquidGlassStyle,
    tint: Color = Color.Unspecified,
    refractionScale: Float = 1f,
) {
    vibrancy()
    val blurPx = style.effectiveBlurDp.dp.toPx()
    if (blurPx > 0f) blur(blurPx)
    val heightPx = (style.effectiveRefractionHeightDp * refractionScale).dp.toPx()
    val amountPx = (style.effectiveRefractionStrengthDp * refractionScale).dp.toPx()
    if (heightPx > 0f && amountPx > 0f) {
        lens(heightPx, amountPx, chromaticAberration = style.chromaticDispersion)
    }
}

@Composable
fun LiquidBottomTabs(
    selectedTabIndex: () -> Int,
    onTabSelected: (Int) -> Unit,
    backdrop: Backdrop,
    tabsCount: Int,
    modifier: Modifier = Modifier,
    barHeight: Dp = 64.dp,
    content: @Composable RowScope.() -> Unit,
) {
    val style = LocalLiquidGlassStyle.current
    val accentColor = MaterialTheme.colorScheme.primary
    val count = tabsCount.coerceAtLeast(1)
    val index = selectedTabIndex().coerceIn(0, count - 1)

    BoxWithConstraints(modifier) {
        val tabWidth = maxWidth / count
        val indicatorOffset by animateDpAsState(
            targetValue = tabWidth * index,
            animationSpec = spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow),
            label = "liquidTabIndicator",
        )

        Box(
            Modifier
                .fillMaxWidth()
                .height(barHeight)
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { liquidShape(style.roundness) },
                    effects = { applyGlassEffects(style) },
                    onDrawSurface = {
                        drawRect(Color.Black.copy(alpha = 0.05f * style.surfaceOpacity))
                    },
                )
        ) {
            if (tabWidth > 8.dp) {
                Box(
                    Modifier
                        .padding(4.dp)
                        .size(width = tabWidth - 8.dp, height = barHeight - 8.dp)
                        .offset(x = indicatorOffset)
                        .drawBackdrop(
                            backdrop = backdrop,
                            shape = { RoundedCornerShape(percent = 50) },
                            effects = { applyGlassEffects(style, refractionScale = 0.6f) },
                            onDrawSurface = {
                                drawRect(accentColor.copy(alpha = 0.22f * style.surfaceOpacity))
                            },
                        )
                )
            }
            Row(
                Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
                content = content,
            )
        }
    }
}

@Composable
fun LiquidBottomTab(
    onClick: () -> Unit,
    content: @Composable () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.88f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
        label = "liquidTabScale",
    )
    Box(
        modifier = Modifier
            .fillMaxHeight()
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 14.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}

@Composable
fun LiquidToggle(
    selected: () -> Boolean,
    onSelect: (Boolean) -> Unit,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary,
) {
    val style = LocalLiquidGlassStyle.current
    val checked = selected()
    val thumbOffset by animateDpAsState(
        targetValue = if (checked) 20.dp else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "liquidToggleThumb",
    )

    Box(
        modifier
            .size(width = 44.dp, height = 24.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Switch,
                onClick = { onSelect(!checked) },
            )
            .drawBackdrop(
                backdrop = backdrop,
                shape = { RoundedCornerShape(percent = 50) },
                effects = {
                    vibrancy()
                    val blurPx = style.effectiveBlurDp.dp.toPx()
                    if (blurPx > 0f) blur(blurPx)
                },
                onDrawSurface = {
                    drawRect(
                        if (checked) accentColor.copy(alpha = 0.35f * style.surfaceOpacity)
                        else Color.Black.copy(alpha = 0.08f)
                    )
                },
            )
    ) {
        Box(
            Modifier
                .padding(2.dp)
                .offset(x = thumbOffset)
                .size(20.dp)
                .drawBackdrop(
                    backdrop = backdrop,
                    shape = { RoundedCornerShape(percent = 50) },
                    effects = { applyGlassEffects(style, refractionScale = 0.4f) },
                    onDrawSurface = { drawRect(Color.White.copy(alpha = 0.92f)) },
                )
        )
    }
}

@Composable
fun LiquidSlider(
    value: () -> Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    visibilityThreshold: Float,
    backdrop: Backdrop,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.primary,
) {
    // A fully custom glass-track slider is out of scope (no call site uses this today);
    // keep a real, correctly styled Slider so the component stays a usable drop-in.
    Slider(
        value = value(),
        onValueChange = onValueChange,
        valueRange = valueRange,
        modifier = modifier.fillMaxWidth(),
        colors = SliderDefaults.colors(
            thumbColor = accentColor,
            activeTrackColor = accentColor,
        ),
    )
}
