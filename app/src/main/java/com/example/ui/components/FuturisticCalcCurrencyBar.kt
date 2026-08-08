package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.currency.CurrencyInfo
import com.example.data.currency.CurrencyRepository
import com.example.data.currency.ExchangeRatesState
import com.example.data.currency.defaultCurrencies
import com.example.ui.screens.CurrencyPickerDialog
import com.example.util.MathEvaluator

@Composable
fun FuturisticCalcCurrencyBar(
    expression: String,
    previewResult: String,
    fromCurrency: CurrencyInfo,
    toCurrency: CurrencyInfo,
    exchangeState: ExchangeRatesState,
    decimals: Int = 2,
    onSelectFromCurrency: (CurrencyInfo) -> Unit,
    onSelectToCurrency: (CurrencyInfo) -> Unit,
    onSwapCurrencies: () -> Unit,
    onInsertValueToCalc: (String) -> Unit,
    onOpenThemeStudio: () -> Unit,
    onOpenGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showFromPicker by remember { mutableStateOf(false) }
    var showToPicker by remember { mutableStateOf(false) }

    // Parse active value from preview result or expression
    val numericValue = remember(previewResult, expression) {
        val target = if (previewResult.isNotBlank() && previewResult != "Error" && previewResult != "...") {
            previewResult.replace(",", "")
        } else {
            expression.replace(",", "")
        }
        target.toDoubleOrNull() ?: 1.0
    }

    val convertedVal = remember(numericValue, fromCurrency, toCurrency, exchangeState.rates) {
        CurrencyRepository.convertCurrency(numericValue, fromCurrency.code, toCurrency.code, exchangeState.rates)
    }

    val formattedConverted = remember(convertedVal, decimals) {
        if (decimals == -1) {
            MathEvaluator.formatNumber(convertedVal)
        } else if (decimals == 0) {
            String.format(java.util.Locale.US, "%.0f", convertedVal)
        } else {
            String.format(java.util.Locale.US, "%.${decimals}f", convertedVal)
        }
    }

    // Glassmorphic futuristic bar container
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("futuristic_currency_bar"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.88f)
        ),
        border = BorderStroke(
            1.dp,
            Brush.horizontalGradient(
                colors = listOf(
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f),
                    MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)
                )
            )
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left: Live Currency Selector Pills
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // From Currency Chip
                Surface(
                    onClick = { showFromPicker = true },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.85f),
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                    modifier = Modifier.testTag("currency_from_chip")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(text = fromCurrency.flag, fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = fromCurrency.code,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                // Swap Button
                IconButton(
                    onClick = onSwapCurrencies,
                    modifier = Modifier
                        .size(28.dp)
                        .testTag("currency_swap_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.SwapHoriz,
                        contentDescription = "Swap Currencies",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                // To Currency Chip
                Surface(
                    onClick = { showToPicker = true },
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.85f),
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)),
                    modifier = Modifier.testTag("currency_to_chip")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(text = toCurrency.flag, fontSize = 13.sp)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = toCurrency.code,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            // Middle: Live Converted Rate Pill (Tap to insert into Calculator)
            Surface(
                onClick = { onInsertValueToCalc(formattedConverted) },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.9f),
                border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f)),
                modifier = Modifier
                    .weight(1f, fill = false)
                    .padding(horizontal = 6.dp)
                    .testTag("currency_converted_result_pill")
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    // Pulsing Live Dot
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF00E676))
                    )
                    Spacer(modifier = Modifier.width(6.dp))

                    AnimatedContent(
                        targetState = "$formattedConverted ${toCurrency.code}",
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "converted_curr_anim"
                    ) { text ->
                        Text(
                            text = text,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Monospace,
                            color = MaterialTheme.colorScheme.primary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Right: Toolbar Actions (Theme Studio + Calculation Guide)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                IconButton(
                    onClick = onOpenGuide,
                    modifier = Modifier
                        .size(32.dp)
                        .testTag("calc_guide_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.HelpOutline,
                        contentDescription = "Calculation Guide",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = onOpenThemeStudio,
                    modifier = Modifier
                        .size(32.dp)
                        .testTag("quick_customize_btn")
                ) {
                    Icon(
                        imageVector = Icons.Default.Palette,
                        contentDescription = "Expressive Theme Studio",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }

    // Currency Picker Dialogs
    if (showFromPicker) {
        CurrencyPickerDialog(
            currencies = exchangeState.availableCurrencies.ifEmpty { defaultCurrencies },
            onDismiss = { showFromPicker = false },
            onSelect = {
                onSelectFromCurrency(it)
                showFromPicker = false
            }
        )
    }

    if (showToPicker) {
        CurrencyPickerDialog(
            currencies = exchangeState.availableCurrencies.ifEmpty { defaultCurrencies },
            onDismiss = { showToPicker = false },
            onSelect = {
                onSelectToCurrency(it)
                showToPicker = false
            }
        )
    }
}
