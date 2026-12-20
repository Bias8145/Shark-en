# Audit Keseluruhan dan UI/UX Shark-en

- Repository: `Bias8145/Shark-en`
- Branch: `test` (dibuat dari `material3`)
- Commit yang diaudit: `1f251540d45d106f7eeefb5420028777539d16d9`
- Tanggal: 20 Desember 2026
- Metode: audit statis terhadap source Android, struktur repository, workflow CI, dokumentasi, dan screenshot yang ada di repository.
- Batasan: APK tidak di-build dan tidak dijalankan pada perangkat dalam audit ini, sehingga perilaku runtime, performa, dan kompatibilitas perangkat belum terverifikasi.

## Ringkasan eksekutif

Shark-en sudah memiliki fondasi fitur yang kuat: status backend, pilihan root manager, Extras, Manual, Logs, History, update checker dengan verifikasi SHA-256 dan signature, serta halaman lisensi. History juga ditulis secara durable dengan fsync sehingga catatan tetap tersimpan bila perangkat reboot.

Kekurangan terbesar bukan jumlah fitur, melainkan:

1. Belum ada preflight dan status kompatibilitas yang jelas sebelum aksi berisiko.
2. UI branch `material3` belum benar-benar memakai Material 3.
3. Hierarki aksi utama dan makna label tombol masih membingungkan.
4. Aksesibilitas, lokalisasi, dan layout layar lebar belum merata.
5. `MainActivity.kt` terlalu besar dan belum didukung test serta CI yang memadai untuk branch ini.

## Kekuatan saat ini

- Status otorisasi Shizuku/Stellar ditampilkan secara menonjol di Home.
- Pilihan manager, Extras, dan Manual mudah ditemukan dari Home.
- Logs dan History membantu proses troubleshooting dan pelaporan hasil.
- Manual tersedia di dalam aplikasi.
- Update checker memverifikasi SHA-256 dan signature APK sebelum instalasi.
- Lisensi proyek dan dependensi pihak ketiga ditampilkan cukup lengkap.
- History memakai fsync untuk mengurangi kehilangan log saat panic/reboot.
- README memuat peringatan instabilitas dan status verifikasi perangkat secara eksplisit.

## Temuan prioritas

| ID | Prioritas | Area | Temuan |
| --- | --- | --- | --- |
| A1 | P0 | Keselamatan UX | Belum ada preflight checklist sebelum root |
| A2 | P0 | Status | Status kompatibilitas perangkat/kernel dan stabilitas profil belum menjadi informasi utama |
| A3 | P1 | Design system | Branch `material3` memakai COUI alpha dan warna hardcoded, bukan Material 3 |
| A4 | P1 | Hierarki aksi | Tombol Wireless ADB dan root sama menonjol; label tombol kadang tidak sama dengan aksi klik |
| A5 | P1 | Feedback proses | Status berjalan hanya “Running…” tanpa tahapan dan elapsed time |
| A6 | P1 | Extras | Toggle berisiko kurang penjelasan; sebagian default aktif |
| A7 | P1 | Aksesibilitas | Semantik switch/expandable, swipe-only export, font scaling, dan kontras perlu diuji |
| A8 | P1 | Lokalisasi | Ada string hardcoded bahasa Inggris; belum ada bahasa Indonesia |
| A9 | P2 | Arsitektur informasi | Extras sebenarnya Settings; Logs dan History tumpang tindih |
| A10 | P2 | Identitas fork | Source, feedback, dan update masih mengarah ke upstream |
| A11 | P2 | Maintainability | `MainActivity.kt` sekitar 3.723 baris dan mencampur UI, state, serta logika |
| A12 | P2 | Kualitas | Belum ada unit/instrumented test; CI branch ini belum terpicu dan hanya assemble debug |
| A13 | P2 | Dokumentasi | Screenshot README masih versi 2.5.2, sedangkan aplikasi 2.6.4 |
| A14 | P3 | Adaptivitas | Belum terlihat layout khusus tablet, foldable, dan landscape |

## Detail temuan

### A1. Belum ada preflight sebelum aksi berisiko

Tombol utama langsung menjalankan flow. Pengguna belum melihat ringkasan konfigurasi dan risiko dalam satu tempat, misalnya manager terpilih, kecocokan kernel, status stabilitas profil, opsi Extras yang aktif, peringatan satu percobaan per boot, instruksi cold reboot setelah gagal, serta risiko panic/reboot.

