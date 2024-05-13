package com.example.authui.componante

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.AlertDialog
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.authui.viewmodel.LoginViewModel
import com.example.domain.utils.Constants
import com.example.domain.utils.ResponseState
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun LoginContent(
    navController: NavHostController,
    viewModel: LoginViewModel
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        var idText by remember { mutableStateOf("") }
        var passwordText by remember { mutableStateOf("") }
        var loginError by remember { mutableStateOf("") }
        var showDialog by remember { mutableStateOf(false) }
        var isIdError by remember { mutableStateOf(false) }
        var isPasswordError by remember { mutableStateOf(false) }

        val coroutineScope = rememberCoroutineScope()
        val loginState by viewModel.login.collectAsState()
        SideEffect {
            if (loginState == null) {
                coroutineScope.launch {
                    delay(1000)
                }
            }
        }

        Column(
            Modifier
                .fillMaxSize()
                .padding(vertical = 30.dp, horizontal = 30.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(modifier = Modifier.height(60.dp))
            AuthImage()
            Spacer(modifier = Modifier.height(90.dp))
            AuthTextField(
                text = idText,
                onValueChange = { idText = it },
                label = "Id",
                isError = isIdError
            )
            PasswordTextField(
                isError = isPasswordError,
                onValueChange = { passwordText = it }
            )
            Spacer(modifier = Modifier.height(20.dp))

            when (val login = loginState) {
                is ResponseState.Loading -> {
                    isIdError = false
                    isPasswordError = false
                }
                is ResponseState.Failed -> {
                    loginError = login.e.message ?: "Unknown error occurred"
                    showDialog = true
                    Log.e("Login A7A", login.e.message!!)
                    isIdError = false
                    isPasswordError = false
                }
                is ResponseState.Success -> {
//                    Toast.makeText(
//                        context,
//                        "Success Login",
//                        Toast.LENGTH_SHORT
//                    ).show()
                    Log.e("Login A7A", "Success")
                    navController.navigate("HomeScreen") {
                        popUpTo("LoginScreen") {
                            inclusive = true
                        }
                    }
                }
                null -> TODO()
            }

            AuthButton(
                onClick = {
                    if (idText.isEmpty() || passwordText.isEmpty()) {
                        isIdError = idText.isEmpty()
                        isPasswordError = passwordText.isEmpty()
                    } else {
                        viewModel.login(email = "${idText}@hti.edu.eg", password = passwordText)
                        Constants.userId = idText.toInt()
                    }
//                    viewModel.login(email = "42020340@hti.edu.eg", password = "Hti-2020")
                },
                buttonColor = Color(0xff5C7AEA),
                text = "LogIn",
                modifier = Modifier
                    .shadow(elevation = 0.dp, shape = RoundedCornerShape(0.2f))
                    .width(350.dp)
                    .height(60.dp)
                    .padding(horizontal = 20.dp, vertical = 2.dp)
            )

            if (showDialog) {
                AlertDialog(
                    onDismissRequest = {
                        showDialog = false
                    },
                    title = { Text("Login Failed") },
                    text = { Text(loginError) },
                    confirmButton = {
                        Button(
                            onClick = {
                                showDialog = false
                            }
                        ) {
                            Text("OK")
                        }
                    }
                )
            }
        }
    }
}