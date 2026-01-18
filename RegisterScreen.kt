package com.horclotkworkproject.citysightseeingrussia.ui.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.horclotkworkproject.citysightseeingrussia.R
import com.horclotkworkproject.citysightseeingrussia.ui.auth.navigation.AuthRoutes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: NavController,
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModelFactory.getInstance(LocalContext.current.applicationContext))
) {
    val email by authViewModel.registerEmail.collectAsState()
    val login by authViewModel.registerLogin.collectAsState()
    val password by authViewModel.registerPassword.collectAsState()
    val confirmPassword by authViewModel.registerConfirmPassword.collectAsState()

    val emailError by authViewModel.registerEmailError.collectAsState()
    val loginError by authViewModel.registerLoginError.collectAsState()
    val passwordError by authViewModel.registerPasswordError.collectAsState()
    val confirmPasswordError by authViewModel.registerConfirmPasswordError.collectAsState()
    val authState by authViewModel.authState.collectAsState()

    var passwordVisibility by remember { mutableStateOf(false) }
    var confirmPasswordVisibility by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AppDark
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.photo_18),
                contentDescription = "Logo",
                modifier = Modifier.size(150.dp)
            )

            Text(
                text = "Регистрация",
                style = AuthTypography.headlineLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = email,
                onValueChange = authViewModel::onRegisterEmailChange,
                label = { Text("Email", style = AuthTypography.bodyLarge) },
                isError = emailError != null,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppRed,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = AppRed,
                    unfocusedLabelColor = Color.White,
                    cursorColor = AppRed,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                trailingIcon = {
                    if (emailError != null) {
                        Icon(Icons.Filled.Error, "error", tint = AppRed)
                    }
                },
                supportingText = {
                    if (emailError != null) {
                        Text(emailError!!, color = AppRed, style = AuthTypography.bodyLarge)
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = login,
                onValueChange = authViewModel::onRegisterLoginChange,
                label = { Text("Логин", style = AuthTypography.bodyLarge) },
                isError = loginError != null,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppRed,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = AppRed,
                    unfocusedLabelColor = Color.White,
                    cursorColor = AppRed,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                trailingIcon = {
                    if (loginError != null) {
                        Icon(Icons.Filled.Error, "error", tint = AppRed)
                    }
                },
                supportingText = {
                    if (loginError != null) {
                        Text(loginError!!, color = AppRed, style = AuthTypography.bodyLarge)
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = password,
                onValueChange = authViewModel::onRegisterPasswordChange,
                label = { Text("Пароль", style = AuthTypography.bodyLarge) },
                isError = passwordError != null,
                visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppRed,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = AppRed,
                    unfocusedLabelColor = Color.White,
                    cursorColor = AppRed,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                trailingIcon = {
                    val image = if (passwordVisibility) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { passwordVisibility = !passwordVisibility }) {
                        Icon(image, "Toggle password visibility", tint = Color.White)
                    }
                },
                supportingText = {
                    if (passwordError != null) {
                        Text(passwordError!!, color = AppRed, style = AuthTypography.bodyLarge)
                    }
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = authViewModel::onRegisterConfirmPasswordChange,
                label = { Text("Подтвердите пароль", style = AuthTypography.bodyLarge) },
                isError = confirmPasswordError != null,
                visualTransformation = if (confirmPasswordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppRed,
                    unfocusedBorderColor = Color.White,
                    focusedLabelColor = AppRed,
                    unfocusedLabelColor = Color.White,
                    cursorColor = AppRed,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                trailingIcon = {
                    val image = if (confirmPasswordVisibility) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    IconButton(onClick = { confirmPasswordVisibility = !confirmPasswordVisibility }) {
                        Icon(image, "Toggle confirm password visibility", tint = Color.White)
                    }
                },
                supportingText = {
                    if (confirmPasswordError != null) {
                        Text(confirmPasswordError!!, color = AppRed, style = AuthTypography.bodyLarge)
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = authViewModel::signUp,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppRed),
                enabled = authState != AuthState.Loading
            ) {
                if (authState == AuthState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = Color.White
                    )
                } else {
                    Text("Зарегистрироваться", style = AuthTypography.labelLarge)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = { navController.navigate(AuthRoutes.Login.route) }) {
                Text(
                    "Уже есть аккаунт? Войти",
                    color = Color.White,
                    style = AuthTypography.bodyLarge
                )
            }

            if (authState is AuthState.Error) {
                LaunchedEffect(authState) {
                    Toast.makeText(context, (authState as AuthState.Error).message, Toast.LENGTH_LONG).show()
                    authViewModel.clearError()
                }
            }
        }
    }
}
