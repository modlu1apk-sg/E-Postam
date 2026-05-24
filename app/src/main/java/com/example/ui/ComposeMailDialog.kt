package com.example.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Drafts
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComposeMailDialog(
    viewModel: EmailViewModel,
    onDismiss: () -> Unit
) {
    var recipient by remember { mutableStateOf("") }
    var subject by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        containerColor = Color(0xE6FFFFFF) // Beautiful frosted glass translucent base
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        // Automatically save as draft if it has content, or ask to dismiss
                        if (recipient.isNotBlank() || subject.isNotBlank() || body.isNotBlank()) {
                            viewModel.composeEmail(recipient, subject, body, isDraft = true)
                        }
                        onDismiss()
                    },
                    modifier = Modifier.testTag("close_compose")
                ) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Kapat", tint = Color(0xFF0B57D0))
                }

                Text(
                    text = "Yeni E-posta",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-0.5).sp
                    ),
                    color = Color(0xFF0F172A),
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 12.dp)
                )

                TextButton(
                    onClick = {
                        viewModel.composeEmail(recipient, subject, body, isDraft = true)
                        onDismiss()
                    },
                    enabled = recipient.isNotBlank() || subject.isNotBlank() || body.isNotBlank(),
                    modifier = Modifier.testTag("save_draft"),
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = Color(0xFF0B57D0)
                    )
                ) {
                    Icon(imageVector = Icons.Default.Drafts, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Taslak", fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Recipient Field
            OutlinedTextField(
                value = recipient,
                onValueChange = { recipient = it },
                label = { Text("Kime") },
                placeholder = { Text("ornek@domain.com") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("recipient_input"),
                shape = RoundedCornerShape(14.dp),
                colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0x33FFFFFF),
                    unfocusedContainerColor = Color(0x1FFFFFFF),
                    focusedBorderColor = Color(0xFF0B57D0),
                    unfocusedBorderColor = Color(0x1F000000)
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Subject Field
            OutlinedTextField(
                value = subject,
                onValueChange = { subject = it },
                label = { Text("Konu") },
                placeholder = { Text("E-posta konusu") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("subject_input"),
                shape = RoundedCornerShape(14.dp),
                colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0x33FFFFFF),
                    unfocusedContainerColor = Color(0x1FFFFFFF),
                    focusedBorderColor = Color(0xFF0B57D0),
                    unfocusedBorderColor = Color(0x1F000000)
                )
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Message Body Field
            OutlinedTextField(
                value = body,
                onValueChange = { body = it },
                label = { Text("E-posta İçeriği") },
                placeholder = { Text("Mesajınızı buraya girin...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .testTag("body_input"),
                shape = RoundedCornerShape(14.dp),
                maxLines = 10,
                colors = androidx.compose.material3.OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0x33FFFFFF),
                    unfocusedContainerColor = Color(0x1FFFFFFF),
                    focusedBorderColor = Color(0xFF0B57D0),
                    unfocusedBorderColor = Color(0x1F000000)
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Submit Buttons
            Button(
                onClick = {
                    viewModel.composeEmail(recipient, subject, body, isDraft = false)
                    onDismiss()
                },
                enabled = recipient.isNotBlank() && recipient.contains("@"),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("send_email_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0B57D0)
                )
            ) {
                Icon(imageVector = Icons.Default.Send, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Gönder", fontWeight = FontWeight.Bold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
