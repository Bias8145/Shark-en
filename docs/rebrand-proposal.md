# Usulan Rebrand: Sirip

Tanggal: 2026-12-20
Status: usulan, menunggu persetujuan nama

## Rekomendasi

**Nama: Sirip**

- Bahasa Indonesia untuk fin; satu kata, mudah diucapkan, mudah dicari, dan langsung terhubung ke logo sirip hiu.
- Tidak memakai kata "root" pada nama, sehingga tidak terdengar seperti aplikasi one-tap root generik dan tidak membatasi fungsi di masa depan.
- Deskriptor: **Sirip — root kernel, tanpa drama.**
- Logo: `mdi:shark-fin` dari Material Design Icons (Pictogrammers), lisensi Apache 2.0, di atas `primaryContainer` Material 3 Expressive. Versi monochrome untuk themed icon Android.
- Rilis rebrand: **3.0.0**, berkas `Sirip-3.0.0.apk`.

Alternatif yang dipertimbangkan:

- **Dorsal** — teknis dan global, tetapi generik dan kurang khas Indonesia.
- **Selach** — dari Selachimorpha (ordo hiu), khas tetapi sulit diucapkan dan dieja.
- **Finroot** — ditolak; nama ini sudah dipakai produk keuangan dan terdengar generik.

Pencarian awal pada 2026-12-20 tidak menemukan aplikasi root Android bernama Sirip. Ini bukan jaminan ketersediaan merek; pemeriksaan merek dan nama paket tetap diperlukan sebelum rilis publik.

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

1. Arahkan update ke rilis Sirip sendiri, atau
2. Matikan pemeriksa update sampai kanal Sirip siap.

Menampilkan nama Sirip tetapi mengunduh update bernama Shark-en akan membingungkan dan merusak kepercayaan. Keputusan ini adalah perubahan perilaku kecil yang perlu persetujuan eksplisit, terpisah dari rebrand visual.
