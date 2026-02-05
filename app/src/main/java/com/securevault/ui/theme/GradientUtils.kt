package com.securevault.ui.theme

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

object GradientColors {
    // Primary gradients
    val PrimaryGradient = listOf(
        Color(0xFF667eea),
        Color(0xFF764ba2)
    )
    
    val SecondaryGradient = listOf(
        Color(0xFFf093fb),
        Color(0xFFf5576c)
    )
    
    val SuccessGradient = listOf(
        Color(0xFF11998e),
        Color(0xFF38ef7d)
    )
    
    val WarningGradient = listOf(
        Color(0xFFf2994a),
        Color(0xFFf2c94c)
    )
    
    val DangerGradient = listOf(
        Color(0xFFee0979),
        Color(0xFFff6a00)
    )
    
    val CoolBlueGradient = listOf(
        Color(0xFF2196F3),
        Color(0xFF21CBF3)
    )
    
    val PurpleGradient = listOf(
        Color(0xFF8E2DE2),
        Color(0xFF4A00E0)
    )
    
    val OceanGradient = listOf(
        Color(0xFF2E3192),
        Color(0xFF1BFFFF)
    )
    
    val SunsetGradient = listOf(
        Color(0xFFFF512F),
        Color(0xFFDD2476)
    )
    
    val CardGradients = listOf(
        listOf(Color(0xFF667eea), Color(0xFF764ba2)),
        listOf(Color(0xFF2193b0), Color(0xFF6dd5ed)),
        listOf(Color(0xFFee0979), Color(0xFFff6a00)),
        listOf(Color(0xFF56ab2f), Color(0xFFa8e063)),
        listOf(Color(0xFFf953c6), Color(0xFFb91d73))
    )
}

fun getGradientBrush(colors: List<Color>, isHorizontal: Boolean = false): Brush {
    return if (isHorizontal) {
        Brush.horizontalGradient(colors)
    } else {
        Brush.verticalGradient(colors)
    }
}

fun getAngledGradientBrush(colors: List<Color>): Brush {
    return Brush.linearGradient(
        colors = colors,
        start = Offset(0f, 0f),
        end = Offset(1000f, 1000f)
    )
}

fun getRadialGradientBrush(colors: List<Color>): Brush {
    return Brush.radialGradient(colors)
}
