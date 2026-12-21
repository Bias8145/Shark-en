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

## Revisi 2026-12-21 11:44 — anti-overlap + Lottie fungsional dari sumber lain

Masukan pengguna: "Usahakan jangan ada overlap. Lalu lottie animasi ambil dari sumber lain yang relevan dengan fungsi, jadi logo tidak redudan". Bagian ini **menggantikan** pemetaan Lottie hiu di atas: hiu hanya logo (header, splash, launcher, About), bukan animasi hero/proses/empty state. Implementasi menunggu persetujuan; kode aplikasi belum diubah pada revisi ini.

### Temuan overlap (mockup + kode v2 commit 1dbd808)

| Layar | Temuan | Bukti |
| --- | --- | --- |
| Home hero (mockup) | Animasi `position:absolute; right:10px; top:14px` (86px + label) melayang di atas headline, substatus, dan baris data; gerak swim `translateX(-14px)` makin masuk ke teks; `overflow:hidden` hero memotong animasi di tepi radius | `.lottie` + `.hero` di mockup lama |
| Home hero (kode) | `Row` teks `weight(1f)` + `FalcateLottie` 116×72dp tanpa spacer: headline/substatus terdesak dan wrap sempit, memburuk pada font scaling besar dan bahasa dengan kata panjang | `StatusCard()` di `MainActivity.kt` baris ±1375–1406 |
| Home data | Nilai label–nilai tanpa `min-width:0`/truncasi: kernel/build panjang menabrak label; di kode label tetap 92dp + nilai ellipsis 2 baris (sudah lebih baik, pertahankan) | `.data b` mockup; `HeroInfoRow()` kode |
| Panel Home / manager | Teks baris tanpa `min-width:0` bisa mendorong chevron/chip status `nowrap` keluar; chip "Terpasang/Terpilih" bersaing ruang dengan nama + versi | `.navrow`, `.mrow`, `.status` |
| Logs/History | Baris chip filter tidak wrap: 4 chip (Semua/Info/Peringatan/Error) overflow di lebar sempit/font besar; teks log monospace tanpa `overflow-wrap` menembus kartu | `.chips`, `.log` |
| Preflight sheet | Sheet menempel di aliran layar tanpa jarak aman bawah; CTA/Batal dekat tepi bawah dan bottom nav | mockup preflight; implementasi wajib `navigationBarsPadding`/inset sheet |
| CTA + bottom nav | Konten Home panjang (hero + CTA + tonal + panel) berdesakan dengan navigation bar; di kode sudah benar memakai `contentPadding` dari scaffold + 24dp bawah — pertahankan, jangan kurangi | `HomeScreen()`/`ManagerScreen()` `contentPadding` |
| Empty state | Tag label animasi menempel di bawah animasi yang bergerak (jump/sink) sehingga terasa bertabrakan; empty state tidak punya slot animasi tetap | `.empty`, `.tag` |
| Extras | Baris switch + teks panjang tanpa `min-width:0`; titik seed Monet ukuran tetap bisa overflow di layar sempit | `.row`, `.seeds` |
| Splash | `padding-top` tetap 150px: di layar pendek logo + wordmark terdorong ke bawah/berdesakan | mockup splash |

### Aturan anti-overlap yang dikunci

1. **Tidak ada elemen absolut di atas teks.** Animasi selalu di aliran layout dengan slot tetap (hero 76–88dp persegi, empty state 96dp, proses/berhasil/gagal 120dp) dan jarak minimal 16dp dari teks. Di Compose: `Row` dengan `Spacer(16.dp)` atau `Arrangement.spacedBy(16.dp)`, teks `weight(1f)`, animasi `size` tetap — bukan `Box` bertumpuk/`offset`.
2. **Teks boleh menyusut, kontrol tidak.** Setiap kolom teks di baris flex/`Row` memakai `min-width:0` (web) / `weight(1f)` (Compose); chip status, chevron, switch, radio ukurannya tetap dan tidak pernah terdorong keluar.
3. **Truncasi jujur.** Headline maks 2 baris, substatus 2 baris, nilai data (kernel/profil) ellipsis 1–2 baris + tombol salin untuk nilai penuh; label data lebar tetap 84–92dp.
4. **Chip dan seed membungkus.** Filter chip `flex-wrap`/flow layout; tidak ada baris chip yang overflow.
5. **Safe area selalu.** Konten scroll memakai inset scaffold + minimal 24dp di bawah; sheet preflight memakai inset navigasi; CTA tidak pernah di bawah navigation bar.
6. **Font scaling diuji** pada hero, panel, halaman manager, dan sheet pada skala 1,0 / 1,3 / 2,0: layout harus tumbuh vertikal (scroll), bukan tumpang tindih.
7. **Animasi tidak keluar slotnya.** Gerak Lottie/CSS dibatasi di dalam slot; tidak ada translasi yang masuk ke area teks; reduce motion = frame statis di slot yang sama.

