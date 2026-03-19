package com.example.helpiandroid.ui.screens.authentication.login


import AppTextField
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.helpiandroid.ui.components.ButtonWidget
import com.example.helpiandroid.ui.navigation.Routes

@Composable
fun LoginScreen(
    navController: NavController,
    viewModel: LoginViewModel = viewModel()
) {

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {

            // 🔤 Title
            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(value = viewModel.email, onValueChange = {},placeholder = "Enter email")
            Spacer(modifier = Modifier.height(12.dp))

            // 📧 Email


            // 🔒 Password


            Spacer(modifier = Modifier.height(24.dp))

            // 🔘 Login Button
            ButtonWidget(
                modifier = Modifier.fillMaxWidth(),
                text = "Login",
                onClick = {
                    navController.navigate(Routes.BOTTOMBAR) {
                        // Clear auth screens from back stack after login
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }
    }
}