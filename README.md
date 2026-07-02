# AjiSmartPOS

AjiSmartPOS adalah aplikasi Point of Sale (POS) berbasis desktop yang dikembangkan menggunakan Java NetBeans dan MySQL. Aplikasi ini dirancang untuk membantu proses pengelolaan data barang, kategori, supplier, pelanggan, serta transaksi penjualan secara sederhana, cepat, dan mudah digunakan.

## Teknologi yang Digunakan

- Java SE
- Java Swing (NetBeans)
- MySQL
- XAMPP
- JDBC (MySQL Connector)
- Apache NetBeans IDE

## Fitur

- Login Admin
- Dashboard
- Manajemen Data Barang
- Manajemen Kategori
- Manajemen Supplier
- Manajemen Pelanggan
- Pencarian Data Barang
- Database MySQL

## Struktur Project

```
AjiSmartPOS
│
├── src
│   └── ajismartpos
│       ├── Login.java
│       ├── Dashboard.java
│       ├── Barang.java
│       ├── Kategori.java
│       ├── Supplier.java
│       ├── Pelanggan.java
│       └── koneksi.java
│
├── nbproject
├── build
├── dist
├── build.xml
└── manifest.mf
```

## Database

Nama Database

```
ajismartpos
```

Tabel Database

- users
- barang
- kategori
- supplier
- pelanggan
- penjualan
- detail_penjualan
- pembelian
- detail_pembelian

## Cara Menjalankan Aplikasi

1. Install XAMPP.
2. Jalankan Apache dan MySQL.
3. Import database `ajismartpos`.
4. Buka project menggunakan Apache NetBeans.
5. Tambahkan library MySQL Connector.
6. Jalankan file `Login.java`.
7. Login ke aplikasi.

## Tampilan Aplikasi

- Login
- Dashboard
- Data Barang
- Data Kategori
- Data Supplier
- Data Pelanggan

## Tujuan Pembuatan

AjiSmartPOS dibuat sebagai aplikasi kasir desktop sederhana yang bertujuan membantu proses pengelolaan data dan transaksi penjualan pada usaha kecil maupun menengah. Sistem ini mempermudah pencatatan data barang, supplier, kategori, serta pelanggan dalam satu aplikasi sehingga pengelolaan data menjadi lebih cepat, terstruktur, dan efisien.

## Kelebihan

- Antarmuka sederhana dan mudah digunakan.
- Terhubung langsung dengan database MySQL.
- Struktur program mudah dikembangkan.
- Proses pengelolaan data lebih cepat.
- Cocok sebagai media pembelajaran Java Desktop dan JDBC.

## Kekurangan

- Belum mendukung multi-user.
- Belum menggunakan enkripsi password.
- Belum tersedia fitur cetak struk.
- Belum tersedia grafik penjualan.
- Masih berjalan pada platform desktop.

## Saran Pengembangan

Pengembangan berikutnya dapat menambahkan fitur transaksi penjualan lengkap, laporan penjualan, cetak struk menggunakan JasperReports, manajemen stok otomatis, hak akses pengguna, backup database, serta peningkatan tampilan antarmuka agar lebih modern dan responsif.


**Ajis Quroisin**

Teknik Informatika

Universitas Pamulang
