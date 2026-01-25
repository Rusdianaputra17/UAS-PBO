# Aplikasi Sistem Inventaris Barang

## Deskripsi Singkat
**Aplikasi Sistem Inventaris Barang** adalah aplikasi yang digunakan untuk mencatat dan mengelola data barang secara digital. Di dalam aplikasi ini terdapat fungsi login admin, pengelolaan data barang seperti menambah, melihat, mengubah, dan menghapus data barang, sehingga membantu proses pendataan stok barang secara efisien, aman, dan terstruktur.

## Daftar Anggota Tim
Berikut adalah identitas pengembang aplikasi ini:


| Nama Lengkap | NIM | Username GitHub |
| :--- | :--- | :--- |
| **I Wayan Rusdiana Putra** | **240030287** | **Rusdianaputra17** |
| **Tegar Kurniawan** | **240030379** | **TegarKurniawan838** |
| **I Kadek Arianta** | **240030104** | **kadek46ari-droid** | 
| **I Dewa Gede Agung Shindu Laksamana Putra** | **240030179** | **dewaagung12** | 

## Struktur Folder
Berikut adalah susunan file dan folder dalam proyek ini:

```text
Inventaris-App/
|
├── lib/                       
│   └── mysql-connector-j.jar  
│
├── src/                        
│   ├── config/     
|   |   ├── DatabaseConnection.java         
│   │   └── db_inventaris.sql
│   │
│   ├── controller/          
│   │   ├── AdminController.java
|   |   └── BarangController.java
│   │
│   ├── model/                  
│   │   ├── Admin.java
│   │   └── Barang.java
|   |
│   ├── view/                  
│   │   ├── FormBarang.java
│   │   └── FormLogin.java
│   │
│   └── main/                   
│       └── MainApp.java
│
├── assets/                    
│   ├── Barang.png
│   ├── Login.png
│   ├── LoginBerhasil.png
│   ├── InputData.png
│   ├── UpdateData.png
│   └── DeleteData.png
|   └── LogoutApp.png
│
└── README.md                     
```
---

## Screenshot tampilan aplikasi

## 1. Login Aplikasi

![Login Aplikasi](assets/Login.png)

## 2. Login Berhasil

![Login Berhasil](assets/LoginBerhasil.png)

## 3. Halaman Utama Aplikasi

![Barang Form](assets/Barang.png)

## 4. Input Data

![Input Data](assets/InputData.png)

## 5. Update Data 

![Update Data](assets/UpdateData.png)

## 6. Menghapus Data

![Delete Data](assets/DeleteData.png)

## 7. Logout Aplikasi

![Logout App](assets/LogoutApp.png)

---

## Cara Instalasi dan Menjalankan Aplikasi

### Persyaratan
1.  Pastikan **Java JDK** sudah terinstall.
2.  Pastikan **Laragon** aktif (Apache & MySQL Start).

### Langkah-langkah

1. **Clone Repository**
 ```bash
    https://github.com/Rusdianaputra17/Inventaris-App.git
```

2. **Setup Database**
   * Buka **Laragon** -> Klik tombol **Database** (membuka phpMyAdmin).
   * Buat database baru dengan nama: **`db_inventaris`**.
   * Pilih database tersebut, lalu klik menu **Import**.
   * Pilih file **`db_inventaris`** yang ada di dalam folder project ini.
   * Klik **Go**

3. **Konfigurasi Koneksi**
   * Buka file `src/config/DatabaseConnection.java`
   * Sesuaikan konfigurasi database dengan server lokal Anda:
      ```java
      private static final String URL = "jdbc:mysql://localhost:3306/db_inventaris";
      private static final String USER = "root";  // sesuaikan dengan user MySQL
      private static final String PASSWORD = ""; // sesuaikan dengan password MySQL
      ```
4.  **Jalankan Aplikasi**
    * Compile seluruh file menggunakan perintah berikut: 
      ```bash
      javac -cp ".;lib\mysql-connector-j-9.5.0.jar" src\main\MainApp.java src\config\DatabaseConnection.java src\controller\BarangController.java src\controller\AdminController.java src\model\Barang.java src\model\Admin.java src\view\FormBarang.java src\view\FormLogin.java
      ```

    * Jalankan aplikasi melalui file MainApp:
      ```bash
      java -cp ".;lib\mysql-connector-j-9.5.0.jar;src" main.MainApp
      ```
  

