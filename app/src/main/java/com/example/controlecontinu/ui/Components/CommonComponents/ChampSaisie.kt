package com.example.controlecontinu.ui.Components.CommonComponents

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.controlecontinu.ui.theme.couleurBordureChamps
import com.example.controlecontinu.ui.theme.couleurFond
import com.example.controlecontinu.ui.theme.couleurPrincipale
import com.example.controlecontinu.ui.theme.couleurRouge
import com.example.controlecontinu.ui.theme.couleurTextePrincipal

@Composable
fun ChampSaisie(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    enabled: Boolean = true,
    readOnly: Boolean = false,
    isError: Boolean = false,
    supportingText: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    trailingIcon: @Composable (() -> Unit)? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        readOnly = readOnly,
        isError = isError,
        label = { Text(text = label) },
        placeholder = if (placeholder.isNotEmpty()) {
            { Text(text = placeholder) }
        } else {
            null
        },
        supportingText = supportingText?.let { text ->
            { Text(text = text) }
        },
        shape = RoundedCornerShape(10.dp),
        singleLine = true,
        keyboardOptions = keyboardOptions,
        visualTransformation = visualTransformation,
        trailingIcon = trailingIcon,
        textStyle = LocalTextStyle.current.copy(
            color = couleurTextePrincipal,
            fontWeight = FontWeight.SemiBold
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = couleurPrincipale,
            unfocusedBorderColor = couleurBordureChamps,
            errorBorderColor = couleurRouge,
            focusedLabelColor = couleurPrincipale,
            unfocusedLabelColor = couleurTextePrincipal.copy(alpha = 0.6f),
            errorLabelColor = couleurRouge,
            cursorColor = couleurPrincipale,
            focusedContainerColor = couleurFond,
            unfocusedContainerColor = couleurFond,
            disabledContainerColor = couleurFond.copy(alpha = 0.7f),
            focusedTextColor = couleurTextePrincipal,
            unfocusedTextColor = couleurTextePrincipal
        )
    )
}

@Preview(showBackground = true)
@Composable
fun ChampSaisiePreview() {
    ChampSaisie(
        value = "1500",
        onValueChange = {},
        label = "Montant (F)"
    )
}