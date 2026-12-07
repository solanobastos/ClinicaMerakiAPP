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

@Composable
fun EvolucaoScreen(
    atendimento: AtendimentoEntity,
    evolucao: String,
    status: String,
) {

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

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MerakiSurfaceVariant
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Text(
                        text = atendimento.paciente,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "${atendimento.horario} • ${atendimento.especialidade}",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    AssistChip(
                        onClick = {},
                        label = {
                            Text("Status: $status")
                        }
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Evolução",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = if (evolucao.isBlank()) {
                            "Nenhuma evolução registrada."
                        } else {
                            evolucao
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Registro da sessão",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Você pode registrar uma foto opcional do seu atendimento junto ao paciente.",
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Button(
                        onClick = {
                            cameraLauncher.launch(null)
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (fotoBitmap == null) {
                                "Registrar foto"
                            } else {
                                "Tirar outra foto"
                            }
                        )
                    }

                    if (fotoBitmap != null) {

                        Text(
                            text = "Foto registrada",
                            style = MaterialTheme.typography.titleMedium
                        )

                        Image(
                            bitmap = fotoBitmap!!.asImageBitmap(),
                            contentDescription = "Foto registrada no atendimento",
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter)
        )
    }
}