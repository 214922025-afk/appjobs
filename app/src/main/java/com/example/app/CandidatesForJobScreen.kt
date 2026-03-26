package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val CandidatesBackground = Color(0xFF4E342E)
val CandidatesCardColor = Color(0xFFFFFFFF)
val CandidatesPrimaryGreen = Color(0xFF1B5E20)
val CandidatesTextGray = Color(0xFFBCAAA4)
val CandidatesTextDark = Color(0xFF2B2B2B)
val ResumeLineColor = Color(0xFFE7E7E7)
val ResumeTitleLineColor = Color(0xFFD7D7D7)
val ResumeTagColor = Color(0xFFE8F5E9)

@Composable
fun CandidatesForJobScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CandidatesBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp)
    ) {

        Text(
            text = "Currículos Recebidos",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Vaga: Auxiliar Administrativo",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = CandidatesTextGray
        )

        Spacer(modifier = Modifier.height(18.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
            ) {
                Text(
                    text = "Seleção por tags",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CandidatesTextDark
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Use filtros para encontrar o currículo ideal sem perder o formato visual de folha.",
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    color = Color(0xFF7A7A7A)
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(vertical = 14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null,
                        tint = CandidatesPrimaryGreen
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = "Abrir filtros",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium,
                        color = CandidatesPrimaryGreen
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Pré-visualizações",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Miniaturas dos currículos recebidos",
            fontSize = 14.sp,
            color = CandidatesTextGray
        )

        Spacer(modifier = Modifier.height(14.dp))

        repeat(3) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                repeat(3) {
                    MiniResumeCard(
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun MiniResumeCard(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.aspectRatio(0.70f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CandidatesCardColor
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .background(CandidatesPrimaryGreen, RoundedCornerShape(10.dp))
            )

            Spacer(modifier = Modifier.height(10.dp))

            MiniHeaderLine(0.82f)
            Spacer(modifier = Modifier.height(5.dp))
            MiniHeaderLine(0.58f)

            Spacer(modifier = Modifier.height(12.dp))

            MiniSection()
            MiniSection()
            MiniTagSection()

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(28.dp),
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CandidatesPrimaryGreen,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Abrir",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun MiniSection() {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.42f)
                .height(7.dp)
                .background(ResumeTitleLineColor, RoundedCornerShape(5.dp))
        )

        Spacer(modifier = Modifier.height(6.dp))

        MiniTextLine(1f)
        Spacer(modifier = Modifier.height(3.dp))
        MiniTextLine(0.84f)
        Spacer(modifier = Modifier.height(3.dp))
        MiniTextLine(0.68f)

        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun MiniTagSection() {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.38f)
                .height(7.dp)
                .background(ResumeTitleLineColor, RoundedCornerShape(5.dp))
        )

        Spacer(modifier = Modifier.height(6.dp))

        MiniTag()
        Spacer(modifier = Modifier.height(4.dp))
        MiniTag()
    }
}

@Composable
fun MiniHeaderLine(widthFraction: Float) {
    Box(
        modifier = Modifier
            .fillMaxWidth(widthFraction)
            .height(7.dp)
            .background(Color(0xFFDDDDDD), RoundedCornerShape(5.dp))
    )
}

@Composable
fun MiniTextLine(widthFraction: Float) {
    Box(
        modifier = Modifier
            .fillMaxWidth(widthFraction)
            .height(5.dp)
            .background(ResumeLineColor, RoundedCornerShape(4.dp))
    )
}

@Composable
fun MiniTag() {
    Box(
        modifier = Modifier
            .fillMaxWidth(0.56f)
            .height(12.dp)
            .background(ResumeTagColor, RoundedCornerShape(50.dp))
    )
}