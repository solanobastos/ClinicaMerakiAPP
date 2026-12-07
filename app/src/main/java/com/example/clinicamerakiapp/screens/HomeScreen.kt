package com.example.clinicamerakiapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import com.example.clinicamerakiapp.data.AtendimentoEntity
import kotlinx.coroutines.launch
import kotlin.text.isNotBlank
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.CardDefaults
import com.example.clinicamerakiapp.ui.theme.MerakiSurfaceVariant
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon

fun mensagemDoStatus(status: String): String {
        return when (status) {
            "Realizado" -> "Atendimento realizado"
            "Falta" -> "Paciente não compareceu"
            "Cancelado" -> "Atendimento cancelado"
            "Pendente" -> "Aguardando evolução"
            else -> "Status desconhecido"
        }
    }
@Composable
fun StatusButton(
    texto: String,
    selecionado: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (selecionado) {
        Button(
            onClick = onClick,
            modifier = modifier
        ) {
            Text(texto)
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            modifier = modifier
        ) {
            Text(texto)
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class) // Scaffold em TopAppBar api experimental
@Composable
fun HomeScreen(
    atendimentos: List<AtendimentoEntity>, // lista recebida pelo Flow
    statusAtendimentos: List<String>,
    evolucoes: List<String>,
    onStatusChange: (Int, String) -> Unit,
    onEvolucaoChange: (Int, String) -> Unit,
    onVerEvolucaoClick: (Int) -> Unit
) {

    var deslocamentoDia by rememberSaveable {
        mutableStateOf(0)
    }

    val textoDia = when (deslocamentoDia) {
        0 -> "Hoje"
        1 -> "Amanhã"
        -1 -> "Ontem"
        else -> if (deslocamentoDia > 0) {
            "+$deslocamentoDia dias"
        } else {
            "$deslocamentoDia dias"
        }
    }

    var atendimentoSelecionado by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    var textoEvolucao by rememberSaveable {
        mutableStateOf("")
    }

    val scope = rememberCoroutineScope()
    // saír do teclado
    val keyboardController = LocalSoftwareKeyboardController.current
    // Perder o foco do teclado
    val focusManager = LocalFocusManager.current

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(0.dp)
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "Atendimentos do dia",
                    style = MaterialTheme.typography.titleLarge
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    IconButton(
                        onClick = {
                            deslocamentoDia--
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Dia anterior"
                        )
                    }

                    Text(
                        text = textoDia,
                        style = MaterialTheme.typography.titleMedium
                    )

                    IconButton(
                        onClick = {
                            deslocamentoDia++
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = "Próximo dia"
                        )
                    }
                }

                Text(
                    text = "${atendimentos.size} atendimentos agendados",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (deslocamentoDia == 0) {

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {

                        itemsIndexed(atendimentos) { index, atendimento ->

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(
                                    containerColor = MerakiSurfaceVariant
                                )
                            ) {

                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {

                                        Column(
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {

                                            Text(
                                                text = atendimento.paciente,
                                                style = MaterialTheme.typography.titleLarge
                                            )

                                            Text(
                                                text = atendimento.especialidade,
                                                style = MaterialTheme.typography.bodyMedium
                                            )
                                        }

                                        Text(
                                            text = atendimento.horario,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    val statusAtual = statusAtendimentos[index]

                                    val corStatus = when (statusAtual) {
                                        "Realizado" -> MaterialTheme.colorScheme.tertiary
                                        "Pendente" -> MaterialTheme.colorScheme.secondary
                                        "Falta" -> MaterialTheme.colorScheme.error
                                        "Cancelado" -> MaterialTheme.colorScheme.errorContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }

                                    val corTextoStatus = when (statusAtual) {
                                        "Realizado" -> MaterialTheme.colorScheme.onTertiary
                                        "Pendente" -> MaterialTheme.colorScheme.onSecondary
                                        "Falta" -> MaterialTheme.colorScheme.onError
                                        "Cancelado" -> MaterialTheme.colorScheme.onErrorContainer
                                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                                    }

                                    Surface(
                                        color = corStatus,
                                        shape = MaterialTheme.shapes.small
                                    ) {
                                        Text(
                                            text = statusAtual,
                                            color = corTextoStatus,
                                            style = MaterialTheme.typography.labelLarge,
                                            modifier = Modifier.padding(
                                                horizontal = 12.dp,
                                                vertical = 6.dp
                                            )
                                        )
                                    }

                                    Text(
                                        text = mensagemDoStatus(statusAtual),
                                        style = MaterialTheme.typography.bodyMedium
                                    )

                                    Button(
                                        onClick = {
                                            atendimentoSelecionado = index
                                            textoEvolucao = ""
                                        },
                                        enabled = evolucoes[index].isBlank(),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            if (evolucoes[index].isBlank()) {
                                                "Lançar evolução"
                                            } else {
                                                "Evolução lançada"
                                            }
                                        )
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            onVerEvolucaoClick(index)
                                        },
                                        enabled = evolucoes[index].isNotBlank(),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text("Ver evolução")
                                    }

                                    HorizontalDivider(
                                        color = MaterialTheme.colorScheme.outlineVariant
                                    )

                                    Text(
                                        text = "Atualizar status",
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {

                                        StatusButton(
                                            texto = "Realizado",
                                            selecionado = statusAtual == "Realizado",
                                            onClick = {
                                                onStatusChange(index, "Realizado")

                                                scope.launch {
                                                    snackbarHostState.currentSnackbarData?.dismiss()
                                                    snackbarHostState.showSnackbar(
                                                        "Status atualizado para Realizado"
                                                    )
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        )

                                        StatusButton(
                                            texto = "Falta",
                                            selecionado = statusAtual == "Falta",
                                            onClick = {
                                                onStatusChange(index, "Falta")

                                                scope.launch {
                                                    snackbarHostState.currentSnackbarData?.dismiss()
                                                    snackbarHostState.showSnackbar(
                                                        "Status atualizado para Falta"
                                                    )
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {

                                        StatusButton(
                                            texto = "Cancelado",
                                            selecionado = statusAtual == "Cancelado",
                                            onClick = {
                                                onStatusChange(index, "Cancelado")

                                                scope.launch {
                                                    snackbarHostState.currentSnackbarData?.dismiss()
                                                    snackbarHostState.showSnackbar(
                                                        "Status atualizado para Cancelado"
                                                    )
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        )

                                        StatusButton(
                                            texto = "Pendente",
                                            selecionado = statusAtual == "Pendente",
                                            onClick = {
                                                onStatusChange(index, "Pendente")

                                                scope.launch {
                                                    snackbarHostState.currentSnackbarData?.dismiss()
                                                    snackbarHostState.showSnackbar(
                                                        "Status atualizado para Pendente"
                                                    )
                                                }
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }
                    }

                } else {

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MerakiSurfaceVariant
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Text(
                                text = "Nenhum atendimento para este dia.",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Navegue para outro dia para consultar os atendimentos.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(16.dp)
            )

        }

    if (atendimentoSelecionado != null) {

        val index = atendimentoSelecionado!!

        AlertDialog(
            onDismissRequest = {
                atendimentoSelecionado = null
                textoEvolucao = ""
            },

            title = {
                Text("Lançar evolução")
            },

            text = {
                OutlinedTextField(
                    value = textoEvolucao,
                    onValueChange = { novoTexto ->
                        textoEvolucao = novoTexto
                    },
                    label = {
                        Text("Evolução do atendimento")
                    },
                    placeholder = {
                        Text("Digite o registro da sessão")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    isError = textoEvolucao.isNotBlank() &&
                            textoEvolucao.length < 10,
                    supportingText = {
                        if (
                            textoEvolucao.isNotBlank() &&
                            textoEvolucao.length < 10
                        ) {
                            Text("Digite pelo menos 10 caracteres.")
                        }
                    }
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        onEvolucaoChange(
                            index,
                            textoEvolucao
                        )

                        atendimentoSelecionado = null
                        textoEvolucao = ""

                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "Evolução salva com sucesso"
                            )
                        }
                    },
                    enabled = textoEvolucao.length >= 10
                ) {
                    Text("Salvar")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        atendimentoSelecionado = null
                        textoEvolucao = ""
                    }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
    }