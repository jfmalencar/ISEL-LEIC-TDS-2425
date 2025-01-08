package isel.leic.tds.checkers.ui.alertdialogs


import androidx.compose.material.*
import androidx.compose.runtime.*
import isel.leic.tds.checkers.model.Name


@Composable
fun StartGameNameEdit(
    onCancel: () -> Unit,
    onAction: (Name) -> Unit
) {
    var name by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = { },
        confirmButton = {
            TextButton(
                enabled = Name.isValid(name),
                onClick = {
                    onAction(Name(name))
            }) { Text("Start") }
        },
        dismissButton = {
            TextButton(onClick = onCancel) { Text("Cancel") }
        },
        text = {
            OutlinedTextField(
                value = name,
                label = { Text("Name") },
                onValueChange = { name = it }
            )
        },
        title = {
            Text("Game Name", style = MaterialTheme.typography.h6)
        }
    )
}

