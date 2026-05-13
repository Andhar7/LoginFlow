package com.gurudev.loginflow.components


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.gurudev.loginflow.ui.theme.Purple40
import com.gurudev.loginflow.ui.theme.Purple80
import com.gurudev.loginflow.ui.theme.PurpleGrey40

@Composable
fun NormalTextComponent(value: String){
    Text(
        text = value,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 42.dp)
            .padding(top = 24.dp),
        style = TextStyle(
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            fontStyle = FontStyle.Normal
        ),
        color = Purple40,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun HeaderTextComponent(value: String){
    Text(
        text = value,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn()
            .padding(bottom = 21.dp),
        style = TextStyle(
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Normal
        ),
        color = Purple40,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun MyTextField(labelValue: String, imageVector: ImageVector) {
    val textValue = remember {
        mutableStateOf("")
    }

    OutlinedTextField(
        value = textValue.value,
        onValueChange = {
            textValue.value = it
        },
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                RoundedCornerShape(4.dp)
            ),
        label = {
            Text(text = labelValue)
        },
        colors = TextFieldDefaults.colors(
            focusedTextColor = Purple80,
            focusedLabelColor = PurpleGrey40,
            cursorColor = Color.Cyan,
        ),
        keyboardOptions = KeyboardOptions.Default,
        leadingIcon = {
            Icon(
                imageVector = imageVector,
                contentDescription = null
            )
        }
    )
}

@Preview
@Composable
fun PreviewOfSignUpScreen(){
     Column(modifier = Modifier.padding(18.dp)) {
         NormalTextComponent("Hey there")
         HeaderTextComponent(value = "Create an account")
         MyTextField("your name", Icons.Default.Person)
     }
}

















