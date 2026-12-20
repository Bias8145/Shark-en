# Rencana Redesign UI/UX Shark-en

- Repository: `Bias8145/Shark-en`
- Branch kerja: `test`
- Dasar audit: `docs/audit-ui-ux-2026-12-20.md`
- Tanggal: 20 Desember 2026
- Status: rencana, belum implementasi

## Tujuan

Redesign ini bertujuan membuat Shark-en terasa aman, jelas, dan modern tanpa menghilangkan karakter teknisnya. Pengguna harus dapat menjawab empat pertanyaan dalam beberapa detik:

1. Apakah perangkat dan kernel saya didukung?
2. Apakah profilnya stable atau experimental?
3. Apakah manager dan backend sudah siap?
4. Apa langkah berikutnya yang harus saya lakukan?

## Prinsip desain

1. **Safety before speed** — aksi berisiko selalu didahului ringkasan dan konfirmasi.
2. **One primary action** — satu CTA utama yang labelnya sama dengan aksi sebenarnya.
3. **Status, bukan sekadar dekorasi** — warna dan ikon selalu membawa makna status.
4. **Progressive disclosure** — ringkasan penting tampil dulu, detail teknis dapat diperluas.
5. **Accessible by default** — TalkBack, font scaling, kontras, dan target sentuh menjadi syarat rilis.
6. **Consistent system** — warna, tipografi, shape, spacing, dan komponen berasal dari design token.
7. **Fork identity jelas** — hubungan Shark-en fork dan upstream tidak membingungkan.

## Keputusan design system

### Rekomendasi utama: Material 3 Expressive

Gunakan `androidx.compose.material3` sebagai fondasi, dengan:

- dynamic color sebagai opsi;
- brand color Shark sebagai fallback;
- tema System / Light / Dark;
- token warna semantik: `success`, `warning`, `error`, `info`, dan `experimental`;
- tipografi Material 3 dengan penyesuaian terbatas;
- shape token untuk kartu, tombol, chip, dialog, dan bottom sheet;
- komponen standar untuk switch, menu, navigation bar/rail, dialog, dan progress.

COUI dapat dipertahankan sementara selama migrasi, tetapi komponen baru sebaiknya tidak menambah ketergantungan pada COUI. Migrasi dilakukan per layar agar risiko regresi terkendali.

### Palet yang disarankan

- Brand: deep navy dan teal sebagai identitas Shark.
- Success: hijau hanya untuk status berhasil/siap.
- Warning/experimental: kuning atau amber.
- Error/unsupported: merah.
- Info: biru.
- Surface: netral mengikuti tema, bukan bronze pada hampir semua kartu.

Warna tidak boleh menjadi satu-satunya pembawa makna; status juga harus memiliki ikon dan teks.

## Arsitektur informasi baru

Bottom navigation untuk ponsel:

1. **Home** — status, kompatibilitas, manager, CTA utama.
2. **Activity** — gabungan Logs dan History dengan filter.
3. **Manual** — panduan, pencarian, dan troubleshooting.
4. **Settings** — Extras, tema, bahasa, izin, dan update.
5. **About** dapat dipindah ke Settings atau tetap menjadi tab kelima bila frekuensi aksesnya tinggi.

Untuk layar lebar, gunakan navigation rail dan layout dua kolom.

## Redesign per layar

### Home

Struktur yang disarankan:

1. Header ringkas: nama aplikasi, versi, dan indikator update.
2. Hero status:
   - chip kompatibilitas: Stable / Experimental / Unsupported;
   - chip backend: Shizuku/Stellar ready atau belum;
   - chip manager: terpasang atau belum;
   - chip root: active/inactive.
3. Banner risiko kontekstual untuk profil experimental atau peringatan khusus perangkat.
4. CTA utama full-width sesuai langkah berikutnya:
   - “Pair Wireless ADB”;
   - “Grant Shizuku”;
   - “Install KernelSU”;
   - “Root with KernelSU”;
   - “Verify root”.
5. Aksi sekunder: Wireless ADB, buka manager, atau lihat log terakhir.
6. Kartu manager dengan pilihan, status instalasi, dan versi.
7. Kartu perangkat ringkas yang dapat diperluas untuk kernel, fingerprint, SELinux, dan diagnostik.

Kriteria penerimaan:

- Pengguna dapat melihat status kompatibilitas tanpa scroll dan tanpa membuka detail.
- CTA nonaktif selalu disertai alasan.
- Label CTA sama dengan aksi klik.

