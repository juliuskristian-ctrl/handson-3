public class MathOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Matematika
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk berlatih
         * operator aritmatika dan memahami berbagai operasi numerik.
         */

        // ===== OPERATOR ARITMATIKA DASAR =====
        System.out.println("=== OPERATOR ARITMATIKA DASAR ===");

        // Latihan 1: Berlatih operasi aritmatika dasar
        // - Deklarasikan dua integer: num1 = 25, num2 = 4
        int num1 = 25;
        int num2 = 4;

        // - Hitung dan simpan hasil penjumlahan num1 dan num2
        int AdditionResult = num1 + num2;

        // - Hitung dan simpan hasil pengurangan num1 dan num2
        int subtractionResult = num1 - num2;

        // - Hitung dan simpan hasil perkalian num1 dan num2
        int multiplyResult = num1 * num2;

        // - Hitung dan simpan hasil pembagian num1 dibagi num2 (pembagian integer)
        int divisionResult = num1 / num2;

        // - Hitung dan simpan sisa bagi num1 dibagi num2 (modulus)
        int modresult = num1 % num2;

        // - Print semua hasil dengan label yang deskriptif
        System.out.println("Hasil Penjumlahan : " + AdditionResult);
        System.out.println("Hasil Pengurangan : " + subtractionResult);
        System.out.println("Hasil Perkalian : " + multiplyResult);
        System.out.println("Hasil Pembagian : " + divisionResult);
        System.out.println("Hasil Modulus : " + modresult);

        // ===== PEMBAGIAN INTEGER VS FLOATING-POINT =====
        System.out.println("\\n=== PEMBAGIAN INTEGER VS FLOATING-POINT ===");

        // Latihan 2: Jelajahi berbagai jenis pembagian
        // - Lakukan pembagian integer: 17 / 5 dan simpan hasilnya
        int integerdivision = 17 / 5;

        // - Lakukan pembagian floating-point: 17.0 / 5 dan simpan hasilnya
        double floatingPointDivision = 17.0 / 5;

        // - Konversi integer ke double sebelum pembagian: (double)17 / 5 dan simpan hasilnya
        double castingDivision = (double) 17 / 5;
        // - Print ketiga hasil pembagian dan amati perbedaannya

        System.out.println("Hasil Pembagian Integer (17/5): " + integerdivision);
        System.out.println("Hasil Pembagian Floating-Point (17.0/5): " + floatingPointDivision);
        System.out.println("Hasil Pembagian Casting ((Double)17/5): " + castingDivision);


        // ===== KALKULASI PRAKTIS =====
        System.out.println("\\n=== KALKULASI PRAKTIS ===");

        // Latihan 3: Selesaikan masalah dunia nyata menggunakan operator aritmatika
        // - Hitung luas persegi panjang dengan panjang 12.5 dan lebar 8.3
        double panjang = 12.5;
        double lebar = 8.3;
        double luasPersegiPanjang = panjang * lebar;


        // - Hitung keliling persegi panjang yang sama
        double kelilingPersegiPanjang = 2 * (panjang + lebar);

        // - Hitung total harga: 3 barang dengan harga $15.99 masing-masing, dengan pajak 8%
        int jumlahBarang = 3;
        double hargaBarang = 15.99;
        double pajak = 0.08;
        double subTotal = jumlahBarang * hargaBarang;
        double TotalHarga = subTotal * (1 + pajak);

        // - Konversi suhu dari Celsius ke Fahrenheit menggunakan rumus: F = (C * 9/5) + 32
        // Gunakan Celsius = 25
        double celcius = 25;
        double fahrenheit = (celcius * 9 / 5) + 32;

        // - Hitung berapa minggu penuh dalam 50 hari dan berapa hari sisanya
        int totalHari = 50;
        int mingguPenuh = totalHari / 7;
        int sisaHari = totalHari % 7;

        // - Print semua kalkulasi dengan label dan format yang sesuai
        System.out.println("Luas Persegi Panjang : " + luasPersegiPanjang);
        System.out.println("Luas keliling Persegi : " + kelilingPersegiPanjang);
        System.out.println("Luas Total harga (dengan pajak )  : $%.2f%n" + TotalHarga);
        System.out.println("Luas Suhu dalam Fahrenheit : " + fahrenheit);
        System.out.println(totalHari + "hari adalah " + mingguPenuh + "minggu dan " + sisaHari + "hari.");

        // ===== KALKULASI KOMPLEKS =====
        System.out.println("\\n=== KALKULASI KOMPLEKS ===");

        // Latihan 4: Berlatih ekspresi matematika yang kompleks
        // - Hitung jarak menggunakan rumus: jarak = kecepatan * waktu
        // Gunakan kecepatan = 65.5 km/jam dan waktu = 2.75 jam
        double kecepatan = 65.5;
        double waktu = 2.75;
        double jarak = kecepatan * waktu;

        // - Hitung bunga majemuk menggunakan rumus sederhana: jumlah = pokok * (1 + suku_bunga) ^ waktu
        // Gunakan Math.pow() untuk perpangkatan
        // pokok = 1000, suku_bunga = 0.05 (5%), waktu = 3 tahun
        double pokok = 1000;
        double sukuBunga = 0.05;
        double tahun = 3;
        double jumlahAkhir = pokok * Math.pow((1 + sukuBunga), tahun);

        // - Hitung rata-rata dari lima nilai ujian: 85, 92, 78, 96, 88
        double nilai1 = 85;
        double nilai2 = 92;
        double nilai3 = 78;
        double nilai4 = 96;
        double nilai5 = 88;
        double totalNilai = nilai1 + nilai2 + nilai3 + nilai4 + nilai5;
        double rataRata = totalNilai / 5;

        // - Print semua hasil dengan format yang proper (pertimbangkan menggunakan String.format())
        System.out.printf("Jarak yang ditempuh: %.2f km%n", jarak);
        System.out.printf("Jumlah Akhir bunga majemuk: $%.2f%n", jumlahAkhir);
        System.out.printf("Rata-rata nilai ujian : %.2f%n", rataRata);
    }
}