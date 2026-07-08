package com.example.foodapp.ui.component

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryChip(label : String, isSelected : Boolean = false, onClick : () -> Unit){
    FilterChip(selected = isSelected,
        onClick = onClick,
        label = {
            Text(text = label, style = MaterialTheme.typography.labelLarge, fontWeight = if(isSelected) FontWeight.Bold else FontWeight.Medium)

        },
        modifier = Modifier.padding(end = 8.dp),
        shape = RoundedCornerShape(50.dp),
        colors = FilterChipDefaults.filterChipColors(
            containerColor = Color(0xfff7f7f7),
            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
        ),
        border = null
        )
}