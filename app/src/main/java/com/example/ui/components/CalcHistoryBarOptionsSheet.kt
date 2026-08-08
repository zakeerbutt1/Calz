package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.viewmodel.CalculatorViewModel

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalcHistoryBarOptionsSheet(
    viewModel: CalculatorViewModel,
    gridlineStyle: String,
    itemSpacingDp: Int,
    maxItemsCount: Int,
    isAdaptive: Boolean,
    showHistoryBanner: Boolean,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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
            // Sheet Header Title
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "History Bar Options",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Calc Section History Bar Customization",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider()

            // CARD 1: Gridline Visibility & Style
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Gridline Visibility", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text("Show top divider line above recent calculation history items", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = calcHistoryShowGridlines,
                            onCheckedChange = { viewModel.setCalcHistoryShowGridlines(it) },
                            modifier = Modifier.testTag("calc_history_gridline_switch")
                        )
                    }

                    if (calcHistoryShowGridlines) {
                        HorizontalDivider()
                        Text("Gridline Pattern Style:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
            }

            // CARD 2: Auto-Scroll Customization (Top vs Bottom)
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Auto-Scroll Direction", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text(
                                if (calcHistoryAutoScrollTop) "Latest calculation auto scrolls to TOP" else "Latest calculation auto scrolls to BOTTOM",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Switch(
                            checked = calcHistoryAutoScrollTop,
                            onCheckedChange = { viewModel.setCalcHistoryAutoScrollTop(it) },
                            modifier = Modifier.testTag("auto_scroll_top_switch")
                        )
                    }
                }
            }

            // CARD 3: Layout Spacing & Max Item Count
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Item Spacing (Gap):", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(2, 4, 6, 8, 10).forEach { dpVal ->
                                ElevatedFilterChip(
                                    selected = itemSpacingDp == dpVal,
                                    onClick = { viewModel.setCalcHistoryItemSpacingDp(dpVal) },
                                    label = { Text("${dpVal}dp", fontSize = 12.sp) },
                                    modifier = Modifier.weight(1f).testTag("item_spacing_$dpVal")
                                )
                            }
                        }
                    }

                    HorizontalDivider()

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("Max Items Displayed:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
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
                }
            }

            // CARD 4: Adaptive Height & Quick Banner
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Adaptive Bar Resizing", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text("Auto-adjust bar height based on available screen space", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = isAdaptive,
                            onCheckedChange = { viewModel.setCalcHistoryIsAdaptive(it) },
                            modifier = Modifier.testTag("calc_history_adaptive_switch")
                        )
                    }

                    HorizontalDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Show History Banner", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            Text("Display quick top history bar above calculator display", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Switch(
                            checked = showHistoryBanner,
                            onCheckedChange = { viewModel.setShowCalcHistoryBar(it) },
                            modifier = Modifier.testTag("show_calc_history_bar_switch")
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
