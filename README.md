# 📱 Week 3 - State Management & Navigation
## Praktikum: Aplikasi Daftar Mahasiswa

---

## Tujuan Pembelajaran

Setelah menyelesaikan praktikum ini, mahasiswa mampu:
1. Memahami dan menerapkan **State Management** di Jetpack Compose
2. Membedakan kapan menggunakan **remember** vs **rememberSaveable**
3. Menerapkan pola **State Hoisting** untuk komponen yang reusable
4. Mengimplementasi **Navigation Compose** untuk perpindahan halaman
5. Mengirim **data antar halaman** melalui route parameters

---

## Struktur Project

```
Week3_DaftarMahasiswa/
├── app/src/main/java/com/example/daftarmahasiswa/
│   ├── MainActivity.kt                ← Entry point (sangat sederhana!)
│   ├── data/
│   │   └── Student.kt                 ← ⭐ Model data + data dummy
│   ├── navigation/
│   │   └── AppNavigation.kt           ← ⭐ PUSAT NAVIGASI (NavHost)
│   └── screens/
│       ├── HomeScreen.kt              ← ⭐ Daftar mahasiswa (LazyColumn)
│       ├── DetailScreen.kt            ← ⭐ Info lengkap mahasiswa
│       └── AddStudentScreen.kt        ← ⭐ Form tambah (rememberSaveable)
├── app/build.gradle.kts               ← Perhatikan: dependency navigation!
└── ...
```

---

## 🔑 Konsep Kunci

### 1. State = Data yang Mempengaruhi UI

```
User klik button → State berubah → Compose re-render UI → Tampilan berubah
```

### 2. remember vs rememberSaveable

| Fitur | remember | rememberSaveable |
|-------|----------|-------------------|
| Bertahan saat recomposition | ✅ | ✅ |
| Bertahan saat rotasi layar | ❌ HILANG | ✅ BERTAHAN |
| Bertahan saat process death | ❌ HILANG | ✅ BERTAHAN |
| **Gunakan untuk** | Animasi, UI state sementara | Form input, data penting user |

### 3. State Hoisting = Angkat State ke Parent

```
TANPA Hoisting:                    DENGAN Hoisting:
┌──────────────┐                  ┌──────────────┐
│ MyTextField  │                  │   Parent     │
│ state: "..." │ ← state di      │ state: "..." │ ← state di parent
│              │   dalam          │              │
└──────────────┘                  │ MyTextField( │
                                  │   value=state│ ← dikirim ke child
                                  │   onChange=..│ ← event dari child
                                  │ )            │
                                  └──────────────┘
```

### 4. Navigation Compose

```
NavHost (peta)
├── composable("home")       → HomeScreen
├── composable("detail/{id}")→ DetailScreen (menerima ID)
└── composable("add_student")→ AddStudentScreen

navController.navigate("detail/3")  → pindah ke detail ID=3
navController.popBackStack()         → kembali ke halaman sebelumnya
```

---

## Cara Membaca Kode (Urutan yang Disarankan)

1. **`Student.kt`** — Pahami struktur data terlebih dahulu
2. **`AppNavigation.kt`** — Pahami "peta" aplikasi dan alur navigasi
3. **`HomeScreen.kt`** — Lihat bagaimana daftar ditampilkan dengan LazyColumn
4. **`DetailScreen.kt`** — Lihat bagaimana data diterima dari navigation
5. **`AddStudentScreen.kt`** — Lihat penggunaan rememberSaveable di form

Setiap file memiliki komentar detail dalam Bahasa Indonesia!

---

## Cara Menjalankan

1. Buka **Android Studio**
2. **File → Open** → pilih folder `Week3_DaftarMahasiswa`
3. Tunggu Gradle sync (perhatikan dependency navigation baru!)
4. Klik **Run** (▶) atau `Shift+F10`
5. Coba:
   - Klik salah satu mahasiswa → navigasi ke Detail
   - Klik tombol + → navigasi ke Form Tambah
   - Isi form → Simpan → kembali ke daftar (data bertambah!)
   - Coba rotasi layar saat mengisi form (data tetap ada!)

---

## Tugas Mandiri

1. **Tambahkan halaman Edit** — buat route "edit/{studentId}" untuk mengubah data
2. **Tambahkan fitur hapus** — swipe-to-delete atau tombol hapus di DetailScreen
3. **Tambahkan Bottom Navigation** — Home, Search, Profile menggunakan NavigationBar
4. **Tambahkan search/filter** — TextField di HomeScreen untuk mencari mahasiswa
5. **Dark mode toggle** — simpan preferensi tema menggunakan rememberSaveable

### Pengumpulan:
- Source code (.zip)
- Screenshot 3 halaman (Home, Detail, Tambah)
- Video demo navigasi antar halaman (30 detik)
- **Deadline: Pertemuan minggu depan**

---

## Referensi

- [State and Jetpack Compose](https://developer.android.com/jetpack/compose/state)
- [Navigation in Compose](https://developer.android.com/jetpack/compose/navigation)
- [State Hoisting](https://developer.android.com/jetpack/compose/state#state-hoisting)
- [Lazy Lists](https://developer.android.com/jetpack/compose/lists)
