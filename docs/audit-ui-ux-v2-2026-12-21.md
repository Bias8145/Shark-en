# Falcate — Audit UI/UX v2 dari screenshot nyata

Tanggal: 2026-12-21
Branch: `test`
Basis: screenshot pengguna (Home dark, motorola moto g67 power 5G, kernel 6.6.118, Stellar terhubung) dari APK CI resmi yang sudah aman dipakai, plus kode layar saat ini (`MainActivity.kt`, `MainActivityScreens.kt`, `MainActivityExtras.kt`, `MainActivityAbout.kt`, `ui/theme/FalcateTheme.kt`).
Mockup pendamping: `docs/mockups/falcate-v2.html`

Keluhan pengguna yang menjadi pemicu: (1) root manager terlalu memakan space, (2) bagian "Ready to root" kurang bagus dan ingin animasi Lottie, (3) redesign UI/UX lain + fitur relevan baru. Dokumen ini audit + mockup dulu; belum ada implementasi.

## Temuan prioritas

### P0 — Root manager memakan ~28% tinggi layar untuk pilihan yang jarang diganti
Bukti screenshot: 7 manager (KernelSU, FinaSU, Next, BakaSU, SukiSU, YukiSU, Nova) dirender sebagai segmented 3 baris di dalam kartu besar. Pilihan manager adalah keputusan sekali atur, tetapi diberi ruang permanen lebih besar daripada CTA utama. Baris ketiga ("Nova" sendirian selebar kartu) terlihat seperti tombol aksi, bukan opsi. Di kode: `ManagerCard()` memakai `SingleChoiceSegmentedButtonRow` per baris.
Keputusan mockup (klarifikasi pengguna 2026-12-21): Home memakai **satu panel** berisi tiga baris navigasi — **Root manager**, **Extras**, **Manual** — tanpa divider/borderline dan sejajar inset dengan hero/CTA. Baris Root manager menampilkan manager aktif ("KernelSU · terpasang") dan membuka **halaman Root manager sendiri**, bukan sheet dan bukan disembunyikan di dalam Extras. Alasan discoverability: manager adalah pilihan inti sebelum root, jadi status aktifnya harus terlihat sekali lirik di Home; halaman sendiri memberi ruang untuk 7 manager dengan radio resmi M3, status terpasang/versi, dan keterangan singkat. Home hemat ±180dp dibanding segmented 3 baris.

### P0 — Hero "Ready to root" abu kusam, bukan primaryContainer yang hidup
Bukti screenshot: hero berwarna abu-biru desaturasi (seed Monet wallpaper pengguna) sehingga status terpenting di aplikasi terlihat seperti kartu netral. Teks "Connected to Stellar - ready to root" mengulang headline. Data perangkat/kernel/profil dirangkai satu paragraf bold yang wrap 3 baris dengan pemisah "·" menggantung di ujung baris; build kernel panjang mendominasi dan sulit dipindai/dibandingkan.
Keputusan mockup: hero memakai `primaryContainer` dengan area animasi Lottie hiu di kanan, headline emphasized satu baris, substatus satu baris, lalu data sebagai baris label–nilai ringkas (Perangkat / Kernel / Profil) dengan nilai kernel dipotong tengah dan tombol salin. Warna semantik tetap dari peran M3; bila Monet menghasilkan seed kusam, hero tetap dibedakan lewat animasi + tipografi, bukan hex paksa.

### P1 — Tipografi terlalu berat di mana-mana
Bukti screenshot: hampir semua teks bold/extra-bold (headline, substatus, data, label manager, tombol), sehingga hierarki runtuh — tidak ada yang benar-benar menonjol kecuali ukuran. Ini menyimpang dari prinsip emphasized hanya untuk headline status dan aksi utama.
Keputusan mockup: emphasized hanya headline hero + label CTA; data dan label memakai bobot medium/regular, nilai kernel tabular.

### P1 — Logo header abu, kehilangan identitas multiwarna
Bukti screenshot: hiu header tampil abu-abu karena mengikuti Monet seed kusam. Logo adalah satu-satunya elemen identitas; bila ikut kusam, merek hilang.
Keputusan mockup: opsi "Logo mengikuti Monet" tetap ada, tetapi default logo memakai warna merek Falcate (badan primary pekat, perut terang, insang tertiary) agar relevan dan dikenali; Monet memengaruhi permukaan dan aksen.

### P1 — Kartu Extras/Manual inset tidak sejajar dengan kartu lain
Bukti screenshot: kartu Extras/Manual lebih sempit (margin kiri/kanan lebih besar) daripada hero/CTA/manager, terlihat seperti elemen asing. Di kode ini sisa `HomeEntriesCard()` bergaya COUI.
Keputusan mockup: semua elemen Home satu margin 20dp dan radius konsisten; Root manager, Extras, dan Manual digabung dalam **satu panel tonal surface** berisi tiga baris list resmi M3, sehingga tidak ada lagi kartu Extras/Manual terpisah yang inset-nya asing.