### Lottie fungsional per keadaan (sumber lain, logo tidak redundan)

Semua kandidat halaman sumbernya terverifikasi 2026-12-21 bertuliskan "Free to use under the Lottie Simple License" (boleh komersial, boleh dimodifikasi, atribusi tidak wajib tapi dianjurkan — tetap dikreditkan di About). Premium/IconScout tidak dipakai. Warna akhir dipetakan ke token M3/Monet via dynamic properties; bila warna aset tidak bisa dipetakan bersih, aset diganti kandidat cadangan atau dibuat orisinal sederhana, bukan dipaksa.

| Keadaan | Fungsi animasi | Kandidat | Kreator | Lisensi | URL sumber |
| --- | --- | --- | --- | --- | --- |
| Hero siap/root | Shield + check: aman, terverifikasi, siap | Shield check | Louie | Lottie Simple License | https://lottiefiles.com/free-animation/shield-check-WfGBOiZIDy |
| Menunggu backend | Pulse koneksi: mencari/menunggu sambungan | Connection Pulse | Tcharles Coutinho | Lottie Simple License | https://lottiefiles.com/free-animation/connection-pulse-HZhXBMIrV7 |
| Proses root | Gear berputar + wavy progress resmi M3 + langkah jujur | Gear Loading | Tony | Lottie Simple License | https://lottiefiles.com/free-animation/gear-loading-eCqWfWLyC8 |
| Berhasil | Checkmark lingkaran sekali jalan | Success Checkmark Circle Icon | Tiana | Lottie Simple License | https://lottiefiles.com/free-animation/success-checkmark-circle-icon-rltKzUBbxq |
| Gagal | Lingkaran error/fail, `errorContainer`, tanpa animasi meriah | Simple circle error or fail | Luis Pérez | Lottie Simple License | https://lottiefiles.com/free-animation/simple-circle-error-or-fail-ecULF4AbyT |
| Empty Logs / tidak ada hasil | Dokumen + kaca pembesar: pencarian log kosong | Search and Empty | Sokaina Baouch | Lottie Simple License | https://lottiefiles.com/free-animation/search-and-empty-animation-fCdrOtuzn2 |
| Empty History | Riwayat + jam: belum ada percobaan | History | Cyril | Lottie Simple License | https://lottiefiles.com/free-animation/history-9dCXF2tH81 |
| Extras/Monet | Palet warna: pratinjau tema Monet | Color palette | Houssem Ismail | Lottie Simple License | https://lottiefiles.com/free-animation/color-palette-6K6nG5DNb8 |
| Splash/header/launcher | Logo hiu utuh multiwarna (statis) | Fluent Emoji Flat shark | Microsoft | MIT | — (aset logo yang sudah dipakai) |

