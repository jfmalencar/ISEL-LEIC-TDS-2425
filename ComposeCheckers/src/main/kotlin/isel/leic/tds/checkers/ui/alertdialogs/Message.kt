package isel.leic.tds.checkers.ui.alertdialogs

import androidx.compose.material.*
import androidx.compose.runtime.*

@Composable
fun Message(text: String, onOk: () -> Unit) = AlertDialog(
    onDismissRequest = onOk,
    confirmButton = {
        TextButton(
            onClick = onOk
        ) { Text("OK") }
    },
    text = { Text(text) },
)
