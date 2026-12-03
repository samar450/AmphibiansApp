package com.example.amphibiansapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                AmphibiansApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AmphibiansApp(
    amphibianViewModel: AmphibianViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Amphibians") }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when {
                amphibianViewModel.isLoading -> {
                    CircularProgressIndicator()
                }

                amphibianViewModel.isError -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Failed to load amphibians")

                        Button(
                            onClick = {
                                amphibianViewModel.getAmphibians()
                            }
                        ) {
                            Text("Retry")
                        }
                    }
                }

                else -> {
                    AmphibianList(amphibianViewModel.amphibians)
                }
            }
        }
    }
}

@Composable
fun AmphibianList(amphibians: List<`Amphibian`>) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(amphibians) { amphibian ->
            AmphibianCard(amphibian)
        }
    }
}

@Composable
fun AmphibianCard(amphibian: `Amphibian`) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {

            Text(
                text = "${amphibian.name} (${amphibian.type})",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp)
            )

            AsyncImage(
                model = amphibian.imgSrc,
                contentDescription = amphibian.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )

            Text(
                text = amphibian.description,
                fontSize = 16.sp,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}