Cadangan terverifikasi lisensi sama bila kandidat utama tidak cocok gaya/warna: shield "Secured Shield" oleh Shahariar Arifin Imran (https://lottiefiles.com/free-animation/secured-shield-66CsbnvZ0x), pulse wifi oleh salmanaziz0311+lottiefiles (https://lottiefiles.com/free-animation/smooth-animated-wifi-icon-3yUKRRW6oG), gear "Rotating Gears" oleh Creator (https://lottiefiles.com/free-animation/rotating-gears-loading-fRRTPbcT8a), checkmark oleh Dheerendra (https://lottiefiles.com/free-animation/success-checkmark-ihfL5K7TfI), warning oleh Luis Pérez (https://lottiefiles.com/free-animation/simple-circle-alert-or-warning-r6EYMvE0T8), dokumen kosong oleh Kazi (https://lottiefiles.com/free-animation/empty-file-or-document-CyPZwxu5SN), jam oleh Siterror (https://lottiefiles.com/free-animation/clock-JBxpebTS1o), palet oleh Aravind Chowdary (https://lottiefiles.com/free-animation/color-palette-SOYWOlBBPy).

Atribusi About (satu baris ringkas + daftar di lisensi): "Animasi: Louie, Tcharles Coutinho, Tony, Tiana, Luis Pérez, Sokaina Baouch, Cyril, Houssem Ismail — Lottie Simple License." Salinan lisensi + URL sumber disimpan di repo saat aset diunduh untuk implementasi.

### Dampak implementasi (setelah persetujuan)

- Ganti enam aset Lottie hiu orisinal v2 (`swim/wait/fast/success/fail/idle`) dengan aset fungsional di atas; enum keadaan dipertahankan, isinya diganti. Fallback gagal muat = ikon Material Symbols sesuai fungsi (shield/wifi/gear/check/warning/search/history/palette), bukan logo hiu.
- Hero: slot animasi tetap 76–88dp + spacer 16dp, headline/substatus `weight(1f)` maks 2 baris ellipsis.
- Chip filter Logs/History menjadi flow/wrap; teks log `overflow-wrap:anywhere`.
- Uji font scaling 1,3 dan 2,0 + layar sempit sebelum rilis; tidak ada `Box` bertumpuk untuk animasi di atas teks.

## Revisi 2026-12-21 11:49 — sekat tonal panel siap root

Masukan pengguna: "Untuk panel siap root, aku ingin ada sekat sekat setiap tulisan dan keterangan".

Keputusan: panel "Siap untuk root / Ready to root" tidak lagi berupa baris label–nilai telanjang di atas `primaryContainer`. Setiap tulisan dan keterangan punya sekatnya sendiri:

- **Zona status tersekat:** headline + substatus + slot Lottie shield berada dalam satu sub-panel tonal (`onPrimaryContainer` 13% di atas `primaryContainer`, radius large 16–20dp), terpisah jelas dari blok data di bawahnya. Slot Lottie tetap 76–88dp, jarak teks–animasi ≥16dp, anti-overlap dipertahankan.
- **Satu sub-panel per keterangan:** perangkat, kernel, profil, backend/manager, dan percobaan boot ini masing-masing sub-panel tonal sendiri radius medium 12dp, jarak antar-sub-panel 8dp. Label kecil uppercase di atas, nilai di bawahnya (`min-width:0`, truncasi maks 2 baris), sehingga tiap keterangan mudah dipindai tanpa membaca baris yang menyatu.
- **Tombol salin kernel** berada di dalam sub-panel kernel sebagai pill tonal di kanan nilai, tidak menabrak teks; nilai penuh tetap bisa disalin walau tampil terpotong.
- **Keadaan menunggu backend** memakai pola sama: zona status + sub-panel perangkat/backend/manager di atas `surfaceContainerHigh` dengan sub-panel `surfaceContainerLow`.
- **Pola sekat konsisten:** ringkasan preflight sheet memakai sub-panel per keterangan yang sama (`surfaceContainer` di atas sheet `surfaceContainerHigh`); halaman Root manager sudah satu kartu tonal per manager dengan status terpisah; satu panel Home Root manager+Extras+Manual kini tiap barisnya sub-panel tonal `surfaceContainer` di dalam panel `surfaceContainerLow`, jarak antar-baris 6dp.

Alasan sekat tonal, bukan garis: preferensi terkunci pengguna adalah Material 3 Expressive tanpa borderline/outline/divider. Sekat dibuat dari perbedaan tonal surface + radius + jarak sesuai panduan M3 Expressive Google (pemisahan lewat warna container dan bentuk), bukan divider line. Dengan Monet, seed berubah tetapi peran token tetap: hero `primaryContainer`, sub-panel turunan `onPrimaryContainer` alpha rendah atau `surfaceContainer` bertingkat, teks `onPrimaryContainer`/`onSurface`.

Pemetaan token implementasi (Compose): hero `primaryContainer` radius 28dp; zona status dan sel data `colorScheme.onPrimaryContainer.copy(alpha=0.13f)` radius 20/12dp; label `labelSmall` uppercase, nilai `bodyMedium` maks 2 baris ellipsis; jarak sel 8dp; tombol salin `FilledTonalButton` kecil / `TextButton` pill di dalam sel kernel. Uji font scaling 1,0/1,3/2,0: sel tumbuh vertikal, tidak overlap.

## Center-icon, batasan tulisan, ikon app kecil (2026-12-21)

Penegasan pengguna: "Semua harus center icon pada shape itu lalu pemetaan dan batasan setiap tulisan harus jelas agar ciamik. Icon apps kecil dan jangan mepet ke shape".

### Ikon launcher: center optik, kecil, tidak mepet

Pengukuran glyph hiu (alpha) sebelum perbaikan, kanvas adaptive 108dp: bbox 26–82 × 26–82 (56dp, ~52% kanvas) — bbox sudah tepat tengah, tetapi pusat massa visual (centroid alpha) di (56,4; 50,2), bergeser +2,4dp kanan dan −3,8dp atas dari pusat (54,54) karena hiu asimetris (kepala kiri, sirip/ekor kanan-atas). Itu sebabnya ikon terasa tidak center di dalam shape mask.

Perbaikan: glyph digeser −1,5dp horizontal dan +2,5dp vertikal (translate vector 22,8/22,8 → 21,3/25,3, scale tetap 1,95) pada adaptive foreground + monochrome, legacy PNG 5 densitas digenerate ulang dengan geser proporsional. Sesudah: bbox foreground mdpi 25–81 × 29–85, centroid (55,6; 52,9) — offset optik tersisa +1,6/−1,1dp, jauh lebih center tanpa bbox terlihat miring; glyph tetap ~52% kanvas, margin ≥23dp dari tepi, tidak mepet mask lingkaran/squircle. Legacy: centroid mdpi (24,5; 23,7) dari pusat 24. Splash memakai foreground yang sama.

### Semua ikon dalam shape center

Aturan dikunci untuk mockup dan implementasi: wadah ikon panel Root manager/Extras/Manual (42dp, ikon 22dp), chip status/filter, radio manager (titik tengah persis), tombol Salin, navigation bar (indikator + label kolom tengah), empty state, header logo, step dot — semua `align/justify center`, ikon `display:block` tanpa baseline shift, ukuran ikon proporsional wadah. Di Compose: `Box(contentAlignment = Center)` / `Icon` ukuran tetap di dalam wadah tetap, bukan padding asimetris.

### Pemetaan dan batasan setiap tulisan

Tiap label/nilai/keterangan punya zona tonal sendiri di semua layar (hero bersekat, panel, manager, preflight, Logs, History, Extras, About): label kecil uppercase vs nilai medium, `min-width:0`, truncasi maks 2 baris, jarak antar-zona 6–8px, kontrol (chip/radio/salin) tidak menyusut dan tidak menabrak teks. Baris Extras/About dan blok log kini sub-panel tonal sendiri di mockup.

## Perbaikan screenshot nyata 2026-12-21 13:21 WIB

Masukan pengguna: tombol Verify/root again + Wireless ADB dibuat kiri-kanan agar tidak makan space; panel ungu redundan dengan Device & System. Perbaikan: CTA filled (weight 1,4) + Wireless ADB tonal (weight 1) sebaris tinggi sama; hero hanya sekat relevan root (Backend·Manager + Percobaan sebaris, Profil), DEVICE/KERNEL dihapus dari hero dan tetap ada + bisa disalin di kartu Device & System; Lottie shield dikontraskan (badan terang di primaryContainer); contentPadding bawah 40dp di atas floating nav; substatus/CTA Bahasa Indonesia disamakan.

## Blur tidak bekerja: diagnosis + perbaikan (2026-12-21)

Penyebab pasti: header/navigation berada di slot `topBar`/`bottomBar` Scaffold, di luar area konten `hazeSource`; tidak ada konten berwarna di belakang chrome sehingga Haze hanya menyampel background, ditambah tint Frost alpha 0,78 terlalu pekat. Perbaikan: chrome menjadi overlay di atas konten (header/nav melayang, konten scroll lewat di belakangnya, padding terukur dari tinggi chrome), tint diturunkan (Frost 0,55 / Glass 0,32 / iPhone 0,45 / Morph 0,48), radius Frost 32dp, default blur ON Frost. Referensi resmi: m3.material.io app bars (container surface, on-scroll surface container, flexible app bar), Android Developers Material 3 Compose (SearchBar, Snackbar), Figma Material 3 Design Kit resmi Google untuk token bentuk/warna. Fitur resmi ditambah: SearchBar Logs, Snackbar undo pilihan manager. Shield didesain ulang: badan terang token on-container, inner container, checkmark draw-on, ring pulse halus, tint dinamis Monet.

## Kunci root menggantikan shield + checklist 0% AI-like (2026-12-21)

Pengguna menolak shield generik. Keadaan siap memakai kunci akses root orisinal (putaran masuk spring, checkmark draw-on, tint token on-container/container/tertiary, reduce motion frame akhir); baris Root manager ikon VpnKey sekeluarga. Checklist anti-AI-slop terverifikasi: tanpa gradasi/blob/dekorasi generik (grep Brush/gradient kosong), emphasized hanya headline/CTA, label kecil + nilai medium, spacing 4/8dp, inset 20dp sejajar, warna peran semantik, ikon satu keluarga Material Symbols, copy spesifik bahasa konsisten, status data nyata, blur hanya fitur pilihan pengguna. Fitur saran diterapkan: Snackbar undo manager, SearchBar resmi Logs, salin kernel di Device & System, haptic CTA; floating toolbar kontekstual dicatat usulan saja (risiko overlap floating nav). Compatibility blocking/update channel hanya usulan, tidak diimplementasikan.
