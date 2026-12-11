package com.example.beautyandglow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import java.text.NumberFormat
import java.util.Locale

private val BeautyLightColorScheme = lightColorScheme(
    primary = Color(0xFFC24B7A),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9E6),
    onPrimaryContainer = Color(0xFF3E001D),
    secondary = Color(0xFF9C5272),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE0EC),
    onSecondaryContainer = Color(0xFF3A1023),
    background = Color(0xFFFFF8FA),
    onBackground = Color(0xFF28171E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF28171E),
    surfaceVariant = Color(0xFFF7E4EC),
    onSurfaceVariant = Color(0xFF59414B),
    error = Color(0xFFB3261E)
)

data class SzepsegTermek(
    val nev: String,
    val ar: Int,
    val mennyiseg: Int,
    val kategoria: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = BeautyLightColorScheme) {
                BeautyNyilvantartoApp()
            }
        }
    }
}

@Composable
fun BeautyNyilvantartoApp() {
    var bejelentkezve by remember { mutableStateOf(false) }
    var aktualisFelhasznalo by remember { mutableStateOf("") }

    val termekek = remember {
        mutableStateListOf(
            SzepsegTermek("Velvet Rose szájfény", 4290, 6, "Smink"),
            SzepsegTermek("Hialuronsavas szérum", 7890, 3, "Bőrápolás"),
            SzepsegTermek("Barackos krémpirosító", 5490, 4, "Smink"),
            SzepsegTermek("Rózsavizes arctisztító hab", 3690, 5, "Bőrápolás")
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (!bejelentkezve) {
            BeautyBejelentkezoKepernyo(
                onSikeresBelepes = { felhasznaloNev ->
                    aktualisFelhasznalo = felhasznaloNev
                    bejelentkezve = true
                }
            )
        } else {
            BeautyListaKepernyo(
                felhasznaloNev = aktualisFelhasznalo,
                termekek = termekek,
                onTermekHozzaadas = { ujTermek ->
                    termekek.add(ujTermek)
                },
                onKijelentkezes = {
                    bejelentkezve = false
                    aktualisFelhasznalo = ""
                }
            )
        }
    }
}

@Composable
fun BeautyBejelentkezoKepernyo(
    onSikeresBelepes: (String) -> Unit
) {
    var nev by remember { mutableStateOf("") }
    var jelszo by remember { mutableStateOf("") }
    var hibaUzenet by remember { mutableStateOf<String?>(null) }

    val helyesNev = "lilly"
    val helyesJelszo = "1234"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFE6F0),
                        Color(0xFFFFF8FA),
                        Color(0xFFFBEAF1)
                    )
                )
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Beauty & Glow",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Smink- és bőrápolási nyilvántartó",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(22.dp))

                OutlinedTextField(
                    value = nev,
                    onValueChange = {
                        nev = it
                        hibaUzenet = null
                    },
                    label = { Text("Név") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = jelszo,
                    onValueChange = {
                        jelszo = it
                        hibaUzenet = null
                    },
                    label = { Text("Jelszó") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null) },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )

                if (hibaUzenet != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = hibaUzenet!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {
                        val tisztaNev = nev.trim()
                        when {
                            tisztaNev.isEmpty() || jelszo.isEmpty() -> {
                                hibaUzenet = "Kérlek, add meg a nevet és a jelszót is!"
                            }
                            tisztaNev.equals(helyesNev, ignoreCase = true) && jelszo == helyesJelszo -> {
                                onSikeresBelepes(tisztaNev)
                            }
                            else -> {
                                hibaUzenet = "Hibás név vagy jelszó! (Próbáld: lilly / 1234)"
                            }
                        }
                    },
                    shape = MaterialTheme.shapes.large,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                ) {
                    Text("Belépés a készlethez", fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Belépési adatok: lilly / 1234",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BeautyListaKepernyo(
    felhasznaloNev: String,
    termekek: List<SzepsegTermek>,
    onTermekHozzaadas: (SzepsegTermek) -> Unit,
    onKijelentkezes: () -> Unit
) {
    var dialógusNyitva by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Beauty & Glow Készlet", fontWeight = FontWeight.Bold)
                        Text(
                            text = "Szia, $felhasznaloNev! (${termekek.size} termék)",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onKijelentkezes) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = "Kijelentkezés"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { dialógusNyitva = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Új szépségtermék")
            }
        }
    ) { innerPadding ->
        if (termekek.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Inventory2,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(44.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Még nincs termék a listában.",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "A + gombbal vehetsz fel új sminket vagy bőrápolót.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(termekek, key = { it.nev.lowercase() }) { termek ->
                    BeautyTermekKartya(termek = termek)
                }
            }
        }

        if (dialógusNyitva) {
            UjBeautyTermekDialog(
                meglevoTermekek = termekek,
                onMegse = { dialógusNyitva = false },
                onMentes = { ujTermek ->
                    onTermekHozzaadas(ujTermek)
                    dialógusNyitva = false
                }
            )
        }
    }
}

