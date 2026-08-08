package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.viewmodel.CalculatorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalcHistoryBarOptionsSheet(
    viewModel: CalculatorViewModel,
    gridlineStyle: String,
    itemSpacingDp: Int,
    maxItemsCount: Int,
    isAdaptive: Boolean,
    isBannerVisible: Boolean,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val calcCurrencyBarEnabled by viewModel.calcCurrencyBarEnabled.collectAsStateWithLifecycle()
    val calcCurrencyDecimals by viewModel.calcCurrencyDecimals.collectAsStateWithLifecycle()
    val calcHistoryAutoScrollTop by viewModel.calcHistoryAutoScrollTop.collectAsStateWithLifecycle()
    val calcHistoryShowGridlines by viewModel.calcHistoryShowGridlines.collectAsStateWithLifecycle()

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Tune,
                    contentDescription = "Calculator Bar Options",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Calc Section Customization & Options",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider()

            // --- CURRENCY CONVERSION HEADER SECTION ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CurrencyExchange,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary
                )
                Text(
                    text = "Live Currency Conversion Header",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Enable Currency Bar", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Text("Show real-time currency conversion rates in calc section", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = calcCurrencyBarEnabled,
                    onCheckedChange = { viewModel.setCalcCurrencyBarEnabled(it) },
                    modifier = Modifier.testTag("calc_currency_bar_switch")
                )
            }

            if (calcCurrencyBarEnabled) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Currency Conversion Decimals:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(-1 to "Auto", 0 to "0", 1 to "1", 2 to "2", 3 to "3", 4 to "4").forEach { (decimals, label) ->
                            ElevatedFilterChip(
                                selected = calcCurrencyDecimals == decimals,
                                onClick = { viewModel.setCalcCurrencyDecimals(decimals) },
                                label = { Text(label, fontSize = 12.sp) },
                                modifier = Modifier.weight(1f).testTag("currency_decimals_$decimals")
                            )
                        }
                    }
                }
            }

            HorizontalDivider()

            // --- CALC HISTORY BAR SECTION ---
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.GridOn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Calc History Bar Customization",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Gridline Visibility & Style
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Gridline Visibility", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Text("Show divider gridline above recent history items", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = calcHistoryShowGridlines,
                    onCheckedChange = { viewModel.setCalcHistoryShowGridlines(it) },
                    modifier = Modifier.testTag("calc_history_gridline_switch")
                )
            }

            if (calcHistoryShowGridlines) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Gridline Style:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(
                            "DASHED" to "Dashed",
                            "SOLID" to "Solid",
                            "DOTTED" to "Dotted",
                            "NONE" to "None"
                        ).forEach { (styleKey, label) ->
                            ElevatedFilterChip(
                                selected = gridlineStyle == styleKey,
                                onClick = { viewModel.setCalcHistoryGridlineStyle(styleKey) },
                                label = { Text(label, fontSize = 12.sp) },
                                modifier = Modifier.weight(1f).testTag("gridline_style_$styleKey")
                            )
                        }
                    }
                }
            }

            // Auto-Scroll Direction
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Auto-Scroll Direction", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Text(
                        if (calcHistoryAutoScrollTop) "Scroll newest calculation to top" else "Scroll newest calculation to bottom",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Switch(
                    checked = calcHistoryAutoScrollTop,
                    onCheckedChange = { viewModel.setCalcHistoryAutoScrollTop(it) },
                    modifier = Modifier.testTag("auto_scroll_top_switch")
                )
            }

            // Item Spacing
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Item Spacing:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(2, 4, 6, 8, 12, 16).forEach { spacing ->
                        ElevatedFilterChip(
                            selected = itemSpacingDp == spacing,
                            onClick = { viewModel.setCalcHistoryItemSpacingDp(spacing) },
                            label = { Text("${spacing}dp", fontSize = 12.sp) },
                            modifier = Modifier.weight(1f).testTag("spacing_${spacing}dp")
                        )
                    }
                }
            }

            // Max Items Count
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Display Item Count:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(1, 2, 3, 4, 5, 7, 10).forEach { count ->
                        ElevatedFilterChip(
                            selected = maxItemsCount == count,
                            onClick = { viewModel.setCalcHistoryMaxItemsCount(count) },
                            label = { Text("$count", fontSize = 12.sp) },
                            modifier = Modifier.weight(1f).testTag("max_items_$count")
                        )
                    }
                }
            }

            HorizontalDivider()

            // Adaptive Bar & Banner Visibility Toggles
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Adaptive Bar Resizing", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Text("Auto-adjust bar height based on screen space", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = isAdaptive,
                    onCheckedChange = { viewModel.setCalcHistoryIsAdaptive(it) },
                    modifier = Modifier.testTag("adaptive_history_switch")
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Show History Banner", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                    Text("Display quick top history bar above calculator display", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(
                    checked = isBannerVisible,
                    onCheckedChange = { viewModel.setTopHistoryBannerVisible(it) },
                    modifier = Modifier.testTag("top_history_banner_switch")
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
