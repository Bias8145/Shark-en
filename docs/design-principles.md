# Falcate — Prinsip Desain: Material 3 Expressive resmi, 0% AI Slop

Tanggal: 2026-12-20
Branch: `test`

Tujuan dokumen ini sederhana: UI Falcate harus terasa dirancang untuk satu aplikasi spesifik — alat root kernel untuk perangkat tertentu — bukan template generik yang bisa ditempel ke aplikasi apa pun.

## Aturan anti-slop

1. **Tidak ada dekorasi tanpa fungsi.** Setiap warna, bentuk, ikon, dan animasi harus menjawab pertanyaan: informasi atau tindakan apa yang diperjelas elemen ini? Jika tidak ada jawabannya, elemen itu dihapus.
2. **Tidak ada gradasi dekoratif.** Warna memakai peran Material 3 secara semantik dan solid: `primary` untuk aksi utama, `primaryContainer` untuk status kesiapan, `secondaryContainer` untuk navigasi aktif, `tertiaryContainer` hanya untuk risiko/perhatian, `errorContainer` hanya untuk kegagalan.
3. **Tidak ada blob, glassmorphism, blur, atau bayangan dramatis.** Ekspresif datang dari tipografi, skala bentuk komponen Material 3 Expressive, dan gerak yang bermakna — bukan ornamen latar.
4. **Radius konsisten dari skala tetap:** 12, 20, 28, dan full. Tidak ada radius asimetris acak per kartu.
5. **Data nyata, bukan chip soup.** Status ditampilkan sebagai baris data yang dapat diverifikasi: model perangkat, build kernel persis, versi manager, keadaan backend, jumlah percobaan pada boot ini. Bukan tumpukan label generik seperti "Siap", "Aman", "Terhubung" tanpa bukti.
6. **Copy spesifik dan jujur.** Teks menyebut konsekuensi nyata (panic, reboot, cold reboot, satu percobaan per boot), bukan bahasa pemasaran.
7. **Ikon satu keluarga:** Material Symbols Rounded, ukuran dan bobot konsisten. Tidak ada emoji sebagai ikon UI.
8. **Gerak hanya untuk perubahan keadaan.** Misalnya bentuk sirip berubah menjadi tanda selesai saat proses berhasil, atau container transform dari tombol root ke panel proses. Tidak ada animasi hias yang berputar tanpa makna.
9. **Tanpa borderline.** Pemisahan visual memakai perbedaan tonal surface dan jarak, sesuai arah Material 3 Expressive tanpa outline.
10. **Logo hiu utuh multiwarna, tanpa shape.** Memakai Fluent Emoji Flat shark (Microsoft, MIT) yang diwarnai ulang mengikuti peran warna Material 3: badan primary, perut terang, insang tertiary. Di dalam aplikasi warnanya mengikuti Monet bila aktif; versi monochrome hanya untuk themed icon dan notifikasi karena sistem yang mewarnainya.

## Palet Material 3 Expressive (dark scheme)

| Peran | Nilai | Penggunaan |
| --- | --- | --- |
| primary | `#D0BCFF` | Aksi utama |
| onPrimary | `#381E72` | Teks/ikon di atas primary |
| primaryContainer | `#4F378B` | Status kesiapan |
| onPrimaryContainer | `#EADDFF` | Teks di atas primaryContainer |
| secondaryContainer | `#4A4458` | Navigasi aktif, aksi sekunder |
| onSecondaryContainer | `#E8DEF8` | Teks di atas secondaryContainer |
| tertiaryContainer | `#633B48` | Risiko dan perhatian saja |
| onTertiaryContainer | `#FFD8E4` | Teks di atas tertiaryContainer |
| surface | `#141218` | Latar utama |
| surfaceContainerLow | `#1D1B20` | Panel rendah |
| surfaceContainer | `#211F26` | Kartu |
| surfaceContainerHigh | `#2B2930` | Navigasi, sheet |
| onSurface | `#E6E0E9` | Teks utama |
| onSurfaceVariant | `#CAC4D0` | Teks pendukung |

Warna tidak dipakai untuk "memeriahkan" layar. Jika tertiary muncul, pengguna harus langsung tahu ada risiko. Jika primary muncul, itu tindakan utama.

## Tipografi dan tata letak

- Grid 4dp, margin layar 20dp, jarak antargrup 16–24dp.
- Headline status 32/40, title 20/28, body 16/24, label 14/20. Bobot medium untuk judul, regular untuk isi.
- Satu aksi utama per layar. Aksi sekunder tidak bersaing secara visual.
- Angka dan build kernel memakai tabular figures agar mudah dibandingkan.

