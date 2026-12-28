package com.gammasoft.itbazar.ui.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gammasoft.itbazar.R

/**
 * Gamma IT Bazar Splash Screen Component.
 *
 * - সাদা (White) ব্যাকগ্রাউন্ড।
 * - কেন্দ্রের ১৬০dp x ১৬০dp সাইজের ব্র্যান্ডিং লোগো।
 * - অ্যাপ ওপেন হওয়ার পর ১৫০০ মিমি স্থায়িত্বের সময়কালে প্রদর্শিত হয়।
 */
@Composable
@Preview(showBackground = true,showSystemUi = true)
fun SplashScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.gamma_it_bazar_logo),
            contentDescription = "Gamma IT Bazar Logo",
            modifier = Modifier.size(160.dp)
        )
    }
}
