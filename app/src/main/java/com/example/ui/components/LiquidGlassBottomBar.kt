package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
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
    indicatorScale: Float = 1.0f
) {
    if (items.isEmpty()) return

    val barHeight = if (iconOnly) 60.dp else 70.dp
    val outerShape = RoundedCornerShape(32.dp)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .height(barHeight)
            .clip(outerShape),
        shape = outerShape,
        color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f),
        border = BorderStroke(
            1.2.dp,
            Brush.verticalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f),
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)
                )
            )
        ),
        shadowElevation = 12.dp
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxWidth().fillMaxHeight().padding(4.dp)
        ) {
            val totalWidth = maxWidth
            val itemCount = items.size
            val tabWidth = totalWidth / itemCount

            // Calculate indicator width and height based on user settings
            val rawIndicatorWidth = when (indicatorSize) {
                "COMPACT" -> (tabWidth * 0.55f * indicatorScale)
                "WIDE" -> (tabWidth * 0.90f * indicatorScale)
                "CIRCLE" -> 44.dp * indicatorScale
                else -> (tabWidth * 0.75f * indicatorScale)
            }
            val indicatorWidth = rawIndicatorWidth.coerceAtMost(tabWidth - 4.dp)

            val indicatorHeight = if (iconOnly) 44.dp else (if (indicatorSize == "CIRCLE") 44.dp else 52.dp)
            val indicatorCorner = if (indicatorSize == "CIRCLE") CircleShape else RoundedCornerShape(22.dp)

            // Animated horizontal position for liquid glass sliding indicator
            val targetOffsetX = (tabWidth * selectedIndex) + ((tabWidth - indicatorWidth) / 2)
            val animatedOffsetX by animateDpAsState(
                targetValue = targetOffsetX,
                animationSpec = spring(
                    stiffness = Spring.StiffnessLow,
                    dampingRatio = Spring.DampingRatioMediumBouncy
                ),
                label = "liquid_glass_indicator_offset"
            )

            // Liquid Glass Selection Background Pill
            Box(
                modifier = Modifier
                    .offset(x = animatedOffsetX, y = (barHeight - 8.dp - indicatorHeight) / 2)
                    .width(indicatorWidth)
                    .height(indicatorHeight)
                    .clip(indicatorCorner)
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.90f),
                                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.70f)
                            )
                        )
                    )
                    .background(
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                    )
            )

            // Tabs Row
            Row(
                modifier = Modifier.fillMaxWidth().fillMaxHeight(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->
                    val isSelected = selectedIndex == index
                    val interactionSource = remember { MutableInteractionSource() }

                    val iconScale by animateFloatAsState(
                        targetValue = if (isSelected) 1.18f else 1.0f,
                        animationSpec = spring(stiffness = Spring.StiffnessMedium, dampingRatio = Spring.DampingRatioMediumBouncy),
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
                            ) { onTabSelected(index) }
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

                            if (!iconOnly) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = item.title,
                                    fontSize = 10.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