## Uji slop sebelum merge

Sebelum perubahan UI diterima, jawab tiga pertanyaan:

1. Apakah layar ini masih masuk akal jika nama aplikasinya diganti aplikasi lain? Jika ya, desainnya terlalu generik.
2. Apakah ada elemen yang hanya ada karena "terlihat modern"? Jika ya, hapus.
3. Apakah setiap status bisa ditelusuri ke data nyata di perangkat? Jika tidak, tampilkan datanya atau jangan klaim statusnya.

## Kunci referensi: Google Material 3 Expressive

Keputusan pengguna pada 2026-12-20: usahakan memakai referensi Material 3 Expressive milik Google agar hasilnya ciamik. Artinya, sumber kebenaran desain adalah dokumentasi resmi Google — Material Design 3 (m3.material.io), Android Developers, Material Theme Builder, dan Material 3 Design Kit resmi di Figma — bukan blog, template komunitas, atau tebakan visual.

Aturan penerapannya:

- **Komponen resmi dulu.** Jika Material 3 Expressive punya komponen untuk kebutuhan itu, pakai komponen itu sebelum membuat komponen kustom. Kustom hanya untuk isi spesifik Falcate, bukan untuk meniru ulang tombol, sheet, switch, progress, atau navigasi.
- **Token, bukan hex acak.** Warna, tipografi, bentuk, dan gerak berasal dari token Material 3. Hex hanya hidup di definisi tema fallback dan aset statis seperti ikon launcher; layar tidak meng-hardcode warna.
- **Monet adalah dynamic color resmi.** Di Android 12+, tema memakai `dynamicDarkColorScheme` / `dynamicLightColorScheme`; di bawah itu atau saat Monet dimatikan, fallback ke skema Falcate hasil Material Theme Builder. Peran warna tetap sama walau seed wallpaper berubah.
- **Ekspresif secukupnya.** M3 Expressive memberi warna vibrant, emphasized typography, motion physics, dan shape morph; Falcate memakainya untuk hierarki dan keadaan nyata, bukan dekorasi. Aturan 0% AI slop tetap berlaku di atasnya.
- **Tanpa borderline adalah pilihan Falcate.** Pemisahan memakai tonal surface, container, bentuk, dan jarak. Komponen resmi yang default-nya ber-outline diganti varian filled/tonal bila tersedia.

### Pemetaan komponen resmi ke layar Falcate

| Kebutuhan | Komponen / pola resmi | Pemakaian di Falcate |
| --- | --- | --- |
| Tema | `MaterialExpressiveTheme` + motion scheme Expressive | Satu tema di root aplikasi; color scheme dari Monet atau fallback |
| Aksi utama | Filled button ukuran medium/large, shape morph saat ditekan | “Root dengan KernelSU”, “Root sekarang” |
| Pilihan root manager | Connected button group | KernelSU / APatch / Magisk / BakaSU sebagai satu grup terhubung |
| Aksi sekunder | Tonal button / text button | Wireless ADB, Manual, Batal |
| Status kesiapan | Container `primaryContainer` + emphasized headline | Hero Home “Siap untuk root” dengan data perangkat nyata |
| Risiko | Container `tertiaryContainer` | Peringatan panic/reboot di preflight dan Extras berisiko |
| Kegagalan | Container `errorContainer` | Layar gagal dan cold reboot |
| Proses singkat | Loading indicator | Pemeriksaan backend/manager di bawah lima detik |
| Proses root | Wavy progress indicator + langkah jujur | Proses di atas lima detik; tidak mengarang persen |
| Konfirmasi | Modal bottom sheet | Preflight sebelum aksi root yang sudah ada |
| Pengaturan | List item + switch resmi | Tema Monet, logo mengikuti Monet, mode gelap, Extras |
| Navigasi utama | Navigation bar | Home, Activity, Manual, Settings |
| Aksi kontekstual | Floating toolbar | Hanya bila ada aksi kontekstual; tidak tampil bersama navigation bar |
| Tipografi | Type scale baseline + emphasized | Emphasized hanya headline status, aksi utama, dan item terpilih |
| Gerak | Motion physics / spring Expressive | Shape morph dan transisi keadaan; bukan animasi hias |
| Ikon UI | Material Symbols Rounded | Satu keluarga ikon; logo hiu adalah satu-satunya pengecualian identitas |

### Checklist sebelum implementasi diterima

