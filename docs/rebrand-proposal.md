# Usulan Rebrand: Selach

Tanggal: 2026-12-20
Status: usulan revisi, menunggu persetujuan nama
Menggantikan usulan "Sirip" sebelumnya atas permintaan nama berbahasa Inggris dan ikon tanpa shape.

## Rekomendasi

**Nama: Selach**

- Dari **Selachimorpha**, ordo hiu. Bahasa Inggris/internasional, satu kata, khas, dan tidak generik.
- Diucapkan kurang lebih "seh-LAK".
- Tidak memakai kata "root" atau "shark" pada nama, sehingga tidak terdengar seperti aplikasi one-tap root generik dan tidak membatasi fungsi di masa depan.
- Deskriptor: **Selach — kernel root, precisely.**
- Rilis rebrand: **3.0.0**, berkas `Selach-3.0.0.apk`.

Alternatif:

- **Isurus** — genus hiu mako. Tajam dan ilmiah.
- **Lamna** — genus hiu porbeagle. Pendek dan lembut.
- **Dorsal** — ditolak; sudah ada aplikasi Dorsal Shark Reports di Google Play dengan 210 ribu instalasi, di ruang hiu yang sama.
- **Mako** — ditolak; sudah ada MakoSU, manajer root kernel, sehingga terlalu dekat.
- **Finroot** — ditolak; sudah dipakai produk keuangan dan terdengar generik.
- **Sirip** — ditolak pengguna; nama harus berbahasa Inggris.

Pencarian awal pada 2026-12-20 tidak menemukan aplikasi atau perangkat lunak bernama Selach. Ini bukan jaminan ketersediaan merek; pemeriksaan merek tetap diperlukan sebelum rilis publik.

## Logo: glyph saja, tanpa shape

- Logo adalah glyph `mdi:shark-fin` (Material Design Icons, Pictogrammers, Apache 2.0) **tanpa wadah**: tanpa rounded square, tanpa lingkaran, tanpa tile, tanpa latar container.
- Di header, splash, About, dan dialog instalasi, glyph tampil polos di atas surface dengan warna `primary`.
- Wordmark "Selach" di samping atau di bawah glyph, tanpa dekorasi.
- Themed icon Android memakai glyph yang sama sebagai lapisan monochrome, sehingga sistem mewarnainya mengikuti wallpaper.
- Catatan teknis: launcher Android selalu menerapkan mask shape pada adaptive icon; itu keputusan sistem, bukan bagian logo. Untuk meminimalkan kesan shape, lapisan background adaptive icon dibuat polos satu warna surface dan glyph dibuat dominan, sementara semua permukaan di dalam aplikasi benar-benar tanpa shape.

## Permukaan yang direbrand

- Label aplikasi di launcher dan dialog instalasi Android.
- Ikon launcher: adaptive icon, monochrome themed icon, dan ikon notifikasi.
- Splash screen dan header aplikasi.
- Halaman About, Manual, dan seluruh copy yang menyebut Shark-en.
- Nama berkas APK dan judul rilis GitHub.
- README, screenshot, dan dokumentasi.
- Kredit asal-usul tetap dicantumkan di About dan lisensi: berbasis Shark-en dan proyek hulunya, sesuai lisensi masing-masing.

## Yang sengaja tidak diubah

- **applicationId/package name dan signing key dipertahankan.** Menggantinya membuat Android menganggapnya aplikasi baru: pengguna tidak bisa update di tempat, data dan pengaturan hilang, dan dua aplikasi bisa terpasang bersamaan. Rebrand visual tidak membutuhkan itu.
- Fungsi root, payload, profil kernel, backend, dan integrasi manager tidak berubah; ini redesign dan rebrand UI/UX saja.
- Nama repository GitHub tidak diganti pada tahap ini. Rename repo dapat dilakukan terpisah setelah rilis, dengan memeriksa tautan update dan dokumentasi.

## Perhatian: kanal update

Jika pemeriksa update saat ini menunjuk rilis Shark-en hulu, rebrand harus memutuskan salah satu:

1. Arahkan update ke rilis Selach sendiri, atau
2. Matikan pemeriksa update sampai kanal Selach siap.

Menampilkan nama Selach tetapi mengunduh update bernama Shark-en akan membingungkan dan merusak kepercayaan. Keputusan ini adalah perubahan perilaku kecil yang perlu persetujuan eksplisit, terpisah dari rebrand visual.
