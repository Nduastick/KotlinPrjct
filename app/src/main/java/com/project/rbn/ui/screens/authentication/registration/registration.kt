package com.project.rbn.ui.screens.authentication.registration

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.project.rbn.R
import com.project.rbn.ui.components.LottieAnimationWidget
import com.project.rbn.ui.components.pagePadding

@Composable
fun RegistrationScreen(modifier: Modifier) {
//    inputs
    var fullName by remember { mutableStateOf(TextFieldValue("")) }
    var emailInput by remember { mutableStateOf(TextFieldValue("")) }
    var passwordInput by remember { mutableStateOf(TextFieldValue("")) }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier= modifier.padding(pagePadding)
    ) {
//    lottie animation
        LottieAnimationWidget(R.raw.auth_login, 300.dp)
//    welcome message
//    fullname
        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = "fullName"
                )
            },
            placeholder = {
                Text(text = "eg. jd@example.com")
            },
            maxLines = 1,
            modifier = Modifier.fillMaxWidth()
        )
//    email
        OutlinedTextField(
            value = emailInput,
            onValueChange = { emailInput = it },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Email,
                    contentDescription = "Email"
                )
            },
            placeholder = {
                Text(text = "eg. jd@example.com")
            },
            maxLines = 1,
            modifier = Modifier.fillMaxWidth()
        )
//    password
        OutlinedTextField(
            value = passwordInput,
            onValueChange = { passwordInput = it },
            leadingIcon = {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_launcher_background),
                    contentDescription = "Email"
                )
            },
            placeholder = {
                Text(text = "eg. RBN@example.com")
            },
            maxLines = 1,
            modifier = Modifier.fillMaxWidth()
        )
//    button
        OutlinedButton(
            onClick = {}
        ) {
            Text(
                text = "login",
                modifier = Modifier.padding(horizontal = 24.dp)
            )
        }
    }
}