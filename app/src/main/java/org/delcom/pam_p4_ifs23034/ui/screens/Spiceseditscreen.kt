package org.delcom.pam_p4_ifs23034.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import okhttp3.MultipartBody
import org.delcom.pam_p4_ifs23034.R
import org.delcom.pam_p4_ifs23034.helper.AlertHelper
import org.delcom.pam_p4_ifs23034.helper.AlertState
import org.delcom.pam_p4_ifs23034.helper.AlertType
import org.delcom.pam_p4_ifs23034.helper.ConstHelper
import org.delcom.pam_p4_ifs23034.helper.RouteHelper
import org.delcom.pam_p4_ifs23034.helper.SuspendHelper
import org.delcom.pam_p4_ifs23034.helper.ToolsHelper
import org.delcom.pam_p4_ifs23034.helper.ToolsHelper.toRequestBodyText
import org.delcom.pam_p4_ifs23034.helper.ToolsHelper.uriToMultipart
import org.delcom.pam_p4_ifs23034.network.spices.data.ResponseSpiceData
import org.delcom.pam_p4_ifs23034.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23034.ui.components.LoadingUI
import org.delcom.pam_p4_ifs23034.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceActionUIState
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceUIState
import org.delcom.pam_p4_ifs23034.ui.viewmodels.SpiceViewModel

@Composable
fun SpicesEditScreen(
    navController: NavHostController,
    snackbarHost: SnackbarHostState,
    spiceViewModel: SpiceViewModel,
    spiceId: String
) {
    val uiState by spiceViewModel.uiState.collectAsState()
    var isLoading by remember { mutableStateOf(false) }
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
                isLoading = false
            }
        }
    }

    fun onSave(context: Context, nama: String, jenis: String, file: Uri?) {
        isLoading = true
        val filePart: MultipartBody.Part? = file?.let { uriToMultipart(context, it, "file") }
        spiceViewModel.putSpice(
            spiceId = spiceId,
            nama = nama.toRequestBodyText(),
            jenis = jenis.toRequestBodyText(),
            file = filePart
        )
    }

    LaunchedEffect(uiState.spiceAction) {
        when (val state = uiState.spiceAction) {
            is SpiceActionUIState.Success -> {
                SuspendHelper.showSnackBar(snackbarHost, SuspendHelper.SnackBarType.SUCCESS, state.message)
                RouteHelper.to(
                    navController,
                    ConstHelper.RouteNames.SpicesDetail.path.replace("{spiceId}", spiceId),
                    popUpTo = ConstHelper.RouteNames.SpicesDetail.path.replace("{spiceId}", spiceId),
                    removeBackStack = true
                )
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

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(navController = navController, title = "Ubah Rempah", showBackButton = true)
        Box(modifier = Modifier.weight(1f)) {
            SpicesEditUI(spice = spice!!, onSave = ::onSave)
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun SpicesEditUI(spice: ResponseSpiceData, onSave: (Context, String, String, Uri?) -> Unit) {
    val alertState = remember { mutableStateOf(AlertState()) }
    var dataFile by remember { mutableStateOf<Uri?>(null) }
    var dataNama by remember { mutableStateOf(spice.nama) }
    var dataJenis by remember { mutableStateOf(spice.jenis) }
    val context = LocalContext.current

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
        dataFile = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .size(150.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .clickable {
                        imagePicker.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                    },
                contentAlignment = Alignment.Center
            ) {
                if (dataFile != null) {
                    AsyncImage(
                        model = dataFile,
                        contentDescription = "Gambar Rempah",
                        placeholder = painterResource(R.drawable.img_placeholder),
                        error = painterResource(R.drawable.img_placeholder),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    AsyncImage(
                        model = ToolsHelper.getSpiceImageUrl(spice.id),
                        contentDescription = "Gambar Rempah",
                        placeholder = painterResource(R.drawable.img_placeholder),
                        error = painterResource(R.drawable.img_placeholder),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Tap untuk mengganti gambar", style = MaterialTheme.typography.bodySmall)
        }

        OutlinedTextField(
            value = dataNama,
            onValueChange = { dataNama = it },
            label = { Text("Nama Rempah") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = dataJenis,
            onValueChange = { dataJenis = it },
            label = { Text("Jenis Rempah") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(64.dp))
    }

    Box(modifier = Modifier.fillMaxSize()) {
        FloatingActionButton(
            onClick = {
                when {
                    dataNama.isEmpty() -> AlertHelper.show(alertState, AlertType.ERROR, "Nama rempah tidak boleh kosong!")
                    dataJenis.isEmpty() -> AlertHelper.show(alertState, AlertType.ERROR, "Jenis rempah tidak boleh kosong!")
                    else -> onSave(context, dataNama, dataJenis, dataFile)
                }
            },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Icon(Icons.Default.Save, contentDescription = "Simpan")
        }
    }

    if (alertState.value.isVisible) {
        AlertDialog(
            onDismissRequest = { AlertHelper.dismiss(alertState) },
            title = { Text(alertState.value.type.title) },
            text = { Text(alertState.value.message) },
            confirmButton = {
                TextButton(onClick = { AlertHelper.dismiss(alertState) }) { Text("OK") }
            }
        )
    }
}