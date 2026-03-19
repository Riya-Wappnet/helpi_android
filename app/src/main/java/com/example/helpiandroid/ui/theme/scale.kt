package com.example.helpiandroid.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp



// ✅ No @Composable needed — import once, use everywhere
object AppTextStyle {

    @Composable
    fun bold16() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
    )

    @Composable
    fun medium16() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp
    )
    @Composable
    fun medium18() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp

    )
    @Composable
    fun medium10() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp

    )
    @Composable
    fun medium12() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp

    )
    @Composable
    fun regular12() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp

    )
    @Composable
    fun medium14() = MaterialTheme.typography.bodyLarge.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp

    )
}