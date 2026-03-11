package com.example.nexachat.ui.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.nexachat.ui.components.LogoIcon
import com.example.nexachat.ui.theme.NexaBlue
import com.google.i18n.phonenumbers.PhoneNumberUtil
import com.hbb20.CountryCodePicker

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    onContinue: (String, String, String) -> Unit
) {
    var username by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var fullPhoneNumber by remember { mutableStateOf("") }
    var isPhoneValid by remember { mutableStateOf(false) }
    
    val context = LocalContext.current
    val phoneUtil = remember { PhoneNumberUtil.getInstance() }
    var ccpInstance: CountryCodePicker? by remember { mutableStateOf(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(NexaBlue, Color(0xFF1A237E))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            LogoIcon(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.1f))
                    .padding(16.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Enter your phone number",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Verify your account to start chatting",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Username Field
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Username", color = Color.White.copy(alpha = 0.6f)) },
                placeholder = { Text("username", color = Color.White.copy(alpha = 0.3f)) },
                prefix = { Text("@", color = Color.White) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.White,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Phone Number Field with CCP
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Country Code Picker integrated via AndroidView
                AndroidView(
                    factory = { ctx ->
                        CountryCodePicker(ctx).apply {
                            ccpInstance = this
                            setDialogBackgroundColor(android.graphics.Color.parseColor("#1A237E"))
                            setDialogTextColor(android.graphics.Color.WHITE)
                            setDialogSearchEditTextTintColor(android.graphics.Color.WHITE)
                            showNameCode(false)
                        }
                    },
                    modifier = Modifier
                        .height(56.dp)
                        .width(100.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(alpha = 0.1f))
                )

                Spacer(modifier = Modifier.width(12.dp))

                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { 
                        phoneNumber = it
                        try {
                            val numberProto = phoneUtil.parse(it, ccpInstance?.selectedCountryNameCode ?: "US")
                            isPhoneValid = phoneUtil.isValidNumber(numberProto)
                            fullPhoneNumber = ccpInstance?.selectedCountryCodeWithPlus + it
                        } catch (e: Exception) {
                            isPhoneValid = false
                        }
                    },
                    modifier = Modifier.weight(1f),
                    label = { Text("Phone Number", color = Color.White.copy(alpha = 0.6f)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = if (isPhoneValid) Color.Green else Color.White,
                        unfocusedBorderColor = Color.White.copy(alpha = 0.3f),
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent
                    )
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { 
                    if (username.length < 3) {
                        Toast.makeText(context, "Username too short", Toast.LENGTH_SHORT).show()
                    } else if (!isPhoneValid) {
                        Toast.makeText(context, "Invalid phone number", Toast.LENGTH_SHORT).show()
                    } else {
                        onContinue(username, ccpInstance?.selectedCountryCodeWithPlus ?: "", phoneNumber)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "Continue",
                    color = NexaBlue,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "By continuing, you agree to our Terms of Service and Privacy Policy",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.5f),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
    }
}
