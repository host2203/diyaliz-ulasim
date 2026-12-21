package com.pigasor.diyalizulasim.ui

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

// Kalıcı silme öncesi açık onay ister; silinen kayıt geri getirilemez.
@Composable
fun SilmeOnayDiyalogu(
    neSilinecek: String,
    onOnayla: () -> Unit,
    onVazgec: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onVazgec,
        title = { Text("Kalıcı olarak silinsin mi?") },
        text = { Text("$neSilinecek silinecek. Bu işlem geri alınamaz.") },
        confirmButton = {
            TextButton(onClick = onOnayla) {
                Text("Sil", color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = onVazgec) { Text("Vazgeç") }
        }
    )
} // SilmeOnayDiyalogu: koordinatörün tüm silme işlemlerinde ortak onay penceresi.
