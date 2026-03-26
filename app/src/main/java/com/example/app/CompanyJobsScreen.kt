package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val CompanyJobsBackground = Color(0xFF4E342E)
val CompanyJobsCardColor = Color(0xFFFFFFFF)
val CompanyJobsLightCard = Color(0xFFF7F7F7)
val CompanyJobsPrimaryGreen = Color(0xFF1B5E20)
val CompanyJobsTextDark = Color(0xFF2B2B2B)
val CompanyJobsTextGray = Color(0xFF9E9E9E)

@Composable
fun CompanyJobsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CompanyJobsBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text(
            text = "Minhas Vagas",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Gerencie as vagas já criadas pela empresa",
            fontSize = 16.sp,
            color = Color(0xFFD7CCC8)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CompanyJobsCardColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Vagas Publicadas",
                    style = MaterialTheme.typography.titleLarge,
                    color = CompanyJobsTextDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Acompanhe, edite ou remova suas vagas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CompanyJobsTextGray
                )

                Spacer(modifier = Modifier.height(18.dp))

                JobCard(
                    title = "Auxiliar Administrativo",
                    company = "Empresa Exemplo",
                    status = "Ativa",
                    candidates = "12 candidatos"
                )

                Spacer(modifier = Modifier.height(14.dp))

                JobCard(
                    title = "Atendente",
                    company = "Empresa Exemplo",
                    status = "Ativa",
                    candidates = "5 candidatos"
                )

                Spacer(modifier = Modifier.height(14.dp))

                JobCard(
                    title = "Estágio em Suporte",
                    company = "Empresa Exemplo",
                    status = "Encerrada",
                    candidates = "3 candidatos"
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun JobCard(
    title: String,
    company: String,
    status: String,
    candidates: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CompanyJobsLightCard
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = CompanyJobsTextDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = company,
                style = MaterialTheme.typography.bodyMedium,
                color = CompanyJobsTextGray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Status: $status",
                style = MaterialTheme.typography.bodyMedium,
                color = CompanyJobsPrimaryGreen,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = candidates,
                style = MaterialTheme.typography.bodyMedium,
                color = CompanyJobsTextDark
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CompanyJobsPrimaryGreen,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Ver Detalhes")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text("Editar")
                }

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text("Excluir")
                }
            }
        }
    }
}