package com.example.clinicamerakiapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.Surface
import androidx.compose.material3.CardDefaults
import com.example.clinicamerakiapp.ui.theme.MerakiSurfaceVariant

@Composable
fun ResumoScreen(
    statusAtendimentos: List<String>
) {

    val realizados = statusAtendimentos.count { it == "Realizado" }
    val faltas = statusAtendimentos.count { it == "Falta" }
    val cancelados = statusAtendimentos.count { it == "Cancelado" }
    val pendentes = statusAtendimentos.count { it == "Pendente" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Resumo do dia",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "${statusAtendimentos.size} atendimentos no total",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = "Acompanhe a situação dos atendimentos realizados hoje.",
            style = MaterialTheme.typography.bodyMedium
        )

        ResumoCard(
            titulo = "Realizados",
            quantidade = realizados,
            descricao = "Atendimentos concluídos",
            corDestaque = MaterialTheme.colorScheme.tertiary
        )

        ResumoCard(
            titulo = "Faltas",
            quantidade = faltas,
            descricao = "Pacientes que não compareceram",
            corDestaque = MaterialTheme.colorScheme.error
        )

        ResumoCard(
            titulo = "Cancelados",
            quantidade = cancelados,
            descricao = "Atendimentos cancelados",
            corDestaque = MaterialTheme.colorScheme.errorContainer
        )

        ResumoCard(
            titulo = "Pendentes",
            quantidade = pendentes,
            descricao = "Atendimentos aguardando registro",
            corDestaque = MaterialTheme.colorScheme.secondary
        )
    }
}

@Composable
fun ResumoCard(
    titulo: String,
    quantidade: Int,
    descricao: String,
    corDestaque: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MerakiSurfaceVariant
        )){
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Surface(
                    color = corDestaque,
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = quantidade.toString(),
                        modifier = Modifier.padding(
                            horizontal = 12.dp,
                            vertical = 8.dp
                        ),
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.Black
                    )
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = titulo,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = descricao,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}