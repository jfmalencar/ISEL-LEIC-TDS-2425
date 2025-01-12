package isel.leic.tds.checkers.ui.alertdialogs


import androidx.compose.material.*
import isel.leic.tds.checkers.model.Name
import androidx.compose.runtime.*
import isel.leic.tds.checkers.view_model.Action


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