1. Setiap layar bisa ditunjuk komponen resminya di m3.material.io atau Android Developers.
2. Tidak ada warna hex di kode layar; semua lewat `MaterialTheme.colorScheme`.
3. Monet diuji dengan beberapa seed wallpaper (ungu, biru, hijau, oranye) di light dan dark; teks tetap terbaca dan warna risiko/kegagalan tetap terbedakan.
4. Tidak ada border, outline, atau divider line; pemisahan murni tonal surface dan jarak.
5. Emphasized typography tidak dipakai di semua teks; hanya titik hierarki tertinggi.
6. Shape morph dan motion hanya menandai interaksi atau perubahan keadaan.
7. Mockup Figma, bila dibuat, memakai Material 3 Design Kit resmi Google dan Material Theme Builder untuk pratinjau dynamic color.

## Referensi valid (resmi)

Dicek ulang 2026-12-20. Hanya sumber resmi Google/Figma yang dipakai sebagai acuan; blog pihak ketiga tidak dijadikan dasar keputusan.

### Desain — Material Design (Google)

- Material Design 3: https://m3.material.io/ — halaman utama menyatakan M3 Expressive menambahkan vibrant colors, intuitive motion, adaptive components, flexible typography, dan contrasting shapes, serta menautkan Figma M3 Design Kit yang diperbarui dengan komponen dan gaya Expressive terbaru.
- Get started: https://m3.material.io/get-started — M3 Expressive adalah ekspansi Material 3: komponen ekspresif, emphasized typography, motion physics berbasis spring, dan shape library berisi 35 bentuk dengan shape morphing.
- Dynamic color: https://m3.material.io/styles/color/dynamic/user-generated-source — warna dinamis dibuat dari satu source color wallpaper menjadi skema aksesibel dengan peran warna Material.
- Choosing a color scheme: https://m3.material.io/styles/color/choosing-a-scheme — desain awal memakai baseline scheme agar pemetaan peran warna benar, lalu diuji dengan Material Theme Builder pada berbagai source color.
- Typography: https://m3.material.io/styles/typography/type-scale-tokens — type scale berisi 15 gaya baseline dan 15 gaya emphasized; emphasized dipakai untuk seleksi, aksi, headline, dan penekanan editorial.
- Shape morph: https://m3.material.io/styles/shape/shape-morph — shape morph dipakai komponen resmi seperti standard button group dan loading indicator untuk menunjukkan interaksi/progres.
- Button groups: https://m3.material.io/components/button-groups — varian standard dan connected, shape morph saat ditekan/dipilih, ukuran XS–XL; connected menggantikan segmented button.
- Toolbars: https://m3.material.io/components/toolbars — docked toolbar menggantikan bottom app bar; floating toolbar untuk aksi kontekstual. Toolbar tidak ditampilkan bersamaan dengan navigation bar.
- Loading indicator: https://m3.material.io/components/loading-indicator — untuk proses singkat di bawah lima detik, menggantikan sebagian besar indeterminate circular progress.
- Progress indicators: https://m3.material.io/components/progress-indicators/guidelines — proses di atas lima detik memakai progress indicator; bentuk wavy untuk gaya yang lebih ekspresif.
- Motion physics: https://m3.material.io/blog/m3-expressive-motion-theming — skema Expressive (overshoot/bounce) dan Standard, dengan spec spatial dan effect.

### Figma — kit resmi Google

- Material 3 Design Kit: https://www.figma.com/community/file/1035203688168086460 — ditautkan langsung dari m3.material.io sebagai kit yang diperbarui dengan komponen dan gaya Material 3 Expressive terbaru; bekerja dengan plugin Material Theme Builder untuk memvisualkan dynamic color.

### Implementasi — Android Developers (Google)

- Material Design 3 in Compose: https://developer.android.com/develop/ui/compose/designsystems/material3 — Jetpack Compose mengimplementasikan Material You dan Material 3 Expressive, termasuk dynamic color; tema terdiri dari color scheme, typography, dan shapes.
- MaterialExpressiveTheme API: https://developer.android.com/reference/kotlin/androidx/compose/material3/MaterialExpressiveTheme.composable — menerima colorScheme, motionScheme, shapes, dan typography.
- Compose Material 3 releases: https://developer.android.com/jetpack/androidx/releases/compose-material3 — versi stabil 1.5.0 (16 Desember 2026); API Expressive sudah stabil di rilis ini.
- Jetcaster case study: https://developer.android.com/design/ui/gallery/media/jetcaster — contoh resmi penerapan M3 Expressive: vibrant color schemes, morphing shapes, motion physics, floating toolbar, dan button group.

