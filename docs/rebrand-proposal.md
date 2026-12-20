# Rebrand: Falcate

Tanggal: 2026-12-20
Status: nama dipilih pengguna pada 2026-12-20
Menggantikan usulan "Sirip" dan "Selach" sebelumnya atas permintaan nama berbahasa Inggris dan ikon tanpa shape.

## Rekomendasi

**Nama: Falcate**

- Istilah biologi untuk bentuk melengkung seperti sabit, dipakai untuk mendeskripsikan sirip punggung hiu. Nama mendeskripsikan bentuk logo glyph sirip, sehingga nama dan logo saling menjelaskan.
- Bahasa Inggris, satu kata, khas, dan tidak generik.
- Diucapkan kurang lebih "FAL-kayt".
- Tidak memakai kata "root" atau "shark" pada nama, sehingga tidak terdengar seperti aplikasi one-tap root generik dan tidak membatasi fungsi di masa depan.
- Deskriptor: **Falcate — kernel root, precisely.**
- Rilis rebrand: **3.0.0**, berkas `Falcate-3.0.0.apk`.

Alternatif yang dipertimbangkan:

- **Selach** — dari Selachimorpha, ordo hiu.
- **Isurus** — genus hiu mako. Tajam dan ilmiah.
- **Lamna** — genus hiu porbeagle. Pendek dan lembut.
- **Dorsal** — ditolak; sudah ada aplikasi Dorsal Shark Reports di Google Play dengan 210 ribu instalasi, di ruang hiu yang sama.
- **Mako** — ditolak; sudah ada MakoSU, manajer root kernel, sehingga terlalu dekat.
- **Finroot** — ditolak; sudah dipakai produk keuangan dan terdengar generik.
- **Sirip** — ditolak pengguna; nama harus berbahasa Inggris.

Pencarian awal pada 2026-12-20 tidak menemukan aplikasi Android bernama Falcate. Ini bukan jaminan ketersediaan merek; pemeriksaan merek tetap diperlukan sebelum rilis publik.

## Logo: glyph saja, tanpa shape

- Logo adalah hiu utuh Fluent Emoji Flat (Microsoft, MIT) yang diwarnai ulang palet Material 3: badan primary pekat, perut terang, insang tertiary **tanpa wadah**: tanpa rounded square, tanpa lingkaran, tanpa tile, tanpa latar container.
- Di header, splash, About, dan dialog instalasi, glyph tampil polos di atas surface dengan warna `primary`.
- Wordmark "Falcate" di samping atau di bawah glyph, tanpa dekorasi.
- Themed icon Android memakai glyph yang sama sebagai lapisan monochrome, sehingga sistem mewarnainya mengikuti wallpaper.
- Catatan teknis: launcher Android selalu menerapkan mask shape pada adaptive icon; itu keputusan sistem, bukan bagian logo. Untuk meminimalkan kesan shape, lapisan background adaptive icon dibuat polos satu warna surface dan glyph dibuat dominan, sementara semua permukaan di dalam aplikasi benar-benar tanpa shape.

## Acuan desain

- Redesign memakai referensi resmi Google Material 3 Expressive: m3.material.io, Android Developers, Material Theme Builder, dan Material 3 Design Kit resmi di Figma.
- Pemetaan komponen resmi ke layar Falcate dan checklist penerimaannya ada di `docs/design-principles.md`.

## Tema Monet

- Fitur tema Monet (dynamic color Android 12+): warna aplikasi mengikuti wallpaper melalui `dynamicDarkColorScheme`/`dynamicLightColorScheme` Material 3.
- Toggle di Settings: Tema Monet, Logo mengikuti Monet, dan mode gelap.
- Logo di dalam aplikasi mengikuti primary/tertiary dinamis; ikon launcher memakai warna bawaan Falcate karena ikon statis.
- Di bawah Android 12 atau saat Monet dimatikan, aplikasi memakai palet bawaan Falcate.
- Warna semantik risiko (tertiary) dan kegagalan (error) tetap dibedakan dari warna dinamis.

## Permukaan yang direbrand

- Label aplikasi di launcher dan dialog instalasi Android.
- Ikon launcher: adaptive icon, monochrome themed icon, dan ikon notifikasi.
- Splash screen dan header aplikasi.
- Halaman About, Manual, dan seluruh copy yang menyebut Shark-en.
- Nama berkas APK dan judul rilis GitHub.
- README, screenshot, dan dokumentasi.
- Kredit asal-usul tetap dicantumkan di About dan lisensi: berbasis Shark-en dan proyek hulunya, sesuai lisensi masing-masing.

## About dan kredit

Halaman About mempertahankan Shark-en sebagai asal-usul, dan menambahkan Khaliq sebagai developer mod/rebrand:

> **Falcate** 3.0.0
> Kernel root, precisely.
>
> Dikembangkan oleh **Khaliq** — mod dan rebrand dari **Shark-en**.
> Falcate adalah redesign dan rebrand UI/UX dari Shark-en. Fungsi root, payload, dan profil kernel berasal dari proyek Shark-en dan kontributornya, sesuai lisensi masing-masing.
>
> Ikon: Fluent Emoji Flat shark, Microsoft, MIT.

- Nama Shark-en hanya muncul di About, lisensi, dan kredit — bukan di label aplikasi, instalasi, header, atau splash.
- Kredit Khaliq ditulis sebagai developer mod/rebrand, bukan sebagai penulis asli fungsi root.

## Yang sengaja tidak diubah

- **applicationId/package name dan signing key dipertahankan.** Menggantinya membuat Android menganggapnya aplikasi baru: pengguna tidak bisa update di tempat, data dan pengaturan hilang, dan dua aplikasi bisa terpasang bersamaan. Rebrand visual tidak membutuhkan itu.
- Fungsi root, payload, profil kernel, backend, dan integrasi manager tidak berubah; ini redesign dan rebrand UI/UX saja.
- Nama repository GitHub tidak diganti pada tahap ini. Rename repo dapat dilakukan terpisah setelah rilis, dengan memeriksa tautan update dan dokumentasi.

## Perhatian: kanal update

Jika pemeriksa update saat ini menunjuk rilis Shark-en hulu, rebrand harus memutuskan salah satu:

1. Arahkan update ke rilis Falcate sendiri, atau
2. Matikan pemeriksa update sampai kanal Falcate siap.

Menampilkan nama Falcate tetapi mengunduh update bernama Shark-en akan membingungkan dan merusak kepercayaan. Keputusan ini adalah perubahan perilaku kecil yang perlu persetujuan eksplisit, terpisah dari rebrand visual.
