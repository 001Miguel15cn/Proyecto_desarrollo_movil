package com.example.proyecto_desarrollo_movil.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.domain.model.SampleGpus
import com.example.proyecto_desarrollo_movil.ui.theme.Proyecto_desarrollo_movilTheme

@Composable
fun GpuCard(
    gpu: Gpu,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(gpu.gpu, style = MaterialTheme.typography.titleLarge)
                Text("${gpu.vramGb} GB de VRAM", style = MaterialTheme.typography.bodyMedium)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Desde US$ %.2f por hora".format(gpu.onDemand.min),
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    "Mediana %.2f · Máx %.2f (US$/h)".format(gpu.onDemand.median, gpu.onDemand.max),
                    style = MaterialTheme.typography.bodySmall
                )
            }
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = if (isFavorite)
                        "Quitar ${gpu.gpu} de favoritas"
                    else
                        "Marcar ${gpu.gpu} como favorita"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun GpuCardPreview() {
    Proyecto_desarrollo_movilTheme {
        GpuCard(SampleGpus.list.first(), isFavorite = true, onToggleFavorite = {}, onClick = {})
    }
}
