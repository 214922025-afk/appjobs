package com.example.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val CreateJobBackground = Color(0xFF4E342E)
val CreateJobCardColor = Color(0xFFFFFFFF)
val CreateJobLightCard = Color(0xFFF7F7F7)
val CreateJobPrimaryGreen = Color(0xFF1B5E20)
val CreateJobTextDark = Color(0xFF2B2B2B)
val CreateJobTextGray = Color(0xFF9E9E9E)

@Composable
fun CreateJobScreen() {
    val tituloVaga = remember { mutableStateOf("") }
    val empresa = remember { mutableStateOf("") }
    val localizacao = remember { mutableStateOf("") }
    val tipoVaga = remember { mutableStateOf("") }
    val salario = remember { mutableStateOf("") }
    val descricao = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CreateJobBackground)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CreateJobCardColor
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                Text(
                    text = "Criar Vaga",
                    style = MaterialTheme.typography.headlineMedium,
                    color = CreateJobTextDark
                )

                Text(
                    text = "Preencha as informações da vaga e organize os requisitos por tags",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreateJobTextGray
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = tituloVaga.value,
                    onValueChange = { tituloVaga.value = it },
                    label = { Text("Título da vaga") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                OutlinedTextField(
                    value = empresa.value,
                    onValueChange = { empresa.value = it },
                    label = { Text("Nome da empresa") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                OutlinedTextField(
                    value = localizacao.value,
                    onValueChange = { localizacao.value = it },
                    label = { Text("Localização") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                OutlinedTextField(
                    value = tipoVaga.value,
                    onValueChange = { tipoVaga.value = it },
                    label = { Text("Tipo de vaga") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                OutlinedTextField(
                    value = salario.value,
                    onValueChange = { salario.value = it },
                    label = { Text("Salário") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                OutlinedTextField(
                    value = descricao.value,
                    onValueChange = { descricao.value = it },
                    label = { Text("Descrição da vaga") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White
                    )
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Requisitos por Tags",
                    style = MaterialTheme.typography.titleLarge,
                    color = CreateJobTextDark
                )

                Text(
                    text = "Use categorias e tags para definir o perfil ideal do candidato",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CreateJobTextGray
                )

                RequirementCategoryCard(
                    title = "Profissão",
                    exampleTags = listOf("Atendente", "Auxiliar Administrativo", "2+ anos")
                )

                RequirementCategoryCard(
                    title = "Formação",
                    exampleTags = listOf("Ensino Médio", "Técnico em Informática", "SENAI")
                )

                RequirementCategoryCard(
                    title = "Habilidades",
                    exampleTags = listOf("Excel", "Atendimento", "Organização")
                )

                RequirementCategoryCard(
                    title = "Idiomas",
                    exampleTags = listOf("Inglês Básico", "Espanhol Intermediário")
                )

                RequirementCategoryCard(
                    title = "Certificações",
                    exampleTags = listOf("Excel Avançado", "NR-10")
                )

                RequirementCategoryCard(
                    title = "Extras",
                    exampleTags = listOf("Disponibilidade de horário", "CNH B")
                )

                OutlinedButton(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null
                    )

                    Spacer(modifier = Modifier.height(0.dp))

                    Text("Criar nova categoria")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CreateJobPrimaryGreen,
                        contentColor = Color.White
                    )
                ) {
                    Text("Publicar Vaga")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun RequirementCategoryCard(
    title: String,
    exampleTags: List<String>
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CreateJobLightCard
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = CreateJobTextDark
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Tags desta categoria",
                style = MaterialTheme.typography.bodySmall,
                color = CreateJobTextGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column {
                exampleTags.forEach { tag ->
                    TagItem(tag)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { },
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = CreateJobPrimaryGreen,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )

                Text("Adicionar tag")
            }
        }
    }
}

@Composable
fun TagItem(text: String) {
    Card(
        modifier = Modifier.padding(end = 8.dp, bottom = 8.dp),
        shape = RoundedCornerShape(50.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F5E9)
        )
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            color = CreateJobPrimaryGreen,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}