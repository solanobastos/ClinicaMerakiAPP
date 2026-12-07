package com.example.clinicamerakiapp.navigation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clinicamerakiapp.screens.ResumoScreen
import com.example.clinicamerakiapp.model.Atendimento
import com.example.clinicamerakiapp.screens.HomeScreen
import com.example.clinicamerakiapp.screens.SobreScreen
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.clinicamerakiapp.screens.EvolucaoScreen
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.IconButton
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.clinicamerakiapp.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.example.clinicamerakiapp.data.lerUltimaAba
import com.example.clinicamerakiapp.data.salvarUltimaAba
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.clinicamerakiapp.data.BancoDeDados
import com.example.clinicamerakiapp.data.AtendimentoEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
) {

    val context = LocalContext.current

    val banco = remember {
        BancoDeDados.getDatabase(context)
    }

    val dao = remember {
        banco.atendimentoDao()
    }

    // variavel que retorna um Flow, fica escutando o banco e muda dinamicamente.
    val atendimentosBanco by remember {
        dao.listarTodos()
    }.collectAsState(
        initial = emptyList()
    )

    val statusAtendimentos = atendimentosBanco.map {
        it.status
    }

    val evolucoes = atendimentosBanco.map {
        it.evolucao
    }
    val scope = rememberCoroutineScope()

    val ultimaAbaFlow = remember {
        lerUltimaAba(context)
    }

    val ultimaAba by ultimaAbaFlow.collectAsState(
        initial = "home"
    )

    val navController = rememberNavController()

    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val rotaAtual = navBackStackEntry.value?.destination?.route

    val tituloTela = when (rotaAtual) {
        "home" -> "Meus atendimentos"
        "resumo" -> "Resumo"
        "sobre" -> "Sobre"
        "evolucao/{id}" -> "Evolução do atendimento"
        else -> "ClinicaMerakiAPP"
    }

    LaunchedEffect(Unit) {

        if (dao.contarAtendimentos() == 0) {

            dao.inserir(
                AtendimentoEntity(
                    horario = "08:00",
                    paciente = "João",
                    especialidade = "Fonoaudiologia",
                    status = "Pendente",
                    evolucao = ""
                )
            )

            dao.inserir(
                AtendimentoEntity(
                    horario = "09:00",
                    paciente = "Maria",
                    especialidade = "Psicologia",
                    status = "Pendente",
                    evolucao = ""
                )
            )

            dao.inserir(
                AtendimentoEntity(
                    horario = "10:00",
                    paciente = "Pedro",
                    especialidade = "Terapia Ocupacional",
                    status = "Pendente",
                    evolucao = ""
                )
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = tituloTela,
                            modifier = Modifier.weight(1f)
                        )

                        Image(
                            painter = painterResource(
                                id = R.drawable.logo_meraki_horizontal
                            ),
                            contentDescription = "Clínica Meraki",
                            modifier = Modifier
                                .width(110.dp)
                                .height(36.dp)
                                .padding(end = 12.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                },

                navigationIcon = {
                    if (rotaAtual == "evolucao/{id}") {
                        IconButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Voltar"
                            )
                        }
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
                 },

        bottomBar = {

            if (rotaAtual != "evolucao/{id}") {

                NavigationBar {

                NavigationBarItem(
                    selected = rotaAtual == "home",
                    onClick = {
                        navController.navigate("home")
                        scope.launch {
                            salvarUltimaAba(context, "home")
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,

                        indicatorColor = MaterialTheme.colorScheme.primary.copy(
                            alpha = 0.12f
                        ),

                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home"
                        )
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = rotaAtual == "resumo",
                    onClick = {
                        navController.navigate("resumo")
                        scope.launch {
                            salvarUltimaAba(context, "resumo")
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,

                        indicatorColor = MaterialTheme.colorScheme.primary.copy(
                            alpha = 0.12f
                        ),

                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Assessment,
                            contentDescription = "Resumo"
                        )
                    },
                    label = {
                        Text("Resumo")
                    }
                )

                NavigationBarItem(
                    selected = rotaAtual == "sobre",
                    onClick = {
                        navController.navigate("sobre")
                        scope.launch {
                            salvarUltimaAba(context, "sobre")
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,

                        indicatorColor = MaterialTheme.colorScheme.primary.copy(
                            alpha = 0.12f
                        ),

                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = "Sobre"
                        )
                    },
                    label = {
                        Text("Sobre")
                    }
                )
            }
        }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("home") {

                HomeScreen(
                    atendimentos = atendimentosBanco,
                    statusAtendimentos = statusAtendimentos,
                    evolucoes = evolucoes,

                    onStatusChange = { index, novoStatus ->

                        val atendimento = atendimentosBanco.getOrNull(index)

                        if (atendimento != null) {
                            scope.launch {
                                dao.atualizar(
                                    atendimento.copy(
                                        status = novoStatus
                                    )
                                )
                            }
                        }
                    },

                    onEvolucaoChange = { index, novoTexto ->

                        val atendimento = atendimentosBanco.getOrNull(index)

                        if (atendimento != null) {
                            scope.launch {
                                dao.atualizar(
                                    atendimento.copy(
                                        evolucao = novoTexto,
                                        status = "Realizado"
                                    )
                                )
                            }
                        }
                    },

                    onVerEvolucaoClick = { index ->
                        navController.navigate("evolucao/$index")
                    }
                )
            }
            composable("resumo") {
                ResumoScreen(
                    statusAtendimentos = statusAtendimentos
                )
            }

            composable("sobre") {
                SobreScreen()
            }

            composable(
                route = "evolucao/{id}",
                arguments = listOf(
                    navArgument("id") {
                        type = NavType.IntType
                    }
                )
            ) { backStackEntry ->

                val id = backStackEntry.arguments?.getInt("id") ?: 0

                val atendimento = atendimentosBanco.getOrNull(id)

                if (atendimento != null) {

                    EvolucaoScreen(
                        atendimento = atendimento,
                        evolucao = atendimento.evolucao,
                        status = atendimento.status
                    )
                }
            }
    }
}
}