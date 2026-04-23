package com.example.chamapro.ui.screens.authentications.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.KeyboardOptions.Companion
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChipDefaults.shape
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.chamapro.R
import com.example.chamapro.ui.components.LottieAnimationWidget
import com.example.chamapro.ui.components.pagePadding
import com.example.chamapro.ui.navigation.ROUTES
import com.example.chamapro.ui.theme.primaryColor
import com.example.chamapro.ui.theme.primeColor

@Composable
fun LoginScreen(navController: NavHostController, modifier: Modifier) {
    var emailInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) } // ensure you always(stateSaver = TextFieldValue.Saver)
    var passwordInput by rememberSaveable(stateSaver = TextFieldValue.Saver) { mutableStateOf(TextFieldValue("")) }
    var isVisible by remember { mutableStateOf(false) }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(pagePadding).fillMaxSize()
    ) {
        // Lottie animation
        LottieAnimationWidget(R.raw.auth,140.dp)
        Spacer(modifier = Modifier.height(20.dp))

        // Page Title
        Text(
            text = "Welcome back!",
            style = TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        )

        // email input
        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = "Email",
                    tint = primeColor
                )
            },
            placeholder = {
                Text(
                    text = "eg sm@example.com",
                )
            },
            label = {
                Text(
                    text = "Email Address"
                )
            },
            maxLines = 1,
            shape = RoundedCornerShape(11.dp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                // Border color
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = primeColor,

                // Label color
                focusedLabelColor = primaryColor,
                unfocusedLabelColor = primeColor,

                // Leading Icon Color
                focusedLeadingIconColor = primaryColor,
                unfocusedLeadingIconColor = primeColor
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(20.dp))

        // password input
        OutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            leadingIcon ={
                Icon(
                    imageVector = Icons.Outlined.Lock, //this is because i am using a resource that is local
                    contentDescription = "Password",
                    tint = primaryColor
                )
            },
            placeholder = {
                Text(text="********")
            },
            maxLines = 1,
            shape = RoundedCornerShape(11.dp),
            visualTransformation = if (isVisible) {
                VisualTransformation.None
            } else {
                PasswordVisualTransformation()
            },
            trailingIcon = {
                IconButton(
                    onClick = { isVisible = !isVisible }
                ) {
                    if (isVisible) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.visibility),
                            contentDescription = "Password"
                        )
                    } else {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.visibility_off),
                            contentDescription = "Password"
                        )
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                // Border color
                focusedBorderColor = primaryColor,
                unfocusedBorderColor = primeColor,

                // Label color
                focusedLabelColor = primaryColor,
                unfocusedLabelColor = primeColor,

                // Leading Icon Color
                focusedLeadingIconColor = primaryColor,
                unfocusedLeadingIconColor = primeColor
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier= Modifier.height(30.dp))

        // login button
        OutlinedButton(
            onClick = {},
            border = ButtonDefaults.outlinedButtonBorder( enabled = false ),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = primaryColor,
                contentColor = Color(0xFFFFFFFF)
            )
        ) {
            Text(text = "Log in",
                modifier = Modifier.padding(horizontal = 116.dp))
        }
        Spacer(modifier= Modifier.height(5.dp))

        // minor buttons
                // row
        TextButton(
            onClick = { navController.navigate(ROUTES.ForgotPassword.name) }
        ) {
            Text(text="Forgot Password?",
                style = TextStyle(
                    fontSize = 11.sp,
                ))
        }
        Spacer(modifier= Modifier.height(25.dp))

        // create account button
        OutlinedButton(
            onClick = { navController.navigate(ROUTES.SignUp.name) }
        ) {
            Text(text = "Create new account",
                modifier = Modifier.padding(horizontal = 72.dp))
        }

    }
}




