package com.example.ui.components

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Percent
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculationGuideSheet(
    onDismiss: () -> Unit,
    onTryExample: ((String) -> Unit)? = null
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedTabIdx by remember { mutableIntStateOf(0) }

    val categories = listOf("Percentages", "Scientific", "Memory", "Converters", "Matrix")

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = Modifier.testTag("calculation_guide_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(8.dp)
                    ) {
                        Icon(
                            Icons.Default.HelpOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            "Calculation Guide",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Syntax, percentage rules & mode explanations",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
            }

            // Tab selection row
            PrimaryTabRow(
                selectedTabIndex = selectedTabIdx,
                modifier = Modifier.fillMaxWidth()
            ) {
                categories.forEachIndexed { idx, title ->
                    Tab(
                        selected = selectedTabIdx == idx,
                        onClick = { selectedTabIdx = idx },
                        text = { Text(title, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Scrollable Tab Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedTabIdx) {
                    0 -> PercentageGuideContent(onTryExample, onDismiss)
                    1 -> ScientificGuideContent(onTryExample, onDismiss)
                    2 -> MemoryGuideContent()
                    3 -> ConvertersGuideContent()
                    4 -> MatrixGuideContent()
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun PercentageGuideContent(
    onTryExample: ((String) -> Unit)?,
    onDismiss: () -> Unit
) {
    GuideSectionHeader("Percentage Operations (%)", Icons.Default.Percent)

    Text(
        "Percentages automatically adapt based on the preceding arithmetic operator:",
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    val examples = listOf(
        Triple("100 × 10%", "10", "Multiplication calculates the percentage value (10% of 100)"),
        Triple("100 + 10%", "110", "Addition adds the percentage markup (100 + 10)"),
        Triple("100 − 10%", "90", "Subtraction applies the percentage discount (100 - 10)"),
        Triple("100 ÷ 10%", "1000", "Division finds base value where 10% equals 100"),
        Triple("50%", "0.5", "Standalone converts percentage to decimal fraction")
    )

    examples.forEach { (expr, res, desc) ->
        ExampleCard(
            expression = expr,
            result = res,
            description = desc,
            onTryExample = {
                onTryExample?.invoke(expr)
                onDismiss()
            }
        )
    }
}

@Composable
private fun ScientificGuideContent(
    onTryExample: ((String) -> Unit)?,
    onDismiss: () -> Unit
) {
    GuideSectionHeader("Scientific & Advanced Functions", Icons.Default.Functions)

    val examples = listOf(
        Triple("sin(30)", "0.5", "Trigonometric Sine (Toggle DEG/RAD in top bar)"),
        Triple("asin(0.5)", "30", "Inverse Sine (Press 'INV' to reveal inverse trig)"),
        Triple("√16", "4", "Square root function sqrt(x)"),
        Triple("2^8", "256", "Exponentiation / Power calculation"),
        Triple("5!", "120", "Factorial function n! = 1 × 2 × ... × n"),
        Triple("log(100)", "2", "Base-10 Logarithm"),
        Triple("ln(e)", "1", "Natural Logarithm (base e)")
    )

    examples.forEach { (expr, res, desc) ->
        ExampleCard(
            expression = expr,
            result = res,
            description = desc,
            onTryExample = {
                onTryExample?.invoke(expr)
                onDismiss()
            }
        )
    }
}

@Composable
private fun MemoryGuideContent() {
    GuideSectionHeader("Memory Storage Keys", Icons.Default.Calculate)

    val keys = listOf(
        Pair("M+", "Add current expression evaluation to memory value."),
        Pair("M-", "Subtract current evaluation from memory value."),
        Pair("MR", "Recall stored memory value into expression input."),
        Pair("MC", "Clear memory back to zero.")
    )

    keys.forEach { (key, desc) ->
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        key,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(desc, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun ConvertersGuideContent() {
    GuideSectionHeader("Currency & Unit Converters", Icons.Default.CurrencyExchange)

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CurrencyExchange, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Currency Converter", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            }
            Text("• Converts over 150 global currencies in real-time.", style = MaterialTheme.typography.bodyMedium)
            Text("• Shows official country flags for easy identification.", style = MaterialTheme.typography.bodyMedium)
            Text("• Automatically saves conversion results into your History Stream.", style = MaterialTheme.typography.bodyMedium)

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Straighten, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Unit Converter", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            }
            Text("• Includes Length, Area, Volume, Weight, Temperature, Speed, Time, Pressure, Energy & Digital Storage.", style = MaterialTheme.typography.bodyMedium)
            Text("• One-tap Unit Swap button to instantly reverse directions.", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun MatrixGuideContent() {
    GuideSectionHeader("Matrix Calculator", Icons.Default.GridOn)

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Grid Dimensions", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("• Configure Matrix A and Matrix B dimensions from 1×1 up to 4×4.", style = MaterialTheme.typography.bodyMedium)

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            Text("Supported Operations", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
            Text("• A + B and A − B (Matrix Addition / Subtraction)", style = MaterialTheme.typography.bodyMedium)
            Text("• A × B (Matrix Dot Product)", style = MaterialTheme.typography.bodyMedium)
            Text("• k × A (Scalar Multiplication)", style = MaterialTheme.typography.bodyMedium)
            Text("• Det(A) (Determinant) & Inv(A) (Inverse Matrix)", style = MaterialTheme.typography.bodyMedium)
            Text("• Transpose(A), Trace(A) & Rank(A)", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun GuideSectionHeader(title: String, icon: ImageVector) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun ExampleCard(
    expression: String,
    result: String,
    description: String,
    onTryExample: (() -> Unit)? = null
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = onTryExample != null) { onTryExample?.invoke() }
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        expression,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        " = ",
                        fontFamily = FontFamily.Monospace,
                        fontSize = 15.sp
                    )
                    Text(
                        result,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (onTryExample != null) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text(
                        "Try It",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