### P1 — CTA dan aksi sekunder terlalu tinggi, hierarki datar
Bukti screenshot: "Verify / root again" dan "Wireless ADB" sama-sama pill raksasa setinggi ±72dp; yang sekunder hampir sekuat yang utama. Label "Verify / root again" ambigu: memverifikasi atau me-root ulang adalah dua konsekuensi berbeda dalam satu tombol.
Keputusan mockup: CTA utama filled medium-large satu; Wireless ADB menjadi tonal button lebih rendah di samping ringkasan backend, atau text button bila backend sudah terhubung. Label CTA menyebut manager terpilih, mis. "Root dengan KernelSU" / "Verifikasi root".

### P2 — Ruang kosong dan ritme vertikal
Bukti screenshot: jarak antarkartu tidak konsisten dan bagian bawah Home kosong sebelum bottom nav, sementara konten penting (Extras/Manual) terdorong ke bawah oleh manager 3 baris.
Keputusan mockup: grid 4dp, jarak grup 16dp konsisten; setelah panel satu wadah, Home muat tanpa scroll di layar umum.

### P2 — Bahasa campuran dan copy
UI saat ini Inggris penuh ("Ready to root", "Additional preferences...") sementara pengguna berbahasa Indonesia dan mockup sebelumnya Indonesia. Keputusan: tambah lokalisasi Indonesia sebagai pilihan bahasa (string resource, bukan hardcode), Inggris tetap default rilis. Ini UI saja.

### P2 — Layar lain (dari kode)
- Logs (`LogScreen`): belum ada pencarian/filter level dan ekspor cepat dari layar log; share log sudah ada (`shareCurrentLog`) tetapi tidak ditemukan dari UI log.
- History (`HistoryScreen`): kartu entri + tag COUI; belum ada ringkasan "percobaan boot ini" yang relevan dengan aturan satu percobaan per boot.
- Extras: toggle Monet sudah ada; belum ada pratinjau seed Monet dan penjelasan visual sebelum diterapkan.
- About: sudah benar (Shark-en + Khaliq); perlu baris kredit Lottie bila animasi dipakai.
- Preflight: sudah sheet konfirmasi; perlu data yang sama ringkasnya dengan hero baru agar tidak terasa layar berbeda.

## Lottie — pemakaian fungsional, bukan dekorasi

Sumber yang boleh dipakai: animasi hiu gratis LottieFiles dengan Lottie Simple License, mis. "Free Shark Animation" oleh Tom Fabre dan oleh Ino. Yang Premium/IconScout tidak dipakai. Library: `com.airbnb.android:lottie-compose`. Kredit animator + lisensi dicantumkan di About.

Pemetaan keadaan → animasi (satu aset hiu, segmen/kecepatan berbeda):
- Hero siap: hiu berenang pelan loop, menandakan backend hidup/siap.
- Hero belum terhubung: hiu diam/berenang sangat pelan + substatus menjelaskan langkah berikutnya.
- Proses root: hiu berenang lebih cepat searah progres langkah jujur; bukan persen karangan.
- Berhasil: hiu melompat sekali lalu berhenti pada pose selesai.
- Gagal: hiu berhenti, container `errorContainer`, copy cold reboot; tidak ada animasi meriah.
- Empty state Logs/History: hiu kecil diam, satu kalimat + aksi.

Aturan: hormati reduce motion / animator duration scale 0 (tampilkan frame statis logo), animasi berhenti saat layar tidak terlihat, ukuran aset dibatasi, dan tidak ada Lottie di setiap kartu. Bila lisensi aset final tidak bersih, fallback-nya animasi vektor Compose dari logo hiu yang sama.

## Fitur relevan yang diusulkan (UI/UX saja)

1. Satu panel Home (Root manager, Extras, Manual) + halaman Root manager sendiri dengan radio M3, status terpasang/versi, dan keterangan singkat (data yang sudah bisa dibaca aplikasi).
2. Salin info perangkat/kernel/profil satu ketuk untuk laporan bug.
3. Ringkasan boot ini di Home/History: percobaan ke berapa, hasil terakhir, manager terakhir.
4. Logs: pencarian, filter level (info/peringatan/error), salin/ekspor log dari layar Logs.
5. History: filter hasil (berhasil/gagal) dan ekspor entri yang sudah ada dibuat lebih mudah ditemukan.
6. Extras: pratinjau Monet (seed saat ini) sebelum toggle, pilihan bahasa Indonesia/Inggris, toggle kurangi animasi.
7. Aksesibilitas: target sentuh ≥48dp pada tiga baris panel Home dan baris manager, content description animasi, font scaling diuji pada hero, panel Home, dan halaman Root manager.

