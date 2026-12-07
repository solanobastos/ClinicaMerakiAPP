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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.CircularProgressIndicator
import com.example.clinicamerakiapp.data.ClimaResposta
import com.example.clinicamerakiapp.data.RetrofitClima

fun descricaoClima(codigo: Int): String {
    return when (codigo) {
        0 -> "Céu limpo"
        1, 2 -> "Parcialmente nublado"
        3 -> "Nublado"
        45, 48 -> "Neblina"
        51, 53, 55 -> "Garoa"
        61, 63, 65 -> "Chuva"
        71, 73, 75 -> "Neve"
        80, 81, 82 -> "Pancadas de chuva"
        95 -> "Trovoadas"
        else -> "Condição climática não identificada"
    }
}

@Composable
fun ResumoScreen(
    statusAtendimentos: List<String>
) {

    var clima by remember {
        mutableStateOf<ClimaResposta?>(null)
    }

    var carregandoClima by remember {
        mutableStateOf(true)
    }

    var erroClima by remember {
        mutableStateOf<String?>(null)
    }

    val realizados = statusAtendimentos.count { it == "Realizado" }
    val faltas = statusAtendimentos.count { it == "Falta" }
    val cancelados = statusAtendimentos.count { it == "Cancelado" }
    val pendentes = statusAtendimentos.count { it == "Pendente" }

    LaunchedEffect(Unit) {

        carregandoClima = true
        erroClima = null

        try {

            clima = RetrofitClima.api.buscarClima(
                latitude = -30.0346,
                longitude = -51.2177
            )

        } catch (e: Exception) {

            erroClima = "Não foi possível carregar o clima."

        } finally {

            carregandoClima = false
        }
    }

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

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "Clima agora",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Canoas - RS",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                when {

                    carregandoClima -> {

                        CircularProgressIndicator()

                        Text(
                            text = "Carregando clima...",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    erroClima != null -> {

                        Text(
                            text = erroClima ?: "Erro ao carregar o clima.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    clima != null -> {

                        val climaAtual = clima!!.current

                        Text(
                            text = "${climaAtual.temperature_2m} °C",
                            style = MaterialTheme.typography.headlineMedium
                        )

                        Text(
                            text = descricaoClima(climaAtual.weather_code),
                            style = MaterialTheme.typography.titleSmall
                        )

                        Text(
                            text = "Sensação térmica: ${climaAtual.apparent_temperature} °C",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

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