package com.example.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DisplayPanel(
    expression: String,
    previewResult: String,
    isDegreeMode: Boolean,
    memoryValue: Double,
    onToggleDegree: () -> Unit,
    modifier: Modifier = Modifier,
    displayFontSize: String = "NORMAL",
    displayAlign: String = "RIGHT",
    showLivePreview: Boolean = true,
    customHeightDp: Int = 135,
    customWidthPaddingDp: Int = 12,
    customCornerRadiusDp: Int = 28,
    customMainFontSizeSp: Int = 34,
    customPreviewFontSizeSp: Int = 24,
    lockKeypadHeight: Boolean = true
) {
    val scrollState = rememberScrollState()
    val clipboardManager = LocalClipboardManager.current
    val context = LocalContext.current

    val mainTextSize = if (customMainFontSizeSp > 0) {
        customMainFontSizeSp.sp
    } else {
        when (displayFontSize) {
            "LARGE" -> 40.sp
            "XLARGE" -> 48.sp
            else -> 32.sp
        }
    }

    val previewTextSize = if (customPreviewFontSizeSp > 0) {
        customPreviewFontSizeSp.sp
    } else {
        when (displayFontSize) {
            "LARGE" -> 28.sp
            "XLARGE" -> 32.sp
            else -> 24.sp
        }
    }

    val textAlignment = if (displayAlign == "LEFT") TextAlign.Start else TextAlign.End

    LaunchedEffect(expression) {
        if (scrollState.maxValue > 0) {
            scrollState.scrollTo(scrollState.maxValue)
        }
    }

    val cardHeightModifier = if (lockKeypadHeight) {
        Modifier.height(customHeightDp.dp)
    } else {
        Modifier.heightIn(min = customHeightDp.dp)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(cardHeightModifier)
            .padding(horizontal = customWidthPaddingDp.dp, vertical = 6.dp)
            .testTag("display_panel_card"),
        shape = RoundedCornerShape(customCornerRadiusDp.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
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
                        onClick = onToggleDegree,
                        label = { Text(if (isDegreeMode) "DEG" else "RAD") },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            labelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier.testTag("deg_rad_chip")
                    )

                    if (memoryValue != 0.0) {
                        AssistChip(
                            onClick = { },
                            label = { Text("M = $memoryValue") },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                labelColor = MaterialTheme.colorScheme.onTertiaryContainer
                            ),
                            modifier = Modifier.testTag("memory_chip")
                        )
                    }
                }
            }

            // Expression Display
            Text(
                text = if (expression.isBlank()) "0" else expression,
                fontSize = mainTextSize,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = textAlignment,
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(scrollState)
                    .testTag("expression_text")
            )

            // Result Preview (Tap to copy)
            if (showLivePreview) {
                val displayResult = if (previewResult == expression) "" else previewResult
                Text(
                    text = displayResult,
                    fontSize = previewTextSize,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = textAlignment,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(enabled = displayResult.isNotBlank()) {
                            clipboardManager.setText(AnnotatedString(displayResult))
                            Toast.makeText(context, "Copied result: $displayResult", Toast.LENGTH_SHORT).show()
                        }
                        .testTag("preview_result_text")
                )
            }
        }
    }
}