## Pemetaan referensi ke Shark-en

- Tema memakai `MaterialExpressiveTheme` dengan motion scheme Expressive, bukan tema kustom buatan sendiri.
- Warna dihasilkan dari seed color melalui Material Theme Builder dan mendukung dynamic color Android 12+; palet baseline violet hanya fallback, bukan identitas dekoratif.
- Pemilihan root manager memakai connected button group resmi.
- Proses root singkat memakai loading indicator; proses panjang memakai wavy progress indicator dengan langkah yang jujur.
- Shape morph hanya untuk perubahan keadaan nyata (ditekan, dipilih, progres, selesai), sesuai penggunaan resmi pada button group dan loading indicator.
- Emphasized typography hanya untuk headline status dan aksi utama.
- Navigasi utama tetap navigation bar; floating toolbar hanya jika ada aksi kontekstual dan tidak tampil bersamaan dengan navigation bar.
- Mockup di Figma memakai Material 3 Design Kit resmi, bukan kit komunitas.
- Logo hiu utuh di dalam aplikasi diwarnai dari peran `primary`/`tertiary` tema aktif sehingga mengikuti Monet; ikon launcher statis memakai palet bawaan Falcate.

## Batas ruang lingkup: UI/UX saja

Redesign ini tidak mengubah fungsi Shark-en.

### Yang disentuh

- Lapisan presentasi: tema Material 3 Expressive, warna, tipografi, bentuk, ikon, logo/ikon aplikasi.
- Susunan layar, navigasi, hierarki status, dan copy.
- Cara status yang sudah ada ditampilkan (perangkat, kernel, profil, manager, backend, konfigurasi).
- Sheet konfirmasi preflight sebelum aksi root yang sudah ada dijalankan; aksi yang dijalankan setelah konfirmasi adalah aksi yang sama seperti sebelumnya.
- Indikator proses dan hasil yang menampilkan keadaan proses yang sudah berjalan.
- String resource dan lokalisasi.
- Konfigurasi build untuk dependensi UI dan CI, tanpa mengubah logika aplikasi.

### Yang tidak disentuh

- Urutan dan mekanisme root/exploit.
- Payload native dan profil kernel.
- Logika backend Shizuku dan Wireless ADB.
- Logika integrasi root manager (KernelSU, APatch, Magisk, BakaSU, dan lainnya).
- Perilaku Extras, auto-root, soft reboot, SUSFS, dan pengaturan lain.
- History, logs, dan mekanisme update beserta verifikasinya.
- Aturan satu percobaan per boot dan penanganan kegagalan.

### Pengecualian yang butuh persetujuan terpisah

Menambah logika validasi baru yang memblokir aksi root (misalnya compatibility checker yang menonaktifkan tombol) adalah perubahan perilaku, bukan sekadar UI. Itu tidak dilakukan kecuali disetujui secara eksplisit sebagai perubahan fungsi. Menampilkan status kompatibilitas dari data yang sudah ada tetap termasuk UI/UX.

## Spacing tokens (konsistensi padding/layout, 2026-12-21)

Satu skala 4/8dp untuk semua layar (`ui/FalcateSpacing.kt`): inset layar
20dp, atas 16dp, bawah ekstra 40dp (aman floating nav), jarak seksi 16dp
(rapat 12dp), padding kartu 20×16dp, padding sel/sekat 16×12dp, jarak
baris 12dp, jarak chip 8dp, jarak label 4dp, wadah ikon 44dp dengan ikon
22dp tepat tengah. Tombol Verify/root again dan Wireless ADB: pill penuh,
tinggi minimum sama 64dp, padding dalam sama 16×12dp, ikon+label center,
kiri-kanan. Radius skala Material 3: 12/16/20/28/32/full.

Ikon aplikasi dan Monet: ikon launcher berwarna statis menurut desain
Android; themed icon monochrome (Android 13+) diwarnai sistem dari
wallpaper — layer monochrome hiu kecil di tengah safe zone. Logo dalam
aplikasi mengikuti Monet. Penjelasan dan pratinjau ada di Extras.
Semua card/panel satu ukuran visual: inset layar sama, radius panel 32dp,
padding dalam kartu 20×16dp. Verify/root again + Wireless ADB adalah
connected button group melintang seolah satu pill: dua tombol terpisah,
keduanya rounded penuh termasuk ujung tengah (tidak ada runcing),
berdempetan rapat dengan pembatas vertikal tipis di tengah.
