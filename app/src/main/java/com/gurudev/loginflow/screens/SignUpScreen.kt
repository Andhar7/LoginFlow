package com.gurudev.loginflow.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.gurudev.loginflow.components.HeaderTextComponent
import com.gurudev.loginflow.components.MyTextField
import com.gurudev.loginflow.components.NormalTextComponent


@Composable
fun SignUpScreen() {
    Surface(
        color = Color.Cyan,
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
        ) {
            NormalTextComponent(value = "Hey there,")
            HeaderTextComponent(value = "Create an account")
            MyTextField(labelValue = "first name", imageVector = Icons.Default.Person)
            MyTextField(labelValue = "last name", imageVector = Icons.Default.Person)
            MyTextField(labelValue = "email", imageVector = Icons.Default.Email)
        }
    }
}

@Preview
@Composable
fun PreviewOfSignUpScreen(){
    SignUpScreen()
}