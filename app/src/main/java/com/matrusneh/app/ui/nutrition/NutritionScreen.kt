package com.matrusneh.app.ui.nutrition

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.matrusneh.app.ui.theme.*

@Composable
fun NutritionScreen(
    onBack: () -> Unit,
    viewModel: NutritionViewModel = hiltViewModel()
) {
    val checkedItems by viewModel.checkedItems.collectAsState()
    val totalItems = foodCategories.sumOf { it.items.size }
    val checkedCount = checkedItems.size
    val progressFraction = if (totalItems > 0) checkedCount.toFloat() / totalItems else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F0FB))
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF7B1FA2), Color(0xFF4A148C), Color(0xFFF8F0FB))
                    )
                )
                .padding(start = 20.dp, end = 20.dp, top = 52.dp, bottom = 32.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .align(Alignment.TopEnd)
                    .offset(x = 40.dp, y = (-20).dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.06f))
            )
            Column {
                TextButton(onClick = onBack) {
                    Text("← ಹಿಂದೆ", color = Color.White, fontSize = 14.sp)
                }
                Text(
                    "ಪೋಷಣೆ",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    "Daily Nutrition Plate",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Progress card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = CardWhite),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                "ಇಂದಿನ ಪ್ರಗತಿ",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                            Text(
                                "Today's Progress",
                                fontSize = 12.sp,
                                color = TextSecondary
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(Color(0xFF7B1FA2), Color(0xFF4A148C))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                "$checkedCount/$totalItems",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(Color(0xFFEDE7F6))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progressFraction)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(5.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(Color(0xFF7B1FA2), Color(0xFFE91E8C))
                                    )
                                )
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "${(progressFraction * 100).toInt()}% ಪೂರ್ಣ · ${(progressFraction * 100).toInt()}% complete",
                        fontSize = 12.sp,
                        color = Color(0xFF7B1FA2),
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            // Category cards
            foodCategories.forEachIndexed { index, category ->
                val catColors = listOf(
                    listOf(Color(0xFFE65100), Color(0xFFF57C00)),
                    listOf(Color(0xFF1565C0), Color(0xFF1976D2)),
                    listOf(Color(0xFF2E7D32), Color(0xFF388E3C)),
                    listOf(Color(0xFFAD1457), Color(0xFFE91E8C))
                )
                val gradColors = catColors[index % catColors.size]

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardWhite),
                    elevation = CardDefaults.cardElevation(3.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Category header
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        Brush.linearGradient(gradColors)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(category.emoji, fontSize = 22.sp)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    category.kannadaName,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = gradColors[0]
                                )
                                Text(
                                    category.englishName,
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                            // Category completion
                            val catChecked = category.items.count {
                                checkedItems.contains(it.english)
                            }
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(gradColors[0].copy(alpha = 0.1f))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    "$catChecked/${category.items.size}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = gradColors[0]
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Food items
                        category.items.forEach { food ->
                            val isChecked = checkedItems.contains(food.english)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isChecked) gradColors[0].copy(alpha = 0.06f)
                                        else SurfaceGray
                                    )
                                    .border(
                                        width = if (isChecked) 1.5.dp else 0.dp,
                                        color = if (isChecked) gradColors[0] else Color.Transparent,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        viewModel.toggleFood(food.english, food.category)
                                    }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (isChecked) gradColors[0].copy(alpha = 0.15f)
                                            else Color.White
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(food.emoji, fontSize = 20.sp)
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        food.kannada,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = if (isChecked) gradColors[0] else TextPrimary
                                    )
                                    Text(
                                        food.english,
                                        fontSize = 12.sp,
                                        color = TextSecondary
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(26.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isChecked) gradColors[0] else Color.White
                                        )
                                        .border(
                                            1.5.dp,
                                            if (isChecked) gradColors[0] else DividerColor,
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isChecked) {
                                        Text(
                                            "✓",
                                            fontSize = 13.sp,
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}