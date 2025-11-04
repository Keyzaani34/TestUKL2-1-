# TestUKL2-1-
# Program Perhitungan Volume Tabung

## 🧩 Deskripsi Singkat
Program **TestUKLS21** adalah program berbasis **Java** yang digunakan untuk menghitung **volume sebuah tabung** berdasarkan nilai **jari-jari (r)** dan **tinggi (t)** yang dimasukkan oleh pengguna.  
Program ini menggunakan **fungsi (method)** terpisah untuk melakukan perhitungan volume agar lebih terstruktur dan mudah dipahami.

---

## ⚙️ Cara Kerja Program

1. **Fungsi untuk Menghitung Volume Tabung**
   ```java
   static double hitungTestUKLS21(double jariJari, double tinggi) {
       double volume = Math.PI * jariJari * jariJari * tinggi;
       return volume;
   }
Fungsi ini menerima dua parameter:

jariJari → jari-jari alas tabung (dalam cm)

tinggi → tinggi tabung (dalam cm)
Lalu menghitung volume menggunakan rumus:
𝑉 = 𝜋 × 𝑟2 × 𝑡

2. **Input dari Pengguna**

Program meminta pengguna untuk memasukkan nilai jari-jari dan tinggi tabung:
System.out.println("Masukkan jari-jari tabung (cm): ");
double r = input.nextDouble();

System.out.println("Masukkan tinggi tabung (cm): ");
double t = input.nextDouble();

3. **Pemanggilan Fungsi dan Perhitungan
-Nilai r dan t dikirim ke fungsi hitungTestUKLS21() untuk menghitung volume.
double volume = hitungTestUKLS21(r, t);

4. **Menampilkan Hasil**
Program menampilkan hasil perhitungan ke layar:
System.out.println("Volume tabung adalah: " + volume + " cm³");


**🧮 CONTOH OUTPUT**
Masukkan jari-jari tabung (cm):
7
Masukkan tinggi tabung (cm):
10
Volume tabung adalah: 1539.3804002589986 cm³

**💡 Kesimpulan**
Program ini merupakan contoh penerapan:
-Fungsi (method) di Java untuk modularisasi kode.
-Input/output menggunakan Scanner.
-Pemakaian konstanta matematis Math.PI untuk menghitung nilai π.
-Program ini cocok untuk latihan konsep dasar fungsi dan perhitungan matematis dalam bahasa Java.

**🖥️ Cara Menjalankan**
-Simpan kode dalam file: TestUKLS21.java
-Kompilasi program dengan perintah:
javac TestUKLS21.java
-Jalankan program

<img width="629" height="115" alt="Screenshot 2025-11-04 104940" src="https://github.com/user-attachments/assets/ecfdc077-8a4d-486e-adb0-a5434f42bbed" />
