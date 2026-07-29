package com.example.daftarmahasiswa.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.daftarmahasiswa.data.Student
import com.example.daftarmahasiswa.ui.theme.DaftarMahasiswaTheme

/**
 * ============================================================
 * HOME SCREEN: Daftar Mahasiswa
 * ============================================================
 *
 * KONSEP YANG DITERAPKAN:
 *
 * 1. STATE HOISTING
 *    Screen ini TIDAK menyimpan data sendiri.
 *    Data (students) dikirim dari PARENT (AppNavigation).
 *    Aksi (onStudentClick, onAddClick) dikirim sebagai CALLBACK.
 *
 *    Mengapa? Karena:
 *    - Screen bisa di-preview tanpa Navigation
 *    - Screen bisa digunakan ulang di tempat lain
 *    - Data bisa di-manage dari satu tempat (single source of truth)
 *
 * 2. LazyColumn
 *    Versi Compose dari RecyclerView.
 *    "Lazy" = hanya render item yang terlihat di layar.
 *    Efisien untuk daftar panjang (100+ item).
 *
 * 3. PARAMETER SCREEN:
 *    - students: List<Student> → DATA yang ditampilkan (state ⬇)
 *    - onStudentClick: (Int) -> Unit → AKSI saat klik item (event ⬆)
 *    - onAddClick: () -> Unit → AKSI saat klik tombol tambah (event ⬆)
 */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    students: List<Student>,
    isDarkMode: Boolean = false,
    onThemeToggle: (Boolean) -> Unit = {},
    onStudentClick: (Int) -> Unit = {},
    onAddClick: () -> Unit = {}
) {
    // ... (rest of the code)
    // ════════════════════════════════════════════════
    // TUGAS 4: State untuk Search/Filter
    // ════════════════════════════════════════════════
    var searchQuery by rememberSaveable { mutableStateOf("") }
    
    // Filter data berdasarkan query
    val filteredStudents = students.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
        it.nim.contains(searchQuery, ignoreCase = true)
    }

    // ════════════════════════════════════════════════
    // TUGAS 3: State untuk Bottom Navigation
    // ════════════════════════════════════════════════
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    Scaffold(
        // ── TOP APP BAR ──
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when(selectedTab) {
                            0 -> "📋 Daftar Mahasiswa"
                            1 -> "🔍 Cari Mahasiswa"
                            else -> "👤 Profil Saya"
                        },
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },

        // ── TUGAS 3: Bottom Navigation ──
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text("Search") }
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text("Profile") }
                )
            }
        },

        // ── FLOATING ACTION BUTTON ──
        floatingActionButton = {
            if (selectedTab == 0) {
                FloatingActionButton(
                    onClick = onAddClick,
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah Mahasiswa")
                }
            }
        }
    ) { innerPadding ->

        Column(modifier = Modifier.padding(innerPadding)) {
            
            // ── TUGAS 4: Search Bar (hanya di tab Home & Search) ──
            if (selectedTab == 0 || selectedTab == 1) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    placeholder = { Text("Cari nama atau NIM...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Clear, contentDescription = "Clear")
                            }
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }

            if (selectedTab == 0 || selectedTab == 1) {
                // Tampilkan list (filtered)
                if (filteredStudents.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Tidak ada data ditemukan", color = MaterialTheme.colorScheme.outline)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = "Menampilkan ${filteredStudents.size} mahasiswa",
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        items(items = filteredStudents, key = { it.id }) { student ->
                            StudentCard(
                                student = student,
                                onClick = { onStudentClick(student.id) }
                            )
                        }
                    }
                }
            } else if (selectedTab == 2) {
                // Halaman Profil Sederhana
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Surface(
                        modifier = Modifier.size(100.dp).clip(CircleShape),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(64.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Admin Mahasiswa", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text("admin@kampus.ac.id", color = MaterialTheme.colorScheme.outline)
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // ── TUGAS 5: Dark Mode Toggle ──
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .padding(16.dp)
                    ) {
                        Icon(if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode, contentDescription = null)
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("Dark Mode", modifier = Modifier.weight(1f))
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onThemeToggle
                        )
                    }
                }
            }
        }
    }
}

/**
 * ============================================================
 * STUDENT CARD: Satu item mahasiswa di daftar
 * ============================================================
 *
 * Komponen REUSABLE — menerima data via parameter.
 * Tidak tahu tentang Navigation, state management, dll.
 * Hanya tugas: tampilkan data student & kirim event onClick.
 *
 * @param student Data mahasiswa yang ditampilkan
 * @param onClick Callback saat card di-klik
 */
@Composable
fun StudentCard(
    student: Student,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),   // Seluruh card bisa di-klik
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // ── Avatar (huruf pertama nama) ──
            Surface(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = student.name.first().uppercase(),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // ── Info mahasiswa ──
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = student.name,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis   // "..." jika terlalu panjang
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = student.nim,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = student.jurusan,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.outline
                )
            }

            // ── Arrow icon ──
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = "Lihat Detail",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ============================================================
// PREVIEW
// ============================================================
// Karena State Hoisting, kita bisa preview TANPA Navigation!
// Cukup berikan data dummy sebagai parameter.

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    DaftarMahasiswaTheme {
        HomeScreen(
            students = listOf(
                Student(1, "Ahmad Fauzi", "20210001", "Teknik Informatika"),
                Student(2, "Siti Aisyah", "20210002", "Sistem Informasi"),
                Student(3, "Budi Santoso", "20210003", "Teknik Informatika"),
            )
        )
    }
}

@Preview(showBackground = true, name = "Empty State")
@Composable
fun HomeScreenEmptyPreview() {
    DaftarMahasiswaTheme {
        HomeScreen(students = emptyList())
    }
}