Rekomendasi: tampilkan bottom sheet “Review before rooting” sebelum eksekusi. Sheet tersebut harus memuat checklist perangkat, manager, backend, opsi aktif, dan peringatan kontekstual. Tombol konfirmasi harus memakai label spesifik, misalnya “Root with KernelSU”.

### A2. Status utama belum cukup informatif

Kartu status terutama menunjukkan backend terotorisasi. Informasi yang lebih penting sebelum root adalah:

- perangkat dan kernel didukung persis atau tidak;
- profil stable, experimental, atau verifikasinya masih pending;
- manager terpilih sudah terpasang dan kompatibel atau belum;
- root sudah aktif atau belum.

Detail perangkat saat ini berada di kartu yang harus diperluas. Peringatan khusus juga hanya muncul untuk beberapa jenis exploit.

Rekomendasi: hero status menampilkan chip kompatibilitas, manager, dan status root. Bila kernel tidak cocok, CTA root dinonaktifkan dengan alasan yang jelas. Bila profil experimental, banner risiko harus selalu terlihat.

### A3. Belum benar-benar Material 3

`app/app/build.gradle.kts` tidak memuat dependency `androidx.compose.material3`. UI memakai COUI `0.0.1-alpha7` dan banyak warna hex hardcoded bernuansa bronze/cokelat di `MainActivity.kt`.

Dampaknya:

- tidak ada dynamic color;
- tidak ada pilihan tema dan aksen yang konsisten;
- token warna, tipografi, shape, dan elevation belum terpusat;
- perubahan tema berisiko tidak konsisten antarlayar;
- ketergantungan pada library UI alpha menambah risiko kompatibilitas.

Rekomendasi: pilih satu arah secara eksplisit. Gunakan Material 3 Expressive bila branch ini memang ditujukan untuk Material 3, atau dokumentasikan COUI sebagai design system resmi dan sesuaikan nama branch/dokumentasi.

### A4. Hierarki dan label aksi utama membingungkan

Tombol Wireless ADB dan root memiliki bobot visual yang hampir sama. Saat backend belum siap, tombol kanan berlabel “One-click root” tetapi kliknya membuka pairing Wireless ADB. Label Wireless ADB juga sama saat sudah terhubung maupun belum.

Rekomendasi: satu CTA utama full-width mengikuti langkah berikutnya yang benar, misalnya “Pair Wireless ADB”, “Grant Shizuku”, atau “Root with KernelSU”. Wireless ADB menjadi aksi sekunder. Label harus selalu mencerminkan hasil klik.

### A5. Feedback proses berjalan terlalu minim

Saat busy, pengguna hanya melihat “Running…”. Belum ada tahapan proses, waktu berjalan, status terakhir, atau penjelasan apakah aman meninggalkan aplikasi.

Rekomendasi: tampilkan stepper proses, elapsed time, dan ringkasan log terakhir. Sediakan jalan cepat ke Logs tanpa menghilangkan status proses di Home.

### A6. Toggle Extras kurang menjelaskan konsekuensi

Opsi seperti auto-root on boot, soft reboot, menonaktifkan security popup, unload kernel security guard, SUSFS, dan VFS belum semuanya memiliki summary. Menonaktifkan security popup dan unload guard juga default aktif.

Rekomendasi: setiap toggle berisiko memiliki deskripsi singkat, tingkat risiko, dan konfirmasi saat pertama kali diaktifkan. Pengaturan yang memengaruhi flow root juga harus diringkas pada preflight.

### A7. Aksesibilitas perlu pengujian dan perbaikan

Hal yang perlu diverifikasi:

- semantik switch karena toggle dilakukan melalui klik baris dan switch menerima `onCheckedChange = null`;
- role dan expanded state pada baris Device & System;
- export History yang hanya ditemukan melalui swipe;
- ketahanan layout pada font scale besar, terutama kartu status dan bottom navigation yang tingginya relatif fixed;
- kontras teks summary di atas kartu bronze pada mode terang dan gelap;
- target sentuh dan urutan fokus TalkBack.

Rekomendasi: tambahkan aksi Export yang terlihat, semantics yang eksplisit, serta pengujian TalkBack, font scale 1.3–2.0, dan kontras WCAG.

### A8. Lokalisasi belum lengkap

Aplikasi memiliki resource bahasa Inggris dan Mandarin, tetapi beberapa teks baru masih hardcoded bahasa Inggris, misalnya “Device & System”, “Device Model”, “Android Version”, dan “System Diagnostics”. Bahasa Indonesia belum tersedia.