Yang butuh persetujuan fungsi terpisah (tidak termasuk mockup ini): validasi kompatibilitas yang memblokir root, perubahan kanal update, auto-root/soft-reboot behavior, dan apa pun yang mengubah urutan root. Preflight tetap hanya konfirmasi.

## Rencana fase implementasi berikutnya

- Fase A: Home v2 — hero Lottie + data ringkas + CTA + satu panel Root manager/Extras/Manual + halaman Root manager sendiri. Uji screenshot dark/light + Monet beberapa seed.
- Fase B: Preflight/proses/berhasil/gagal memakai bahasa visual dan Lottie yang sama.
- Fase C: Logs pencarian/filter/ekspor, History ringkasan boot + filter, Extras pratinjau Monet + bahasa + kurangi animasi, About kredit Lottie.
- Fase D: lokalisasi Indonesia penuh, aksesibilitas (TalkBack, font scaling, reduce motion), screenshot README baru.

Setiap fase: build CI resmi, bukan APK manual; fungsi root tidak berubah.

## Risiko

- Lisensi Lottie: verifikasi ulang aset final dan syarat atribusi sebelum rilis; simpan salinan lisensi di repo.
- Monet seed kusam dapat membuat hero tetap datar; mitigasi lewat animasi, tipografi, dan logo merek, bukan memaksa hex.
- Halaman Root manager menambah satu ketukan untuk ganti manager; diterima karena ganti manager jarang, status aktif tetap terlihat di panel Home, dan halaman sendiri lebih informatif daripada sheet sempit.

## Lottie variatif per keadaan (arahan pengguna 2026-12-21)

Satu animasi tidak diulang di mana-mana. Setiap keadaan nyata punya animasi, pemicu, dan perilaku loop sendiri. Warna animasi mengikuti token Material 3/Monet lewat dynamic properties `lottie-compose` (key path fill/stroke dipetakan ke `primary`/`tertiary`/`onPrimaryContainer`) agar tidak terasa stiker asing. Semua animasi: berhenti saat layar tidak terlihat, frame statis logo bila reduce motion / animator duration scale 0, dan content description menyebut keadaannya.

| Keadaan | Animasi Lottie yang diusulkan | Pemicu nyata | Loop/durasi | Kandidat sumber + lisensi |
| --- | --- | --- | --- | --- |
| Splash | Hiu meluncur masuk sekali, berhenti di pose logo | Aplikasi dibuka | Sekali, ±900ms | Segmen awal animasi hiu gratis Tom Fabre (Lottie Simple License) atau vektor logo |
| Hero siap | Hiu berenang tenang horizontal | Backend terhubung, profil cocok | Loop pelan 3–4 dtk | "Free Shark Animation" Tom Fabre — Lottie Simple License, atribusi di About |
| Menunggu backend/Shizuku | Hiu diam melayang, ekor bergerak kecil, sesekali berputar pelan | Backend belum terhubung/izin belum diberikan | Loop sangat pelan | Animasi hiu Ino (Lottie Simple License) segmen diam; verifikasi aset final |
| Proses root | Hiu berenang cepat + wavy progress resmi + langkah jujur | `runFlow()` berjalan | Loop selama proses, kecepatan mengikuti langkah | Segmen cepat animasi Tom Fabre; bila tidak ada, tandai perlu dibuat |
| Berhasil | Hiu melompat sekali, mendarat, centang shape morph | Root terverifikasi | Sekali, ±1,2 dtk, berhenti di pose selesai | Perlu dicari/dibuat; jangan Premium. Fallback: logo + centang M3 shape morph |
| Gagal | Hiu berhenti, tenggelam pelan, `errorContainer` | Flow gagal/panic terdeteksi | Sekali lalu diam | Perlu dibuat dari aset gratis yang sama (segmen akhir diperlambat) |
| Empty Logs | Hiu kecil tidur/diam + teks "Belum ada log" | Log kosong | Diam, gerak napas sangat pelan | Segmen diam Ino; atribusi di About |
| Empty History | Hiu kecil berenang menjauh + "Belum ada percobaan" | History kosong | Sekali lalu diam | Segmen berenang Tom Fabre diperkecil |
| Update tersedia | Hiu menoleh ke atas + badge | Update checker menemukan versi baru | Sekali saat dialog tampil | Opsional; fallback ikon M3 bila aset tidak bersih |

