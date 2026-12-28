package com.gammasoft.itbazar.ui.offline

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gammasoft.itbazar.R

/**
 * Offline Screen Component.
 *
 * বিদ্যমান no_internet_layout.xml-এর ডিজাইন হুবহু অনুসরণ করে তৈরি:
 * - ব্যাকগ্রাউন্ড কালার: #F8F9FA
 * - টপ এবং বটম ডেকোরেটিভ শেপ (Alpha 0.06)
 * - সেন্টারে ২০০dp x ২০০dp সার্কুলার হোয়াইট কার্ড উইথ ১২dp শ্যাডো
 * - কার্ডের ভিতর no_signal ইলাস্ট্রেশন (padding 36dp)
 * - Title: "No Internet Connection" (#EB2627, 22sp, bold)
 * - Subtitle: "Please check your Wi-Fi or mobile data and try again" (#67FF0000, 14sp, center)
 * - Outlined Retry Button (#4F46E5 text & outline)
 * - Filled Turn On Wi-Fi Button (#67FF0000 background, white text)
 * - Loading Overlay (২৫০০ms ওভারলে রিট্রাই এক্সপেরিয়েন্স)
 */
@Composable
fun OfflineScreen(
    isLoadingOverlayVisible: Boolean = false,
    onRetryClicked: () -> Unit,
    onOpenSettingsClicked: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
    ) {
        // ১. টপ ডেকোরেটিভ সার্কেল (Top Circle Decoration)
        Canvas(
            modifier = Modifier
                .size(300.dp)
                .align(Alignment.TopEnd)
                .offset(x = 80.dp, y = (-80).dp)
                .alpha(0.06f)
        ) {
            drawCircle(color = Color(0xFF4F46E5))
        }

        // ২. বটম ডেকোরেটিভ সার্কেল (Bottom Circle Decoration)
        Canvas(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-60).dp, y = 60.dp)
                .alpha(0.06f)
        ) {
            drawCircle(color = Color(0xFF4F46E5))
        }

        // ৩. সেন্টার কন্টেন্ট গ্রুপ (Center Content Group)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // ২০০dp x ২০০dp শ্যাডো সার্কুলার কার্ড
            Surface(
                modifier = Modifier
                    .size(200.dp)
                    .shadow(elevation = 12.dp, shape = CircleShape),
                shape = CircleShape,
                color = Color.White
            ) {
                Box(
                    modifier = Modifier.padding(36.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.no_signal),
                        contentDescription = "No Signal Illustration",
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // টাইটেল: No Internet Connection
            Text(
                text = "No Internet Connection",
                color = Color(0xFFEB2627),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.01.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(12.dp))

            // সাবটাইটেল
            Text(
                text = "Please check your Wi-Fi or mobile data and try again",
                color = Color(0x99EB2627),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp,
                modifier = Modifier.width(280.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // বাটন রো (Retry & Turn On Wi-Fi Buttons)
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Retry Button (Outlined Style)
                OutlinedButton(
                    onClick = onRetryClicked,
                    modifier = Modifier
                        .height(48.dp)
                        .defaultMinSize(minWidth = 120.dp),
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF4F46E5)
                    ),
                    border = androidx.compose.foundation.BorderStroke(2.dp, Color(0xFF4F46E5))
                ) {
                    Text(
                        text = "↺  Retry",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Turn On Wi-Fi Button (Filled Style)
                Button(
                    onClick = onOpenSettingsClicked,
                    modifier = Modifier
                        .height(48.dp)
                        .defaultMinSize(minWidth = 120.dp),
                    shape = RoundedCornerShape(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0x67FF0000),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Turn On Wi-Fi",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // ৪. রিট্রাই চলাকালে লোডিং ওভারলে (Loading Overlay for Retry Action)
        if (isLoadingOverlayVisible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF8F9FA)),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(56.dp),
                        color = Color(0xFFE53E3E),
                        strokeWidth = 4.dp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Checking connection...",
                        color = Color(0x99EB2627),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true,name = "Normal State")
@Composable
fun OfflineScreenPreview(){
    OfflineScreen(
        isLoadingOverlayVisible = false,
        onRetryClicked = {},
        onOpenSettingsClicked = {}
    )
}

@Preview(showBackground = true,showSystemUi = true,name = "Loading Overlay")
@Composable
fun OfflineScreenLoadingPreview(){
    OfflineScreen(
        isLoadingOverlayVisible = true,
        onRetryClicked = {},
        onOpenSettingsClicked = {}
    )
}
