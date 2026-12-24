package id.rt001.portal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF17324D)
private val Blue = Color(0xFF2563A6)
private val Pale = Color(0xFFF3F6FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PortalApp() }
    }
}

data class PortalMenu(val title: String, val subtitle: String, val icon: ImageVector)

@Composable
fun PortalApp() {
    var selected by remember { mutableStateOf("Beranda") }
    val menus = listOf(
        PortalMenu("Pelayanan Surat", "Permohonan surat pengantar", Icons.Default.Description),
        PortalMenu("Laporan Uang Kas", "Ringkasan keuangan RT", Icons.Default.AccountBalanceWallet),
        PortalMenu("Rincian Iuran", "Informasi iuran warga", Icons.Default.ReceiptLong),
        PortalMenu("Papan Pengumuman", "Informasi terbaru warga", Icons.Default.Campaign),
        PortalMenu("Informasi Warga", "Data dan layanan warga", Icons.Default.Groups),
        PortalMenu("Kontak Pengurus", "Hubungi pengurus RT", Icons.Default.Call)
    )

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy,
            secondary = Blue,
            background = Pale,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Pale,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = selected == "Beranda",
                        onClick = { selected = "Beranda" },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("Beranda") }
                    )
                    NavigationBarItem(
                        selected = selected == "Layanan",
                        onClick = { selected = "Layanan" },
                        icon = { Icon(Icons.Default.Apps, contentDescription = null) },
                        label = { Text("Layanan") }
                    )
                    NavigationBarItem(
                        selected = selected == "Informasi",
                        onClick = { selected = "Informasi" },
                        icon = { Icon(Icons.Default.Notifications, contentDescription = null) },
                        label = { Text("Informasi") }
                    )
                }
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 18.dp)
            ) {
                Spacer(Modifier.height(22.dp))
                Text("PORTAL DIGITAL", color = Blue, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("RT 001 / RW 026", color = Navy, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Kavling Karang Jaya · Desa Karangsatria", color = Color(0xFF64748B), fontSize = 13.sp)
                Spacer(Modifier.height(20.dp))

                Card(
                    colors = CardDefaults.cardColors(containerColor = Navy),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(20.dp)) {
                        Text("Selamat Datang", color = Color.White.copy(alpha = .8f), fontSize = 13.sp)
                        Spacer(Modifier.height(5.dp))
                        Text("Layanan warga dalam satu aplikasi.", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("Akses informasi dan administrasi RT dengan lebih mudah.", color = Color.White.copy(alpha = .85f), fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.height(22.dp))
                Text(
                    when (selected) {
                        "Layanan" -> "Layanan RT"
                        "Informasi" -> "Informasi Warga"
                        else -> "Menu Utama"
                    },
                    color = Navy, fontSize = 18.sp, fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(menus) { menu ->
                        MenuCard(menu = menu, onClick = { selected = menu.title })
                    }
                }
            }
        }
    }
}

@Composable
fun MenuCard(menu: PortalMenu, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(132.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Icon(menu.icon, contentDescription = null, tint = Blue, modifier = Modifier.size(27.dp))
            Column {
                Text(menu.title, color = Navy, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(Modifier.height(3.dp))
                Text(menu.subtitle, color = Color(0xFF64748B), fontSize = 11.sp, lineHeight = 14.sp)
            }
        }
    }
}
