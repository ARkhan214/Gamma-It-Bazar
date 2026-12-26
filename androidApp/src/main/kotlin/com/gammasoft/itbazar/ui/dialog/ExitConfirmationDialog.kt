package com.gammasoft.itbazar.ui.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Exit App Confirmation Dialog Component.
 *
 * ইউজার WebView-এর রুট পেজে থাকলে এবং Back চাপলে অ্যাপ বন্ধ করার আগে অনুমতি চায়:
 * - Title: Exit App
 * - Message: Are you sure you want to exit?
 * - Yes: Application finish/close করবে।
 * - No: Dialog ডিসমিস করবে এবং অ্যাপে থাকবে।
 */
@Composable
fun ExitConfirmationDialog(
    onConfirmExit: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Exit App",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Text(text = "Are you sure you want to exit?")
        },
        confirmButton = {
            TextButton(onClick = onConfirmExit) {
                Text(
                    text = "Yes",
                    color = Color(0xFFEB2627),
                    fontWeight = FontWeight.Bold
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "No")
            }
        }
    )
}
