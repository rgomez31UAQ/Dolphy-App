package com.droid.dolphy

import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.kyant.backdrop.Backdrop

val LocalExpressiveEnabled = staticCompositionLocalOf { false }
val LocalAnimatedBackgroundEnabled = staticCompositionLocalOf { false }


val LocalLiquidGlassEnabled = staticCompositionLocalOf { false }


val LocalLiquidGlassButtons = staticCompositionLocalOf { true }


val LocalLiquidGlassTopBars = staticCompositionLocalOf { true }


val LocalLiquidGlassNav = staticCompositionLocalOf { true }


val LocalLiquidGlassBackdrop = staticCompositionLocalOf<Backdrop?> { null }


val LocalLiquidGlassContentBackdrop = staticCompositionLocalOf<Backdrop?> { null }


/**
 * Every tunable a Liquid Glass surface reads to render itself, driven by the
 * advanced settings in Settings > Interface > Liquid Glass. Percent/0..100 sliders
 * are kept as Int to match the settings UI; everything else is already in the unit
 * the effect needs (dp or a 0f..1f fraction).
 */
@Immutable
data class LiquidGlassStyle(
    /** 0f (smoothest, cheapest) .. 1f (maximum quality): scales blur/refraction/highlight richness. */
    val effectsQuality: Float = 1f,
    /** 0.5f (50%) .. 1.5f (150%): scales the resolution the backdrop is captured/blurred at. */
    val effectsResolution: Float = 1f,
    /** 0..100: general corner roundness for glass panels (sheets, cards, the nav pill). */
    val roundness: Int = 70,
    /** 0..100: corner roundness for buttons/tabs specifically; 100 = a full capsule. */
    val buttonRoundness: Int = 100,
    /** 0..100: overall refraction intensity multiplier applied on top of the height/strength below. */
    val dropletLook: Int = 60,
    /** Backdrop blur radius, in dp, at 100% quality/droplet look. */
    val blurDp: Float = 2f,
    /** Refraction (lens) height, in dp, at 100% quality/droplet look. */
    val refractionHeightDp: Float = 12f,
    /** Refraction (lens) amount, in dp, at 100% quality/droplet look. */
    val refractionStrengthDp: Float = 24f,
    /** 0f..1f: opacity of the tinted glass surface drawn over the refracted backdrop. */
    val surfaceOpacity: Float = 0.75f,
    /** Splits the refraction's color channels slightly, like real dispersed light through glass. */
    val chromaticDispersion: Boolean = false,
) {
    /** Effective blur radius in dp once quality and resolution scaling are applied. */
    val effectiveBlurDp: Float get() = blurDp * effectsQuality * effectsResolution

    /** Effective refraction height in dp once quality, droplet look and resolution scaling are applied. */
    val effectiveRefractionHeightDp: Float
        get() = refractionHeightDp * (dropletLook / 100f) * effectsQuality * effectsResolution

    /** Effective refraction amount in dp once quality, droplet look and resolution scaling are applied. */
    val effectiveRefractionStrengthDp: Float
        get() = refractionStrengthDp * (dropletLook / 100f) * effectsQuality * effectsResolution

    companion object {
        val Default: LiquidGlassStyle = LiquidGlassStyle()
    }
}

val LocalLiquidGlassStyle = staticCompositionLocalOf { LiquidGlassStyle.Default }

/** Backdrop blur ([android.graphics.RenderEffect]) needs Android 12 (API 31) and above. */
fun isLiquidGlassBlurSupported(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S

/** Refraction/lens and the shader-based highlight need Android 13 (API 33, RuntimeShader) and above. */
fun isLiquidGlassRefractionSupported(): Boolean = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU


@Composable
fun isLiquidGlassChrome(): Boolean =
    LocalLiquidGlassEnabled.current && LocalLiquidGlassButtons.current


@Composable
fun isLiquidGlassTopBarChrome(): Boolean =
    LocalLiquidGlassEnabled.current && LocalLiquidGlassTopBars.current


@Composable
fun isLiquidGlassNavChrome(): Boolean =
    LocalLiquidGlassEnabled.current && LocalLiquidGlassNav.current
