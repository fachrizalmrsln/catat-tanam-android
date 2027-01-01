# Catat Tanam

- Platform: Android
- Stage: 3 Build
- Current feature: none

## Audience and purpose
Orang yang berkebun di rumah di Indonesia. Mereka sering lupa menyiram tanaman.

## Features (first release, in order)
| # | Feature | Status | Note |
|---|---|---|---|
| 1 | Menambah tanaman beserta jarak hari penyiramannya | done | |
| 2 | Melihat tanaman mana yang perlu disiram hari ini | todo | |

Status: todo, building, built-not-seen, done.

## Later
- Ubah dan hapus tanaman

## Look and feel
- Direction: Hijau kalem (putih kehijauan, satu hijau daun untuk tombol dan pilihan)
- Main colour: #2E6B3F
- Typeface: huruf bawaan HP
- Reason: dipilih pengguna; tenang dan mudah dibaca di halaman rumah

## Data collected
| Data | Why | Where it is kept | Leaves the phone? |
|---|---|---|---|
| Nama tanaman, jarak hari siram, tanggal siram terakhir | Menentukan jadwal siram | Di HP | Hanya lewat cadangan otomatis Android (backup boleh) |

## Decisions
| Date | Decision | Reason | By (user, agent, or "assumed, not confirmed") |
|---|---|---|---|
| 2027-01-01 | Android | HP pengguna | user |
| 2027-01-01 | Data disimpan di HP saja, cadangan otomatis boleh | Cukup untuk versi pertama | user |
| 2027-01-01 | Untuk HP sendiri dulu | Belum mau terbit di toko | user |
| 2027-01-01 | Nama "Catat Tanam", belum dicek | Hanya untuk HP sendiri | user |
| 2027-01-01 | ID aplikasi com.budi.catattanam | Tidak bisa diganti setelah terbit | user |
| 2027-01-01 | Tanaman baru dianggap baru disiram hari itu | Supaya tidak perlu isi tanggal | user |
| 2027-01-01 | Ubah dan hapus ditaruh di Nanti (ada tombol Urungkan setelah simpan) | Fitur pertama dibuat kecil | agent |

## Waiting on the user
- (belum ada)
