package com.tnmarmy.proxy

import android.app.Activity
import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Orange = Color(0xFFFF8A00)
private val Gold = Color(0xFFFFC247)
private val Ink = Color(0xFF17120D)
private val Cream = Color(0xFFFFF8EC)

class MainActivity : ComponentActivity() {
    private val vpnPermission = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            startService(Intent(this, ProxyVpnService::class.java).setAction(ProxyVpnService.ACTION_START))
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(
                primary = Orange, secondary = Gold, background = Cream, surface = Color.White
            )) {
                TnmApp(
                    onStart = {
                        val intent = VpnService.prepare(this)
                        if (intent == null) startService(Intent(this, ProxyVpnService::class.java).setAction(ProxyVpnService.ACTION_START))
                        else vpnPermission.launch(intent)
                    },
                    onStop = { startService(Intent(this, ProxyVpnService::class.java).setAction(ProxyVpnService.ACTION_STOP)) }
                )
            }
        }
    }
}

@Composable
private fun TnmApp(onStart: () -> Unit, onStop: () -> Unit) {
    var tab by remember { mutableStateOf("PROXIES") }
    var profileName by remember { mutableStateOf("Default Profile") }
    var protocol by remember { mutableStateOf("SOCKS5") }
    var host by remember { mutableStateOf("") }
    var port by remember { mutableStateOf("1080") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var auth by remember { mutableStateOf(false) }
    var mode by remember { mutableStateOf("All Apps") }
    var connected by remember { mutableStateOf(false) }
    var showAdd by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                listOf("PROXIES", "LOGGING", "SETTINGS").forEach { item ->
                    NavigationBarItem(
                        selected = tab == item,
                        onClick = { tab = item },
                        icon = {
                            Icon(
                                when (item) {
                                    "PROXIES" -> Icons.Default.Shield
                                    "LOGGING" -> Icons.Default.Timeline
                                    else -> Icons.Default.Settings
                                }, contentDescription = item
                            )
                        },
                        label = { Text(item) }
                    )
                }
            }
        },
        containerColor = Cream
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            Row(
                Modifier.fillMaxWidth().background(Orange).padding(horizontal = 18.dp, vertical = 18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("TNM ARMY", color = Color.White, fontWeight = FontWeight.Black, fontSize = 23.sp)
                    Text("PROXY", color = Ink, fontWeight = FontWeight.ExtraBold, letterSpacing = 5.sp)
                }
                Text("⚔", fontSize = 30.sp, color = Color.White)
            }
            when (tab) {
                "PROXIES" -> LazyColumn(
                    Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("ACTIVE PROFILE", color = Orange, fontWeight = FontWeight.Bold)
                                Text(profileName, fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Ink)
                                Text("$protocol  •  ${host.ifBlank { "Server not configured" }}:${port}", color = Color.DarkGray)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = { showAdd = true }, colors = ButtonDefaults.buttonColors(containerColor = Orange)) {
                                        Icon(Icons.Default.Edit, null); Spacer(Modifier.width(6.dp)); Text("EDIT")
                                    }
                                    OutlinedButton(onClick = { showAdd = true }) {
                                        Icon(Icons.Default.Add, null); Spacer(Modifier.width(6.dp)); Text("ADD PROFILE")
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                            Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("TNM ARMY PROXY", color = Orange, fontWeight = FontWeight.Black, fontSize = 20.sp)
                                Text(if (connected) "VPN SERVICE REQUESTED" else "DISCONNECTED", color = if (connected) Color(0xFF27834A) else Color.Gray)
                                Spacer(Modifier.height(14.dp))
                                Button(
                                    onClick = { if (connected) { onStop(); connected = false } else { onStart(); connected = true } },
                                    modifier = Modifier.fillMaxWidth().height(54.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = if (connected) Color(0xFFB9382D) else Orange),
                                    shape = RoundedCornerShape(14.dp)
                                ) { Text(if (connected) "STOP" else "START", fontSize = 18.sp, fontWeight = FontWeight.Bold) }
                                Text("Connection engine integration is not included in this starter build.", color = Color.Gray, fontSize = 11.sp)
                            }
                        }
                    }
                    item {
                        Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("TRAFFIC MODE", fontWeight = FontWeight.Bold, color = Orange)
                                listOf("All Apps", "Selected Apps").forEach { option ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(selected = mode == option, onClick = { mode = option })
                                        Text(option)
                                    }
                                }
                                Text("Selected Apps package filtering will be connected with the VPN engine in the next implementation stage.", fontSize = 11.sp, color = Color.Gray)
                            }
                        }
                    }
                }
                "LOGGING" -> Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("LOGGING", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Orange)
                    Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Column(Modifier.padding(18.dp)) {
                            Text("Download: -- kbit/s")
                            Text("Upload: -- kbit/s")
                            Spacer(Modifier.height(10.dp))
                            Text("No connection events yet.", color = Color.Gray)
                            TextButton(onClick = {}) { Text("CLEAR LOGS", color = Orange) }
                        }
                    }
                }
                else -> LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    item { Text("SETTINGS", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Orange) }
                    item {
                        Card(colors = CardDefaults.cardColors(containerColor = Color.White)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Connection Mode", fontWeight = FontWeight.Bold)
                                listOf("All Apps", "Selected Apps").forEach { option ->
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        RadioButton(selected = mode == option, onClick = { mode = option })
                                        Text(option)
                                    }
                                }
                                HorizontalDivider()
                                Text("Appearance", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 12.dp))
                                Text("Language: English")
                                Text("Theme: Orange / Gold")
                                HorizontalDivider(Modifier.padding(vertical = 8.dp))
                                Text("Advanced features", fontWeight = FontWeight.Bold)
                                Text("Connectivity check • Auto stop • Firewall rules")
                                Text("Allowed / Disallowed apps require VPN engine integration.", color = Color.Gray, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAdd) {
        AlertDialog(
            onDismissRequest = { showAdd = false },
            title = { Text("Add / Edit Proxy") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(profileName, { profileName = it }, label = { Text("Profile name") }, singleLine = true)
                    var expanded by remember { mutableStateOf(false) }
                    Box {
                        OutlinedButton(onClick = { expanded = true }) { Text("Protocol: $protocol") }
                        DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                            listOf("SOCKS5", "HTTP", "HTTPS").forEach {
                                DropdownMenuItem(text = { Text(it) }, onClick = { protocol = it; expanded = false })
                            }
                        }
                    }
                    OutlinedTextField(host, { host = it }, label = { Text("Server / Host") }, singleLine = true)
                    OutlinedTextField(port, { port = it }, label = { Text("Port") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(auth, { auth = it }); Text("Authentication required")
                    }
                    if (auth) {
                        OutlinedTextField(username, { username = it }, label = { Text("Username") }, singleLine = true)
                        OutlinedTextField(password, { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), singleLine = true)
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showAdd = false }) { Text("SAVE", color = Orange) } },
            dismissButton = { TextButton(onClick = { showAdd = false }) { Text("CANCEL") } }
        )
    }
}
