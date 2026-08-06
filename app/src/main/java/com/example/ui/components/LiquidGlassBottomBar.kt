package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class NavigationTabItem(
    val title: String,
    val icon: ImageVector,
    val tag: String
)

@Composable
fun LiquidGlassBottomBar(
    items: List<NavigationTabItem>,
    selectedIndex: Int,
    onTabSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    iconOnly: Boolean = false,
    indicatorSize: String = "STANDARD",
    indicatorScale: Float = 1.0f,
    navBarStyle: String = "LIQUID_GLASS",
    blurOpacity: Float = 0.85f,
    animSpeed: String = "BOUNCY"
) {
    if (items.isEmpty()) return

    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current

    val barHeight = when {
        iconOnly -> 58.dp
        navBarStyle == "MINIMAL_BUBBLE" -> 64.dp
        else -> 70.dp
    }

    val outerShape = when (navBarStyle) {
        "MINIMAL_BUBBLE" -> CircleShape
        "M3_EXPRESSIVE_DOCK" -> RoundedCornerShape(24.dp)
        "M3_STANDARD" -> RoundedCornerShape(16.dp)
        else -> RoundedCornerShape(32.dp) // LIQUID_GLASS
    }

    val springSpec = when (animSpeed) {
        "SMOOTH" -> spring<Float>(stiffness = Spring.StiffnessLow, dampingRatio = Spring.DampingRatioNoBouncy)
        "FAST" -> spring<Float>(stiffness = Spring.StiffnessMedium, dampingRatio = Spring.DampingRatioNoBouncy)
        "SNAPPY" -> spring<Float>(stiffness = Spring.StiffnessHigh, dampingRatio = Spring.DampingRatioLowBouncy)
        else -> spring<Float>(stiffness = Spring.StiffnessLow, dampingRatio = Spring.DampingRatioMediumBouncy) // BOUNCY
    }

    val containerAlpha = blurOpacity.coerceIn(0.2f, 1.0f)

    val blurModifier = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
        Modifier.graphicsLayer {
            renderEffect = android.graphics.RenderEffect.createBlurEffect(
                25f,
                25f,
                android.graphics.Shader.TileMode.CLAMP
            ).asComposeRenderEffect()
        }
    } else {
        Modifier
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = if (navBarStyle == "MINIMAL_BUBBLE") 20.dp else 12.dp, vertical = 6.dp)
            .height(barHeight)
            .clip(outerShape),
        shape = outerShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = containerAlpha.coerceIn(0.65f, 0.92f)),
        border = BorderStroke(
            1.2.dp,
            Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.42f),
                    Color.White.copy(alpha = 0.08f)
                )
            )
        ),
        shadowElevation = 8.dp
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(4.dp)
        ) {
            val totalWidth = maxWidth
            val itemCount = items.size
            val tabWidth = totalWidth / itemCount

            // Indicator dimensions calculation
            val rawIndicatorWidth = when (indicatorSize) {
                "COMPACT" -> (tabWidth * 0.52f * indicatorScale)
                "WIDE" -> (tabWidth * 0.92f * indicatorScale)
                "CIRCLE" -> 44.dp * indicatorScale
                else -> (tabWidth * 0.76f * indicatorScale)
            }
            val indicatorWidth = rawIndicatorWidth.coerceAtMost(tabWidth - 4.dp)
            val indicatorHeight = if (iconOnly) 42.dp else (if (indicatorSize == "CIRCLE") 44.dp else 52.dp)
            val indicatorCorner = if (indicatorSize == "CIRCLE") CircleShape else RoundedCornerShape(22.dp)

            val indicatorWidthPx = with(density) { indicatorWidth.toPx() }
            val tabWidthPx = with(density) { tabWidth.toPx() }

            // Target X position in Px for smooth GPU translationX
            val targetOffsetPx = (tabWidthPx * selectedIndex) + ((tabWidthPx - indicatorWidthPx) / 2f)

            val animatedOffsetPx by animateFloatAsState(
                targetValue = targetOffsetPx,
                animationSpec = springSpec,
                label = "nav_indicator_offset_px"
            )

            // GPU-Accelerated Hardware Layer Sliding Indicator (Zero Recomposition Lag)
            Box(
                modifier = Modifier
                    .width(indicatorWidth)
                    .height(indicatorHeight)
                    .align(Alignment.CenterStart)
                    .graphicsLayer {
                        translationX = animatedOffsetPx
                    }
                    .clip(indicatorCorner)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.92f),
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.75f)
                            )
                        )
                    )
            )

            // Tabs Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->
                    val isSelected = selectedIndex == index
                    val interactionSource = remember { MutableInteractionSource() }

                    val iconScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.18f else 1.0f,
                        animationSpec = spring(
                            stiffness = Spring.StiffnessMedium,
                            dampingRatio = Spring.DampingRatioMediumBouncy
                        ),
                        label = "tab_icon_scale"
                    )

                    Box(
                        modifier = Modifier
                            .width(tabWidth)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(20.dp))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null
                            ) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onTabSelected(index)
                            }
                            .testTag(item.tag),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                modifier = Modifier.scale(iconScale),
                                tint = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (!iconOnly && navBarStyle != "MINIMAL_BUBBLE") {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.title,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else if (isSelected && navBarStyle == "MINIMAL_BUBBLE") {
                                Spacer(modifier = Modifier.height(3.dp))
                                Box(
                                    modifier = Modifier
                                        .size(4.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
