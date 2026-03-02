package org.delcom.pam_p4_ifs23034.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Nature
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import org.delcom.pam_p4_ifs23034.helper.ConstHelper
import org.delcom.pam_p4_ifs23034.helper.RouteHelper
import org.delcom.pam_p4_ifs23034.ui.components.BottomNavComponent
import org.delcom.pam_p4_ifs23034.ui.components.TopAppBarComponent
import org.delcom.pam_p4_ifs23034.ui.theme.DelcomTheme

@Composable
fun HomeScreen(
    navController: NavHostController,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
    ) {
        TopAppBarComponent(navController = navController, title = "Beranda", showBackButton = false)
        Box(modifier = Modifier.weight(1f)) {
            HomeUI(navController = navController)
        }
        BottomNavComponent(navController = navController)
    }
}

@Composable
fun HomeUI(navController: NavHostController? = null) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Hero Banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.primary,
                            MaterialTheme.colorScheme.tertiary
                        )
                    )
                )
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "🌿 Selamat Datang!",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Jelajahi tanaman & rempah nusantara yang kaya manfaat",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    repeat(4) { i ->
                        Text(text = listOf("🌱", "🌾", "🌶️", "🫚")[i], fontSize = 24.sp)
                    }
                }
            }
        }

        // Menu Grid
        Text(
            text = "Fitur Utama",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HomeMenuCard(
                modifier = Modifier.weight(1f),
                emoji = "🌿",
                title = "Tumbuhan",
                subtitle = "Kelola data tumbuhan",
                onClick = {
                    navController?.let {
                        RouteHelper.to(it, ConstHelper.RouteNames.Plants.path, true)
                    }
                }
            )
            HomeMenuCard(
                modifier = Modifier.weight(1f),
                emoji = "🌶️",
                title = "Rempah",
                subtitle = "Kelola data rempah",
                onClick = {
                    navController?.let {
                        RouteHelper.to(it, ConstHelper.RouteNames.Spices.path, true)
                    }
                }
            )
        }

        // Info Cards
        Text(
            text = "Fakta Menarik",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        FactCard(
            emoji = "🌿",
            title = "Tanaman Obat",
            desc = "Indonesia memiliki lebih dari 30.000 spesies tanaman, sekitar 9.600 di antaranya berkhasiat obat."
        )
        FactCard(
            emoji = "🌶️",
            title = "Rempah Nusantara",
            desc = "Indonesia adalah penghasil rempah terbesar di dunia, termasuk cengkeh, pala, dan lada."
        )
        FactCard(
            emoji = "🫚",
            title = "Manfaat Rempah",
            desc = "Banyak rempah memiliki sifat anti-inflamasi, antioksidan, dan antimikroba yang terbukti secara ilmiah."
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun HomeMenuCard(
    modifier: Modifier = Modifier,
    emoji: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = emoji, fontSize = 36.sp)
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun FactCard(emoji: String, title: String, desc: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(text = emoji, fontSize = 28.sp)
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = desc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHomeUI() {
    DelcomTheme {
        HomeUI()
    }
}