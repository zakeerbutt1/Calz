package com.example.ui.components

import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Swipe
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.ElevatedFilterChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.viewmodel.CalculatorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeAndHistoryCustomizationSheet(
    viewModel: CalculatorViewModel,
    swipeLeftAction: String,
    swipeRightAction: String,
    gridlineStyle: String,
    itemSpacingDp: Int,
    maxItemsCount: Int,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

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
                    contentDescription = "Customization",
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "History & Swipe Customization",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            HorizontalDivider()

            // SECTION 1: SWIPE ACTIONS
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Swipe, contentDescription = "Swipe Actions", tint = MaterialTheme.colorScheme.secondary)
                Text("Customize Swipe Actions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            }

            // Swipe Left Action Choice
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Swipe Left (←) Action:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "DELETE" to "🗑 Delete",
                        "COPY" to "📋 Copy Result",
                        "INSERT" to "📥 Insert to Calc",
                        "FAVORITE" to "★ Favorite",
                        "NOTE" to "📝 Edit Note"
                    ).forEach { (actionKey, label) ->
                        ElevatedFilterChip(
                            selected = swipeLeftAction == actionKey,
                            onClick = { viewModel.setHistorySwipeLeftAction(actionKey) },
                            label = { Text(label, fontSize = 12.sp) },
                            modifier = Modifier.testTag("swipe_left_$actionKey")
                        )
                    }
                }
            }

            // Swipe Right Action Choice
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Swipe Right (→) Action:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "INSERT" to "📥 Insert to Calc",
                        "COPY" to "📋 Copy Result",
                        "FAVORITE" to "★ Favorite",
                        "NOTE" to "📝 Edit Note",
                        "DELETE" to "🗑 Delete"
                    ).forEach { (actionKey, label) ->
                        ElevatedFilterChip(
                            selected = swipeRightAction == actionKey,
                            onClick = { viewModel.setHistorySwipeRightAction(actionKey) },
                            label = { Text(label, fontSize = 12.sp) },
                            modifier = Modifier.testTag("swipe_right_$actionKey")
                        )
                    }
                }
            }

            HorizontalDivider()

            // SECTION 2: CALC SECTION HISTORY BAR
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.GridOn, contentDescription = "Gridlines & Spacing", tint = MaterialTheme.colorScheme.tertiary)
                Text("Calc Section History Bar Options", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
            }

            // Gridline Styles
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Gridline Style:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        "SOLID" to "Solid Line",
                        "DOTTED" to "Dotted",
                        "DASHED" to "Dashed",
                        "NONE" to "None (Clean)"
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

            // Item Spacing
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("History Item Spacing:", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                Text("Items to Display (Default View):", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(1, 2, 3, 4, 5).forEach { count ->
                        ElevatedFilterChip(
                            selected = maxItemsCount == count,
                            onClick = { viewModel.setCalcHistoryMaxItemsCount(count) },
                            label = { Text("$count Items", fontSize = 12.sp) },
                            modifier = Modifier.weight(1f).testTag("max_items_$count")
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
