package org.delcom.pam_p4_ifs23034.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import org.delcom.pam_p4_ifs23034.R
import org.delcom.pam_p4_ifs23034.helper.ConstHelper
import org.delcom.pam_p4_ifs23034.helper.RouteHelper
import org.delcom.pam_p4_ifs23034.helper.SuspendHelper
import org.delcom.pam_p4_ifs23034.helper.ToolsHelper
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceData
import org.delcom.pam_p4_ifs23034.ui.components.*
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceActionUIState
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceUIState
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceViewModel

@Composable
fun SpicesDetailScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    spiceViewModel: SpiceViewModel,
    spiceId: String
) {
    val uiState by spiceViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
    var isConfirmDelete by remember { mutableStateOf(false) }
    var spice by remember { mutableStateOf<ResponseSpiceData?>(null) }

    LaunchedEffect(Unit) {
        isLoading = true
        uiState.spiceAction = SpiceActionUIState.Loading
        uiState.spice = SpiceUIState.Loading
        spiceViewModel.getSpiceById(spiceId)
    }

    LaunchedEffect(uiState.spice) {
        if (uiState.spice !is SpiceUIState.Loading) {
            if (uiState.spice is SpiceUIState.Success) {
                spice = (uiState.spice as SpiceUIState.Success).data
                isLoading = false
            } else {
                RouteHelper.back(navController)
            }
        }
    }

    LaunchedEffect(uiState.spiceAction) {
        when (val state = uiState.spiceAction) {
            is SpiceActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, state.message)
                RouteHelper.to(navController, ConstHelper.RouteNames.Spices.path, true)
                isLoading = false
            }
            is SpiceActionUIState.Error -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.ERROR, state.message)
                isLoading = false
            }
            else -> {}
        }
    }

    if (isLoading || spice == null) { LoadingUI(); return }

    val menuItems = listOf(
        TopAppBarMenuItem(text = "Ubah Data", icon = Icons.Filled.Edit, onClick = {
            RouteHelper.to(navController, ConstHelper.RouteNames.SpicesEdit.path.replace("{spiceId}", spice!!.id))
        }),
        TopAppBarMenuItem(text = "Hapus Data", icon = Icons.Filled.Delete, onClick = {
            isConfirmDelete = true
        }, isDestructive = true)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(
            navController = navController,
            title = spice!!.nama,
            showBackButton = true,
            customMenuItems = menuItems
        )
        Box(modifier = Modifier.weight(1f)) {
            SpicesDetailUI(spice = spice!!)
            BottomDialog(
                type = BottomDialogType.ERROR,
                show = isConfirmDelete,
                onDismiss = { isConfirmDelete = false },
                title = "Konfirmasi Hapus",
                message = "Apakah Anda yakin ingin menghapus rempah ini?",
                confirmText = "Ya, Hapus",
                onConfirm = {
                    isLoading = true
                    spiceViewModel.deleteSpice(spiceId)
                },
                cancelText = "Batal",
                destructiveAction = true
            )
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun SpicesDetailUI(spice: ResponseSpiceData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Gambar
        AsyncImage(
            model = ToolsHelper.getSpiceImageUrl(spice.id),
            contentDescription = spice.nama,
            placeholder = painterResource(R.drawable.img_placeholder),
            error = painterResource(R.drawable.img_placeholder),
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Fit
        )

        Text(
            text = spice.nama,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        // Badge jenis
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.primaryContainer
        ) {
            Text(
                text = "🌿 ${spice.jenis}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Jenis Rempah", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                Text(spice.jenis, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}