Catatan lisensi: hanya aset Lottie Simple License gratis yang dipakai; Premium/IconScout dilarang. Setiap aset final diverifikasi ulang halaman lisensinya, salinan lisensi + nama animator disimpan di repo dan dikreditkan di About. Keadaan tanpa kandidat gratis bersih ditandai "perlu dibuat" di tabel, bukan diisi aset Premium.

## Penguatan Material 3 Expressive ala Google

Arahan pengguna 2026-12-21: perkuat style Material 3 Expressive ala Google, bukan sekadar label. Aturan yang dikunci untuk implementasi:

- **Tipografi resmi M3:** baseline untuk isi/label; emphasized hanya headline status ("Siap untuk root", "Root berhasil/gagal") dan label CTA utama. Tidak semua teks bold.
- **Skala bentuk resmi:** medium 12dp, large 16dp, extra-large 28dp, full untuk tombol/chip. Shape morph hanya saat state berubah: CTA ditekan, baris manager terpilih, navigasi aktif, loading indicator. Bukan radius acak/asimetris.
- **Warna peran resmi:** `primary`/`onPrimary` CTA utama; `primaryContainer` hero kesiapan; `secondaryContainer` navigasi aktif, baris manager terpilih, tonal button, wadah ikon panel; `tertiaryContainer` hanya risiko/peringatan; `errorContainer` hanya kegagalan. Monet dynamic color mengganti seed dari wallpaper, pemetaan peran tidak berubah.
- **Tonal surface bertingkat:** `surface` latar, `surfaceContainerLow` panel Home/kartu, `surfaceContainer` search bar, `surfaceContainerHigh` modal bottom sheet preflight dan filter chip. Pemisahan tanpa borderline/outline/divider.
- **Komponen resmi Google:** filled button (CTA), tonal button (Wireless ADB/Batal), list item navigasi satu panel (Root manager, Extras, Manual), radio button (halaman Root manager), modal bottom sheet (preflight), navigation bar, loading indicator/wavy progress (proses), switch (Extras), search bar + filter chips/connected button group hanya untuk filter kompak (Logs/History).
- **Motion physics Expressive:** spring untuk transisi Home → halaman Root manager/Extras/Manual, sheet preflight, dan perubahan state; bukan animasi hias. Lottie variatif mengikuti token warna M3/Monet via dynamic properties, frame statis saat reduce motion.
- **Ikon:** Material Symbols Rounded satu keluarga untuk UI; logo hiu utuh multiwarna adalah satu-satunya pengecualian identitas.

## Pemetaan komponen resmi Material 3 Expressive per layar

Acuan Google: m3.material.io + Android Developers, `MaterialExpressiveTheme` dengan motion scheme Expressive. Emphasized typography hanya headline status dan CTA utama. Shape morph hanya pada perubahan keadaan. Motion physics spring untuk transisi panel ke halaman Root manager/Extras/Manual, pilihan manager, dan transisi proses. Tanpa borderline: pemisahan tonal surface + jarak.

| Layar | Komponen resmi | Catatan ekspresif |
| --- | --- | --- |
| Home | `primaryContainer` hero, filled button medium-large, tonal button, satu panel list item (Root manager, Extras, Manual), navigation bar | Lottie hero; CTA shape morph saat ditekan; status manager aktif terlihat di panel |
| Root manager | Halaman sendiri, list row/kartu kompak, radio button M3, status chip tonal | Transisi spring dari panel Home; pilihan terpilih secondaryContainer |
| Preflight | Modal bottom sheet, list row label-nilai, `tertiaryContainer` peringatan, filled + text button | Data sama ringkasnya dengan hero |
| Proses | Wavy progress indicator, loading indicator untuk langkah singkat, stepper teks jujur | Lottie cepat; tidak ada persen karangan |
| Berhasil/Gagal | Container semantik primary/error, filled button | Lottie sekali jalan, lalu diam |
| Logs | Search bar M3, filter chip tonal (tanpa outline), list monospace, FAB/tonal ekspor | Empty state Lottie diam |
| History | List item + tag tonal, filter hasil, ringkasan boot ini | Empty state Lottie menjauh |
| Extras/Settings | List item + switch M3, pratinjau seed Monet, pilihan bahasa | Toggle Monet dengan pratinjau warna peran |
| About | List item, logo tanpa tile, kredit lisensi | Kredit Shark-en, Khaliq, Fluent Emoji MIT, Lottie |
| Navigasi | Navigation bar; floating toolbar hanya kontekstual | Tidak tampil bersamaan dengan navigation bar |

Connected button group resmi hanya dipakai bila benar-benar kompak (mis. filter Logs 3 opsi); untuk 7 root manager, segmented 3 baris diganti satu panel Home + halaman Root manager sendiri karena memakan ruang dan detail status/versi butuh ruang.