Rekomendasi: pindahkan semua string UI ke resource, tambahkan `values-in`, dan tambahkan pemeriksaan string hardcoded dalam proses review/CI.

### A9. Arsitektur informasi dapat disederhanakan

Bottom navigation berisi Home, Logs, History, dan About. Extras dan Manual berada di Home, padahal Extras berfungsi sebagai Settings. Logs dan History berkaitan erat tetapi belum memiliki pencarian, filter, atau hubungan navigasi yang jelas.

Rekomendasi: ubah Extras menjadi Settings, pertimbangkan penggabungan Logs dan History menjadi Activity, serta tambahkan pencarian pada Manual, Logs, dan History.

### A10. Identitas fork dan upstream membingungkan

Tombol View source dan Feedback membuka repository upstream `kpgc10kai/Shark-en`. Update checker juga mengambil release upstream. Untuk fork `Bias8145/Shark-en`, pengguna dapat bingung mengenai tempat melapor dan sumber update yang resmi.

Rekomendasi: jelaskan hubungan fork dan upstream di About, pisahkan tombol source fork, feedback fork, dan upstream, lalu tentukan sumber update yang resmi.

### A11. MainActivity terlalu besar

`MainActivity.kt` sekitar 3.723 baris dan mencampur state, navigasi, UI, dialog, update, pairing, history, serta logika flow. Ada pula komponen yang tampaknya duplikatif atau tidak terpakai, misalnya `InfoCard`, `SystemDiagnosticsCard`, dan parameter `stackColor` yang tidak digunakan pada `HomeStackCard`.

Rekomendasi: pecah berdasarkan fitur dan lapisan, misalnya `home`, `settings`, `activity`, `about`, `update`, dan `pairing`, dengan state holder/ViewModel terpisah dari composable.

### A12. Test dan CI belum memadai

Di `app/src` hanya terdapat `main`; belum ada unit test atau instrumented test. Workflow Android hanya menjalankan `assembleDebug` dan terpicu untuk branch `english-ui-strings`, `main`, dan `v2.1-en`, sehingga `material3` dan `test` tidak tercakup pada push.

Rekomendasi: tambahkan branch aktif ke CI, jalankan lint dan unit test, gunakan version catalog, dan tambahkan screenshot test untuk layar utama pada mode terang/gelap serta font scale besar.

### A13. Dokumentasi visual tertinggal

Screenshot README menampilkan versi 2.5.2 dan palet biru-hitam, sedangkan aplikasi saat ini 2.6.4 dengan palet bronze. README juga sangat besar dan tabel perangkat sulit dipindai. Folder `docs` mencampur manual pengguna, catatan internal, evidence, dan analisis teknis tanpa indeks yang jelas.

Rekomendasi: perbarui screenshot setiap rilis besar, buat indeks dokumentasi, pisahkan dokumen pengguna dan maintainer, serta pertimbangkan `CONTRIBUTING.md`, `SECURITY.md`, dan issue template.

### A14. Layout adaptif belum terlihat

UI tampak dirancang untuk ponsel portrait. Belum terlihat penyesuaian khusus untuk tablet, foldable, landscape, atau jendela lebar.

Rekomendasi: gunakan lebar konten maksimum, navigation rail pada layar lebar, dan layout dua kolom untuk status serta detail perangkat.

## Fitur yang disarankan

Prioritas fitur berikutnya:

1. Compatibility checker dengan status stable/experimental/unsupported.
2. Manager checker: status instalasi, versi, dan tombol buka.
3. Preflight checklist sebelum root.
4. Permission center untuk overlay, accessibility, notifikasi, install packages, dan auto-root.
5. Diagnostics bundle dengan redaksi data sensitif sebelum dibagikan.
6. Filter, pencarian, retensi, dan hapus semua pada History.
7. Konfirmasi sebelum menghapus history.
8. Pencarian dan daftar isi Manual.
9. Pengaturan tema, bahasa, dan channel update.
10. Empty state yang memberikan aksi berikutnya.

## Urutan perbaikan yang disarankan

1. Preflight, kompatibilitas, dan status manager/root.
2. Design token dan keputusan Material 3 versus COUI.
3. Hierarki CTA dan feedback proses.
4. Aksesibilitas, bahasa Indonesia, dan string resource.
5. Penyederhanaan navigasi dan identitas fork.
6. Refactor `MainActivity`, test, dan CI.
7. Pembaruan screenshot serta struktur dokumentasi.

Rencana implementasi redesign dirinci pada dokumen terpisah `docs/redesign-ui-ux-plan.md`.
