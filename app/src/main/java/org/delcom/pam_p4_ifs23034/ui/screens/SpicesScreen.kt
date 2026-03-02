package org.delcom.pam_p4_ifs23034.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23034.R
import org.delcom.pam_p4_ifs23034.helper.ConstHelper
import org.delcom.pam_p4_ifs23034.helper.RouteHelper
import org.delcom.pam_p4_ifs23034.helper.ToolsHelper
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceData
import org.delcom.pam_p4_ifs23034.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23034.ui.components.LoadingUI
import org.delcom.pam_p4_ifs23034.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23034.ui.theme.DelcomTheme
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceViewModel
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpicesUIState

@Composable
fun SpicesScreen(
    navController: NavHostController,
    spiceViewModel: SpiceViewModel
) {
    val uiState by spiceViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf(TextFieldValue("")) }
    var spices by remember { mutableStateOf<List<ResponseSpiceData>>(emptyList()) }

    fun fetchSpices() {
        isLoading = true
        spiceViewModel.getAllSpices(searchQuery.text.ifEmpty { null })
    }

    LaunchedEffect(Unit) { fetchSpices() }

    LaunchedEffect(uiState.spices) {
        if (uiState.spices !is SpicesUIState.Loading) {
            isLoading = false
            spices = if (uiState.spices is SpicesUIState.Success)
                (uiState.spices as SpicesUIState.Success).data
            else emptyList()
        }
    }

    if (isLoading) {
        LoadingUI()
        return
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(
            navController = navController,
            title = "Rempah",
            showBackButton = false,
            withSearch = true,
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            onSearchAction = { fetchSpices() }
        )
        Box(modifier = Modifier.weight(1f)) {
            SpicesUI(
                spices = spices,
                onOpen = { spiceId ->
                    RouteHelper.to(navController, "spices/$spiceId")
                }
            )
            Box(modifier = Modifier.fillMaxSize()) {
                FloatingActionButton(
                    onClick = { RouteHelper.to(navController, ConstHelper.RouteNames.SpicesAdd.path) },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(16.dp),
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Rempah")
                }
            }
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun SpicesUI(spices: List<ResponseSpiceData>, onOpen: (String) -> Unit) {
    if (spices.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Text(
                    text = "Tidak ada data rempah!",
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(spices) { spice ->
            SpiceItemUI(spice = spice, onOpen = onOpen)
        }
    }
}

@Composable
fun SpiceItemUI(spice: ResponseSpiceData, onOpen: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen(spice.id) },
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ToolsHelper.getSpiceImageUrl(spice.id),
                contentDescription = spice.nama,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                modifier = Modifier
                    .size(70.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = spice.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                ) {
                    Text(
                        text = spice.jenis,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSpicesUI() {
    DelcomTheme {
        SpicesUI(spices = emptyList(), onOpen = {})
    }
}