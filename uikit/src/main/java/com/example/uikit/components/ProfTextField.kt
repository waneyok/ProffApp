package com.example.uikit.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.uikit.R
import com.example.uikit.theme.Black
import com.example.uikit.theme.Error
import com.example.uikit.theme.Primary
import com.example.uikit.theme.ProfTextStyles

/**
 * Назначение: Инпут для текста
 * Дата: 17-12-26
 * Автор: Участник №11
 * @param value - значение
 * @param onValueChange - сохранение текста
 * @param placeholder - подсказка на фоне
 * @param errorMessage - сообщение при ошибке
 * @param modifier - внешние изменения
 * @param isPassword - для ввода пароля
 */
@Composable
fun ProfTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    errorMessage: String? = null,
    isPassword: Boolean = false

){
    var isPasswordVisible by remember { mutableStateOf(false) }
    Column(
        modifier = modifier
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder,
                    style = ProfTextStyles.textRegular.copy(
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        letterSpacing = 0.sp
                    ),
                    color = Black,
                    maxLines = 1,
                    textAlign = TextAlign.Left
                )
            },
            singleLine = true,
            isError = errorMessage != null,
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = if (isPassword && !isPasswordVisible) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                errorContainerColor = Color.Transparent,
                errorIndicatorColor = Error,
                focusedIndicatorColor = Primary,
                unfocusedIndicatorColor = Primary
            ),
            trailingIcon = {
                if(isPassword){
                    IconButton(
                        onClick = {isPasswordVisible = !isPasswordVisible}
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_visibility),
                            contentDescription = null,
                            tint = Black,
                            modifier = Modifier.size(12.dp, 8.dp)
                        )
                    }
                }
            }
        )
        if(errorMessage != null){
            Text(
                text = errorMessage,
                color = Error,
                style = ProfTextStyles.textRegular.copy(
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    letterSpacing = 0.sp
                ),
            )
        }
    }

}