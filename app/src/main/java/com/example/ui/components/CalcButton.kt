package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class CalcButtonType {
    NUMBER,
    OPERATOR,
    SCIENTIFIC,
    ACTION,
    EQUALS
}

@Composable
fun CalcButton(
    text: String,
    type: CalcButtonType,
    modifier: Modifier = Modifier,
    isCompact: Boolean = false,
    btnShape: String = "ROUNDED",
    testTag: String = "calc_btn_$text",
    customCornerRadiusDp: Int? = null,
    customFontSizeSp: Int? = null,
    onClick: () -> Unit
) {
    val haptic = LocalHapticFeedback.current

    val containerColor = when (type) {
        CalcButtonType.NUMBER -> MaterialTheme.colorScheme.surfaceContainerHigh
        CalcButtonType.OPERATOR -> MaterialTheme.colorScheme.secondaryContainer
        CalcButtonType.SCIENTIFIC -> MaterialTheme.colorScheme.tertiaryContainer
        CalcButtonType.ACTION -> MaterialTheme.colorScheme.errorContainer
        CalcButtonType.EQUALS -> MaterialTheme.colorScheme.primary
    }

    val contentColor = when (type) {
        CalcButtonType.NUMBER -> MaterialTheme.colorScheme.onSurface
        CalcButtonType.OPERATOR -> MaterialTheme.colorScheme.onSecondaryContainer
        CalcButtonType.SCIENTIFIC -> MaterialTheme.colorScheme.onTertiaryContainer
        CalcButtonType.ACTION -> MaterialTheme.colorScheme.onErrorContainer
        CalcButtonType.EQUALS -> MaterialTheme.colorScheme.onPrimary
    }

    val cornerRadius = if (customCornerRadiusDp != null && customCornerRadiusDp >= 0) {
        customCornerRadiusDp.dp
    } else {
        when (btnShape) {
            "EXTRA_ROUNDED" -> if (isCompact) 18.dp else 28.dp
            "SQUARE" -> 6.dp
            "PILL" -> 50.dp
            else -> if (isCompact) 12.dp else 20.dp
        }
    }
    val fontSize = if (customFontSizeSp != null && customFontSizeSp > 0) {
        customFontSizeSp.sp
    } else if (isCompact) {
        if (text.length > 3) 13.sp else 17.sp
    } else {
        if (text.length > 3) 15.sp else 20.sp
    }

    Button(
        onClick = {
            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            onClick()
        },
        modifier = modifier
            .fillMaxSize()
            .testTag(testTag),
        shape = RoundedCornerShape(cornerRadius),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f)),
        contentPadding = PaddingValues(0.dp)
    ) {
        Text(
            text = text,
            fontSize = fontSize,
            fontWeight = if (type == CalcButtonType.EQUALS || type == CalcButtonType.ACTION) FontWeight.Bold else FontWeight.Medium
        )
    }
}