@Composable
fun BeautyTermekKartya(termek: SzepsegTermek) {
    val arFormazott = remember(termek.ar) {
        val formatter = NumberFormat.getInstance(Locale("hu", "HU"))
        "${formatter.format(termek.ar)} Ft"
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = termek.kategoria.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = termek.nev,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Mennyiség: ${termek.mennyiseg} db",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = arFormazott,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun UjBeautyTermekDialog(
    meglevoTermekek: List<SzepsegTermek>,
    onMegse: () -> Unit,
    onMentes: (SzepsegTermek) -> Unit
) {
    var nev by remember { mutableStateOf("") }
    var kategoria by remember { mutableStateOf("") }
    var arSzoveg by remember { mutableStateOf("") }
    var mennyisegSzoveg by remember { mutableStateOf("") }
    var hibaUzenet by remember { mutableStateOf<String?>(null) }

    Dialog(onDismissRequest = onMegse) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Új szépségtermék felvétele",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = nev,
                    onValueChange = {
                        nev = it
                        hibaUzenet = null
                    },
                    label = { Text("Termék neve") },
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = kategoria,
                    onValueChange = {
                        kategoria = it
                        hibaUzenet = null
                    },
                    label = { Text("Kategória (pl. Smink, Bőrápolás)") },
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = arSzoveg,
                    onValueChange = {
                        arSzoveg = it
                        hibaUzenet = null
                    },
                    label = { Text("Ár (Ft)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = mennyisegSzoveg,
                    onValueChange = {
                        mennyisegSzoveg = it
                        hibaUzenet = null
                    },
                    label = { Text("Mennyiség (db)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = MaterialTheme.shapes.large,
                    modifier = Modifier.fillMaxWidth()
                )

                if (hibaUzenet != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = hibaUzenet!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(onClick = onMegse) {
                        Text("Mégse")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = {
                            val tisztaNev = nev.trim()
                            val tisztaKategoria = kategoria.trim()
                            val ar = arSzoveg.trim().toIntOrNull()
                            val mennyiseg = mennyisegSzoveg.trim().toIntOrNull()

                            val marLetezik = meglevoTermekek.any {
                                it.nev.equals(tisztaNev, ignoreCase = true)
                            }

                            when {
                                tisztaNev.isEmpty() -> {
                                    hibaUzenet = "Add meg a termék nevét!"
                                }
                                tisztaKategoria.isEmpty() -> {
                                    hibaUzenet = "Add meg a kategóriát!"
                                }
                                marLetezik -> {
                                    hibaUzenet = "Ez a termék már szerepel a nyilvántartásban!"
                                }
                                ar == null || ar <= 0 -> {
                                    hibaUzenet = "Az ár csak pozitív szám lehet (szöveg nem írható be)!"
                                }
                                mennyiseg == null || mennyiseg < 0 -> {
                                    hibaUzenet = "A mennyiség csak érvényes szám lehet!"
                                }
                                else -> {
                                    onMentes(
                                        SzepsegTermek(
                                            nev = tisztaNev,
                                            ar = ar,
                                            mennyiseg = mennyiseg,
                                            kategoria = tisztaKategoria
                                        )
                                    )
                                }
                            }
                        },
                        shape = MaterialTheme.shapes.large
                    ) {
                        Text("Mentés")
                    }
                }
            }
        }
    }
}