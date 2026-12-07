package com.example.clinicamerakiapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.clinicamerakiapp.data.AtendimentoEntity
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.material3.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import kotlinx.coroutines.launch
import androidx.compose.material3.CardDefaults
import com.example.clinicamerakiapp.ui.theme.MerakiSurfaceVariant
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.unit.dp

@Composable
fun EvolucaoScreen(
    atendimento: AtendimentoEntity,
    evolucao: String,
    status: String,
) {

    val corStatus = when (status) {
        "Realizado" -> MaterialTheme.colorScheme.tertiary
        "Pendente" -> MaterialTheme.colorScheme.secondary
        "Falta" -> MaterialTheme.colorScheme.error
        "Cancelado" -> MaterialTheme.colorScheme.errorContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    val corTextoStatus = when (status) {
        "Realizado" -> MaterialTheme.colorScheme.onTertiary
        "Pendente" -> MaterialTheme.colorScheme.onSecondary
        "Falta" -> MaterialTheme.colorScheme.onError
        "Cancelado" -> MaterialTheme.colorScheme.onErrorContainer
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    // variavel da foto
    var fotoBitmap by remember {
        mutableStateOf<Bitmap?>(null)
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    // variavel para acessar a camera do android
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->

        if (bitmap != null) {
            fotoBitmap = bitmap
        } else {
            scope.launch {
                snackbarHostState.showSnackbar(
                    "Foto não registrada."
                )
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // DADOS DO ATENDIMENTO
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = atendimento.paciente,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Text(
                            text = atendimento.horario,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Text(
                        text = atendimento.especialidade,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )

                    Surface(
                        color = corStatus,
                        shape = MaterialTheme.shapes.small
                    ) {

                        Text(
                            text = status,
                            color = corTextoStatus,
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(
                                horizontal = 12.dp,
                                vertical = 6.dp
                            )
                        )
                    }
                }
            }

            HorizontalDivider()

            // EVOLUÇÃO
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Evolução do atendimento",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = evolucao.ifBlank {
                        "Nenhuma evolução registrada."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            HorizontalDivider()

            // REGISTRO DA SESSÃO
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Registro da sessão",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Você pode registrar uma foto opcional relacionada ao atendimento.",
                    style = MaterialTheme.typography.bodyMedium
                )

                Button(
                    onClick = {
                        cameraLauncher.launch(null)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Registrar foto")
                }

                if (fotoBitmap != null) {

                    Image(
                        bitmap = fotoBitmap!!.asImageBitmap(),
                        contentDescription = "Foto registrada na sessão",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}