### Preflight bottom sheet

Sebelum root dijalankan, tampilkan:

- model dan codename;
- kernel dan profil yang cocok;
- status stable/experimental;
- manager terpilih dan status instalasinya;
- backend yang digunakan;
- opsi Extras yang aktif;
- peringatan satu percobaan per boot;
- instruksi cold reboot setelah gagal;
- risiko panic/reboot;
- checkbox persetujuan untuk profil experimental.

Tombol akhir memakai label spesifik dan warna sesuai tingkat risiko. Pengguna dapat kembali untuk mengubah manager atau pengaturan tanpa kehilangan konteks.

### Proses berjalan

Ganti label “Running…” dengan panel proses:

- stepper tahapan;
- elapsed time;
- status terakhir;
- tombol lihat log;
- penjelasan apakah aplikasi boleh ditinggalkan;
- hasil akhir yang jelas: sukses, gagal, atau perlu reboot.

Error harus memiliki penyebab yang dapat dipahami, langkah pemulihan, dan CTA yang relevan.

### Settings (pengganti Extras)

Kelompokkan pengaturan:

- **Rooting**: auto-root, soft reboot dan delay, SUSFS, VFS, hot-switch.
- **Safety**: security popup, unload guard, konfirmasi experimental.
- **Connection**: Wireless ADB pairing dan pairing helper.
- **Appearance**: tema, dynamic color, bahasa.
- **Permissions**: status dan penjelasan setiap izin sensitif.
- **Updates**: channel stable/experimental dan pemeriksaan manual.

Setiap toggle berisiko memiliki summary, badge risiko, dan konfirmasi saat pertama kali diaktifkan.

### Activity: Logs dan History

Gabungkan Logs dan History dengan segmented control:

- **Live log** untuk proses saat ini;
- **History** untuk riwayat run.

Tambahkan:

- pencarian;
- filter sukses/gagal/manager;
- export yang terlihat tanpa swipe;
- salin log;
- hapus satu, hapus semua, dan retensi otomatis;
- konfirmasi sebelum menghapus;
- redaksi data sensitif sebelum berbagi;
- empty state dengan aksi berikutnya.

### Manual

Manual perlu:

- daftar isi;
- pencarian;
- bagian Quick Start, Compatibility, Managers, Troubleshooting, dan Safety;
- tautan langsung ke pengaturan atau aksi terkait;
- penanda versi manual;
- konten yang dapat dilokalkan, bukan hanya satu file Markdown bahasa Inggris.

### About

About harus menjelaskan:

- identitas fork Bias8145;
- hubungan dengan upstream;
- versi aplikasi dan sumber update;
- tautan source fork, feedback fork, dan upstream secara terpisah;
- lisensi dan kredit;
- channel update yang sedang digunakan.

## Aksesibilitas dan lokalisasi

Syarat minimum:

- Semua string UI berada di resource.
- Tambahkan bahasa Indonesia (`values-in`) selain Inggris dan Mandarin.
- Switch, expandable row, tab, dan menu memiliki role/state yang benar.
- Semua aksi penting dapat dijangkau tanpa gesture tersembunyi.
- Target sentuh minimum 48dp.
- Kontras teks memenuhi WCAG AA.
- Layout tetap usable pada font scale 1.3, 1.6, dan 2.0.
- Status tidak hanya dibedakan oleh warna.
- Uji TalkBack untuk Home, preflight, Settings, dan Activity.

## Layout adaptif

- Ponsel portrait: bottom navigation dan satu kolom.
- Landscape/tablet/foldable: navigation rail, lebar konten maksimum, dan dua kolom.
- Home layar lebar: status dan CTA di kolom utama, perangkat/diagnostik di kolom samping.
- Dialog panjang berubah menjadi bottom sheet atau panel samping sesuai lebar layar.

## Rencana implementasi bertahap

### Fase 0 — Fondasi dan pengukuran

- Tambahkan branch `material3` dan `test` ke CI.
- Tambahkan lint, unit test, dan version catalog.
- Buat design token dan tema Material 3.
- Pindahkan string hardcoded ke resource.
- Tambahkan screenshot test untuk Home, Settings, Activity, dan About.

Hasil: fondasi aman untuk migrasi tanpa mengubah perilaku root.

### Fase 1 — Safety UX

