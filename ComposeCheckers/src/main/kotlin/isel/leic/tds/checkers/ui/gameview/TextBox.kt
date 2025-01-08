package isel.leic.tds.checkers.ui.gameview

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

@Composable
fun TextBox(
    name: String,
    boxModifier: Modifier = Modifier,
    textModifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
    ) {
    val boxMod = onClick?.let { boxModifier.clickable(onClick = it) } ?: boxModifier
    if (name.isBlank()) {
        Box(modifier = boxMod)
    }
    else {
        Box(
            modifier = boxMod,
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = name,
                color = Color.Black,
                modifier = textModifier,
                style = MaterialTheme.typography.h6,
                textAlign = TextAlign.Center,
            )
        }
    }
}