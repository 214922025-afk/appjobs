package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME
    ) {
        composable(AppRoutes.HOME) {
            HomeNavigationScreen(navController)
        }

        composable(AppRoutes.LOGIN) {
            LoginScreen()
        }

        composable(AppRoutes.CANDIDATE_OPTIONS) {
            OptionsScreen()
        }

        composable(AppRoutes.RESUME) {
            ResumeScreen()
        }

        composable(AppRoutes.CANDIDATE_AREA) {
            CandidateAreaScreen()
        }

        composable(AppRoutes.COMPANY_OPTIONS) {
            CompanyOptionsScreen()
        }

        composable(AppRoutes.CREATE_JOB) {
            CreateJobScreen()
        }

        composable(AppRoutes.COMPANY_JOBS) {
            CompanyJobsScreen()
        }

        composable(AppRoutes.CANDIDATES_FOR_JOB) {
            CandidatesForJobScreen()
        }
    }
}

@Composable
fun HomeNavigationScreen(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF4E342E))
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Navegação do App",
            fontSize = 30.sp,
            color = Color.White
        )

        Text(
            text = "Use esta tela para abrir rapidamente cada página",
            fontSize = 16.sp,
            color = Color(0xFFD7CCC8)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                NavigationButton("Login") {
                    navController.navigate(AppRoutes.LOGIN)
                }

                NavigationButton("Menu do Candidato") {
                    navController.navigate(AppRoutes.CANDIDATE_OPTIONS)
                }

                NavigationButton("Criar Currículo") {
                    navController.navigate(AppRoutes.RESUME)
                }

                NavigationButton("Área do Candidato") {
                    navController.navigate(AppRoutes.CANDIDATE_AREA)
                }

                NavigationButton("Menu da Empresa") {
                    navController.navigate(AppRoutes.COMPANY_OPTIONS)
                }

                NavigationButton("Criar Vaga") {
                    navController.navigate(AppRoutes.CREATE_JOB)
                }

                NavigationButton("Minhas Vagas") {
                    navController.navigate(AppRoutes.COMPANY_JOBS)
                }

                NavigationButton("Currículos Recebidos") {
                    navController.navigate(AppRoutes.CANDIDATES_FOR_JOB)
                }
            }
        }
    }
}

@Composable
fun NavigationButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF1B5E20),
            contentColor = Color.White
        )
    ) {
        Text(text = text)
    }
}