- Tambahkan model status kompatibilitas stable/experimental/unsupported.
- Tambahkan manager installed/version checker.
- Redesign hero status dan CTA utama.
- Tambahkan preflight bottom sheet.
- Tambahkan panel proses dengan stepper dan elapsed time.
- Tambahkan penjelasan risiko pada toggle Extras.

Hasil: pengguna memahami kesiapan dan risiko sebelum menjalankan root.

### Fase 2 — Migrasi visual Material 3

- Migrasikan Home dan komponen bersama.
- Migrasikan Settings, Activity, Manual, dan About.
- Tambahkan tema System/Light/Dark dan dynamic color.
- Ganti warna hardcoded dengan token semantik.
- Perbarui ikon, empty state, dialog, menu, dan navigation.

Hasil: identitas visual konsisten dan tidak lagi bergantung pada palet bronze hardcoded.

### Fase 3 — Arsitektur informasi dan fitur pendukung

- Ubah Extras menjadi Settings.
- Gabungkan Logs dan History menjadi Activity.
- Tambahkan pencarian/filter/export/redaksi log.
- Tambahkan permission center.
- Tambahkan pencarian dan daftar isi Manual.
- Jelaskan identitas fork dan sumber update di About.

Hasil: navigasi lebih mudah dipelajari dan troubleshooting lebih cepat.

### Fase 4 — Aksesibilitas, lokalisasi, dan adaptivitas

- Tambahkan bahasa Indonesia.
- Audit TalkBack, kontras, font scaling, dan target sentuh.
- Tambahkan navigation rail dan layout dua kolom.
- Uji ponsel kecil, ponsel besar, foldable, tablet, portrait, dan landscape.

Hasil: UI usable untuk lebih banyak pengguna dan perangkat.

### Fase 5 — Refactor dan kualitas

- Pecah `MainActivity.kt` berdasarkan fitur.
- Pisahkan state holder/ViewModel dari composable.
- Hapus komponen mati dan duplikasi.
- Tambahkan unit test untuk status, preflight, update, dan history.
- Tambahkan screenshot test mode terang/gelap dan font besar.
- Perbarui screenshot README dan indeks dokumentasi.

Hasil: redesign dapat dirawat dan dikembangkan tanpa regresi besar.

## Prioritas backlog

### P0

- Status kompatibilitas dan stabilitas profil.
- Preflight sebelum root.
- CTA yang labelnya sesuai aksi.
- Penjelasan toggle berisiko.

### P1

- Design token dan migrasi Material 3.
- Panel proses dan error recovery.
- Manager checker.
- Aksesibilitas dan bahasa Indonesia.
- CI untuk branch aktif, lint, dan unit test.

### P2

- Activity gabungan, pencarian, filter, dan redaksi log.
- Permission center.
- Manual dengan pencarian dan daftar isi.
- Identitas fork dan sumber update yang jelas.
- Layout adaptif.

### P3

- Personalisasi aksen lanjutan.
- Ilustrasi empty state khusus.
- Animasi transisi tambahan.
- Screenshot dan dokumentasi visual yang diperbarui berkala.

## Risiko dan mitigasi

| Risiko | Mitigasi |
| --- | --- |
| Migrasi COUI ke Material 3 menimbulkan regresi visual | Migrasi per layar, screenshot test, dan feature flag bila perlu |
| Preflight menambah friksi | Ringkas dalam satu bottom sheet dan ingat persetujuan hanya untuk profil stable |
| Status kompatibilitas tidak akurat | Gunakan sumber profil yang sama dengan flow root dan tampilkan alasan pencocokan |
| Refactor besar mengganggu flow | Pisahkan refactor dari perubahan perilaku dan tambahkan test sebelum memindahkan logika |
| Dynamic color mengurangi keterbacaan status | Warna semantik status tetap terkontrol dan selalu disertai ikon serta teks |

## Definisi selesai

Redesign dianggap selesai bila:

- status kompatibilitas, manager, backend, dan root terlihat di Home;
- root tidak dapat dijalankan tanpa preflight;
- CTA selalu mencerminkan aksi berikutnya;
- proses berjalan memiliki tahapan dan hasil yang jelas;
- UI memakai design token Material 3 secara konsisten;
- bahasa Indonesia tersedia dan tidak ada string UI hardcoded;
- TalkBack, font scaling, kontras, dan layout lebar lulus pengujian;
- CI branch aktif menjalankan lint, unit test, dan screenshot test;
- screenshot dokumentasi sesuai versi aplikasi terbaru.
