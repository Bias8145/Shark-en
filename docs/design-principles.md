# Shark-en — Prinsip Desain: 0% AI Slop

Tanggal: 2026-12-20
Branch: `test`

Tujuan dokumen ini sederhana: UI Shark-en harus terasa dirancang untuk satu aplikasi spesifik — alat root kernel untuk perangkat tertentu — bukan template generik yang bisa ditempel ke aplikasi apa pun.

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
10. **Logo dari konstruksi geometris, bukan ilustrasi generik.** Satu bentuk sirip yang dipotong dari grid lingkaran dengan garis air sebagai negative space. Harus tetap terbaca pada 24dp dan bekerja sebagai monochrome themed icon.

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
