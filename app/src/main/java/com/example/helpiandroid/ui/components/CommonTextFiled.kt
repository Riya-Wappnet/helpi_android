import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.helpiandroid.ui.theme.backgroundColor
import com.example.helpiandroid.ui.theme.borderColor

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,

    placeholder: String = "",
    label: String? = null,
    error: String? = null,

    enabled: Boolean = true,
    singleLine: Boolean = true,

    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,

    leadingIcon: (@Composable () -> Unit)? = null,
    trailingIcon: (@Composable () -> Unit)? = null,

    isPassword: Boolean = false
) {

    val interactionSource = remember { MutableInteractionSource() }
    val isFocused = interactionSource.collectIsFocusedAsState().value

    var passwordVisible by remember { mutableStateOf(false) }

    val visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation()
    else VisualTransformation.None

    val borderColorDynamic = when {
        error != null -> MaterialTheme.colorScheme.error
        isFocused -> MaterialTheme.colorScheme.primary
        else -> borderColor
    }

    val borderWidth =  1.dp

    Column(modifier = modifier.fillMaxWidth()) {

        // 🔤 Label
        if (label != null) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(bottom = 4.dp)
            )
        }

        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            singleLine = singleLine,
            interactionSource = interactionSource,
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,

            modifier = Modifier.fillMaxWidth(),

            decorationBox = { innerTextField ->

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(backgroundColor)
                        .border(
                            borderWidth, borderColorDynamic, RoundedCornerShape(8.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 12.dp).defaultMinSize(minHeight = 26.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // 🔹 Leading Icon
                    if (leadingIcon != null) {
                        leadingIcon()
                        Spacer(modifier = Modifier.width(8.dp))
                    }

                    Box(modifier = Modifier.weight(1f)) {

                        // 🔸 Placeholder
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                            )
                        }

                        innerTextField()
                    }

                    // 🔹 Password Toggle OR Custom Trailing Icon
                    when {
                        isPassword -> {
                            Text(
                                text = if (passwordVisible) "Hide" else "Show",
                                modifier = Modifier.padding(start = 8.dp).clickable {
                                        passwordVisible = !passwordVisible
                                    },
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        trailingIcon != null -> {
                            Spacer(modifier = Modifier.width(8.dp))
                            trailingIcon()
                        }
                    }
                }
            })

        // 🔴 Error Text
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp, start = 4.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CommonTextFiledPreview() {
    AppTextField(
        value = "", onValueChange = {}, placeholder = "Enter text here"
    )
}