package com.example.ui.components

import android.widget.Toast
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.CalculatorTheme

@Composable
fun DisplayPanel(
    expression: String,
    previewResult: String,
    isDegreeMode: Boolean,
    memoryValue: Double,
    onToggleDegree: () -> Unit,
    showLivePreview: Boolean = true,
    displayFontSize: String = "NORMAL",
    displayAlign: String = "RIGHT",
    customHeightDp: Int = 135,
    customWidthPaddingDp: Int = 12,
    customCornerRadiusDp: Int = 28,
    customMainFontSizeSp: Int = 34,
    customPreviewFontSizeSp: Int = 24,
    lockKeypadHeight: Boolean = true,
    modifier: Modifier = Modifier
) {
    val activeTheme = CalculatorTheme.current
    val scrollState = rememberScrollState()
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    val mainTextSize = if (customMainFontSizeSp > 0) {
        customMainFontSizeSp.sp
    } else {
        when (displayFontSize) {
            "SMALL" -> 28.sp
            "LARGE" -> 42.sp
            else -> 34.sp
        }
    }

    val previewTextSize = if (customPreviewFontSizeSp > 0) {
        customPreviewFontSizeSp.sp
    } else {
        when (displayFontSize) {
            "SMALL" -> 18.sp
            "LARGE" -> 28.sp
            else -> 24.sp
        }
    }

    val textAlignment = when (displayAlign) {
        "LEFT" -> TextAlign.Left
        "CENTER" -> TextAlign.Center
        else -> TextAlign.Right
    }

    val shapeRadius = if (customCornerRadiusDp > 0) {
        customCornerRadiusDp.dp
    } else {
        activeTheme.displayCornerRadiusDp.dp
    }

    // Card background brush & border adaptiveness
    val cardBackground = if (activeTheme.hasRetroGlow) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0xFF0D2115),
                Color(0xFF07140C)
            )
        )
    } else if (activeTheme.hasGlassmorphism) {
        Brush.verticalGradient(
            colors = listOf(
                Color(0x2EFFFFFF),
                Color(0x12FFFFFF)
            )
        )
    } else {
        Brush.verticalGradient(
            colors = listOf(
                MaterialTheme.colorScheme.surfaceContainerHighest,
                MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f)
            )
        )
    }

    val borderStroke = when {
        activeTheme.hasRetroGlow -> BorderStroke(1.5.dp, Color(0xFF39FF14).copy(alpha = 0.4f))
        activeTheme.hasGlassmorphism -> BorderStroke(1.2.dp, Color.White.copy(alpha = 0.35f))
        else -> BorderStroke(
            1.2.dp,
            Brush.verticalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                    MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f)
                )
            )
        )
    }

    val mainTextColor = if (activeTheme.hasRetroGlow) {
        Color(0xFF39FF14) // Digital Green Phosphor
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    val resultTextColor = if (activeTheme.hasRetroGlow) {
        Color(0xFFFF9900) // 80s Amber
    } else {
        MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = customWidthPaddingDp.dp)
            .heightIn(min = customHeightDp.dp)
            .testTag("display_panel_card"),
        shape = RoundedCornerShape(shapeRadius),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        border = borderStroke,
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(brush = cardBackground)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Status bar row (RAD/DEG, Memory indicator)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AssistChip(
                            onClick = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleDegree()
                            },
                            label = {
                                Text(
                                    text = if (isDegreeMode) "DEG" else "RAD",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Functions,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                labelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)),
                            modifier = Modifier.testTag("deg_rad_chip")
                        )

                        if (memoryValue != 0.0) {
                            AssistChip(
                                onClick = { },
                                label = {
                                    Text(
                                        text = "M = $memoryValue",
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 11.sp
                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                    labelColor = MaterialTheme.colorScheme.onTertiaryContainer
                                ),
                                border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.3f)),
                                modifier = Modifier.testTag("memory_chip")
                            )
                        }
                    }
                }

                // Expression Display with M3 AnimatedContent Transition
                val targetExpression = if (expression.isBlank()) "0" else expression
                AnimatedContent(
                    targetState = targetExpression,
                    transitionSpec = {
                        (slideInVertically { height -> height / 2 } + fadeIn()) togetherWith
                                (slideOutVertically { height -> -height / 2 } + fadeOut())
                    },
                    label = "expression_animation"
                ) { animatedExpr ->
                    Text(
                        text = animatedExpr,
                        fontSize = mainTextSize,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace,
                        color = mainTextColor,
                        textAlign = textAlignment,
                        maxLines = 1,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(scrollState)
                            .testTag("expression_text")
                    )
                }

                // Result Preview (Tap to copy) with AnimatedContent Transition
                if (showLivePreview) {
                    val displayResult = if (previewResult == expression) "" else previewResult
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = displayResult.isNotBlank()) {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                clipboardManager.setText(AnnotatedString(displayResult))
                                Toast.makeText(context, "Copied result: $displayResult", Toast.LENGTH_SHORT).show()
                            },
                        horizontalArrangement = if (displayAlign == "LEFT") Arrangement.Start else Arrangement.End,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (displayResult.isNotBlank()) {
                            Icon(
                                imageVector = Icons.Default.ContentCopy,
                                contentDescription = "Copy result",
                                tint = resultTextColor.copy(alpha = 0.7f),
                                modifier = Modifier.padding(end = 4.dp)
                            )
                        }
                        AnimatedContent(
                            targetState = displayResult,
                            transitionSpec = {
                                (slideInVertically { height -> height / 2 } + fadeIn()) togetherWith
                                        (slideOutVertically { height -> -height / 2 } + fadeOut())
                            },
                            label = "preview_result_animation"
                        ) { animatedResult ->
                            Text(
                                text = animatedResult,
                                fontSize = previewTextSize,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                color = resultTextColor,
                                textAlign = textAlignment,
                                modifier = Modifier.testTag("preview_result_text")
                            )
                        }
                    }
                }
            }
        }
    }
}
