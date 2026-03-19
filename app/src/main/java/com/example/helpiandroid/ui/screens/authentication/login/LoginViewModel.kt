package com.example.helpiandroid.ui.screens.authentication.login

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel

class LoginViewModel: ViewModel(){
    var email by mutableStateOf("")
    var password by mutableStateOf("")

}