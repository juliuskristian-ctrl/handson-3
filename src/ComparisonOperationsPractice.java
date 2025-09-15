public class ComparisonOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Perbandingan
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator perbandingan dan memahami perilakunya dengan tipe data berbeda.
         */

        // ===== PERBANDINGAN NUMERIK DASAR =====
        System.out.println("=== PERBANDINGAN NUMERIK DASAR ===");

        // Latihan 1: Berlatih semua operator perbandingan dengan integers
        // - Buat dua variabel integer: firstNum = 25, secondNum = 18
        int firstNum = 25;
        int secondNum = 18;

        // - Bandingkan firstNum > secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " lebih besar dari " + secondNum + "? " + (firstNum > secondNum));

        // - Bandingkan firstNum < secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " lebih kecil dari " + secondNum + "? " + (firstNum < secondNum));

        // - Bandingkan firstNum >= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " lebih besar dari atau sama dengan " + secondNum + "? " + (firstNum >= secondNum));

        // - Bandingkan firstNum <= secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " lebih kecil dari atau sama dengan " + secondNum + "? " + (firstNum <= secondNum));

        // - Bandingkan firstNum == secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " sama dengan " + secondNum + "? " + (firstNum == secondNum));

        // - Bandingkan firstNum != secondNum dan print hasilnya dengan pesan deskriptif
        System.out.println("Apakah " + firstNum + " tidak sama dengan " + secondNum + "? " + (firstNum != secondNum));

        // ===== PERBANDINGAN FLOATING-POINT =====
        System.out.println("\n=== PERBANDINGAN FLOATING-POINT ===");

        // Latihan 2: Bekerja dengan perbandingan angka floating-point
        // - Buat dua variabel double: price1 = 19.99, price2 = 20.0
        double price1 = 19.99;
        double price2 = 20.0;

        // - Bandingkan harga mana yang lebih murah menggunakan operator perbandingan yang sesuai
        System.out.println("Apakah price1 lebih murah dari price2? " + (price1 < price2));

        // - Periksa apakah perbedaan antara harga kurang dari 1.0
        System.out.println("Apakah selisih harga kurang dari 1.0? " + (Math.abs(price1 - price2) < 1.0));

        // - Buat skenario dimana dua nilai double seharusnya "sama" tetapi tidak karena presisi
        // Contoh: 0.1 + 0.2 dibandingkan dengan 0.3
        double result = 0.1 + 0.2;
        double expected = 0.3;
        System.out.println("0.1 + 0.2 == 0.3? " + (result == expected)); // Akan menghasilkan 'false'
        System.out.println("Nilai sebenarnya dari 0.1 + 0.2: " + result);

        // ===== PERBANDINGAN KARAKTER =====
        System.out.println("\n=== PERBANDINGAN KARAKTER ===");

        // Latihan 3: Bandingkan karakter menggunakan operator perbandingan
        // - Buat dua variabel char: letter1 = 'A', letter2 = 'B'
        char letter1 = 'A';
        char letter2 = 'B';

        // - Bandingkan letter1 < letter2 dan jelaskan mengapa hasilnya masuk akal (nilai ASCII)
        System.out.println("Apakah '" + letter1 + "' < '" + letter2 + "'? " + (letter1 < letter2));
        // Penjelasan: Hasilnya 'true' karena perbandingan karakter didasarkan pada nilai numerik Unicode (ASCII untuk karakter dasar). Nilai 'A' (65) lebih kecil dari 'B' (66).

        // - Bandingkan huruf kecil dengan huruf besar dan amati hasilnya
        char lowerA = 'a';
        char upperA = 'A';
        System.out.println("Apakah '" + lowerA + "' == '" + upperA + "'? " + (lowerA == upperA));
        System.out.println("Apakah '" + lowerA + "' > '" + upperA + "'? " + (lowerA > upperA));
        // Penjelasan: Nilai 'a' (97) lebih besar dari 'A' (65).

        // - Periksa apakah suatu karakter adalah digit dengan membandingkannya dengan '0' dan '9'
        char digitChar = '5';
        System.out.println("Apakah '" + digitChar + "' adalah digit? " + (digitChar >= '0' && digitChar <= '9'));

        // ===== PERBANDINGAN STRING =====
        System.out.println("\n=== PERBANDINGAN STRING ===");

        // Latihan 4: Pahami jebakan perbandingan string dan metode yang benar
        // - Buat dua variabel String dengan konten yang sama: name1 = "Java", name2 = "Java"
        String name1 = "Java";
        String name2 = "Java";

        // - Bandingkan name1 == name2 dan print hasilnya
        System.out.println("name1 == name2? " + (name1 == name2));
        // Hasilnya 'true' karena Java "mengintern" literal string.

        // - Buat string lain: name3 = new String("Java")
        String name3 = new String("Java");

        // - Bandingkan name1 == name3 dan print hasilnya - jelaskan mengapa berbeda dari di atas
        System.out.println("name1 == name3? " + (name1 == name3));
        // Hasilnya 'false' karena operator == membandingkan referensi objek. name1 merujuk ke string literal yang diintern, sedangkan name3 adalah objek baru di heap. Keduanya memiliki alamat memori yang berbeda.

        // - Gunakan metode .equals() untuk membandingkan name1 dan name3 dengan benar
        System.out.println("name1.equals(name3)? " + name1.equals(name3));
        // Hasilnya 'true' karena .equals() membandingkan konten dari string, bukan referensi objek.

        // - Demonstrasikan perbandingan case-sensitive dengan .equals()
        String name4 = "java";
        System.out.println("name1.equals(name4)? " + name1.equals(name4)); // 'false'

        // - Demonstrasikan perbandingan case-insensitive dengan .equalsIgnoreCase()
        System.out.println("name1.equalsIgnoreCase(name4)? " + name1.equalsIgnoreCase(name4)); // 'true'

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Gunakan perbandingan dalam skenario dunia nyata
        // - Buat variabel untuk pengecekan nilai siswa
        int grade = 85, passingGrade = 60, honorRoll = 90;

        // - Periksa apakah siswa lulus menggunakan operator perbandingan
        System.out.println("Apakah siswa lulus? " + (grade >= passingGrade));

        // - Periksa apakah siswa memenuhi syarat untuk honor roll
        System.out.println("Apakah siswa memenuhi syarat untuk honor roll? " + (grade >= honorRoll));

        // - Buat skenario verifikasi usia
        int age = 17, drivingAge = 16, votingAge = 18, drinkingAge = 21;

        // - Periksa kelayakan untuk mengemudi, memilih, dan minum menggunakan perbandingan
        System.out.println("Apakah usia " + age + " memenuhi syarat untuk mengemudi? " + (age >= drivingAge));
        System.out.println("Apakah usia " + age + " memenuhi syarat untuk memilih? " + (age >= votingAge));
        System.out.println("Apakah usia " + age + " memenuhi syarat untuk minum? " + (age >= drinkingAge));

        // Latihan 6: Skenario shopping dan discount
        // - Buat variabel untuk skenario belanja
        double originalPrice = 100, discountThreshold = 50;
        int customerAge = 65, seniorAge = 60;

        // - Periksa apakah pembelian memenuhi syarat untuk diskon bulk (harga > threshold)
        boolean hasBulkDiscount = originalPrice > discountThreshold;
        System.out.println("Apakah memenuhi syarat untuk diskon bulk? " + hasBulkDiscount);

        // - Periksa apakah pelanggan memenuhi syarat untuk diskon senior
        boolean hasSeniorDiscount = customerAge >= seniorAge;
        System.out.println("Apakah memenuhi syarat untuk diskon senior? " + hasSeniorDiscount);

        // - Gabungkan kondisi untuk menentukan kelayakan akhir
        boolean finalDiscount = hasBulkDiscount || hasSeniorDiscount;
        System.out.println("Total kelayakan diskon: " + finalDiscount);

        // ===== PENGUJIAN BATAS =====
        System.out.println("\n=== PENGUJIAN BATAS ===");

        // Latihan 7: Test edge cases dan kondisi batas
        // - Buat variabel 'score' dengan nilai 100
        int score = 100;

        // - Periksa apakah score berada dalam rentang yang valid (0 sampai 100) menggunakan dua operasi perbandingan
        boolean isValid = (score >= 0) && (score <= 100);
        System.out.println("Apakah skor berada dalam rentang valid? " + isValid);

        // - Test nilai batas: apa yang terjadi dengan score = 0, score = 100, score = -1, score = 101
        int score0 = 0;
        System.out.println("Skor 0 valid? " + (score0 >= 0 && score0 <= 100)); // true
        int score100 = 100;
        System.out.println("Skor 100 valid? " + (score100 >= 0 && score100 <= 100)); // true
        int scoreNegative = -1;
        System.out.println("Skor -1 valid? " + (scoreNegative >= 0 && scoreNegative <= 100)); // false
        int scoreOver = 101;
        System.out.println("Skor 101 valid? " + (scoreOver >= 0 && scoreOver <= 100)); // false

        // - Buat pengecekan rentang suhu (rentang valid: -10 sampai 40 derajat Celsius)
        int temperature = 25;
        System.out.println("Apakah suhu " + temperature + " berada dalam rentang yang valid? " + (temperature >= -10 && temperature <= 40));

        // Latihan 8: Rantai perbandingan dan kondisi kompleks
        // - Buat variabel: height = 175, minHeight = 160, maxHeight = 200
        int height = 175, minHeight = 160, maxHeight = 200;

        // - Periksa apakah tinggi berada dalam rentang yang dapat diterima menggunakan operator perbandingan
        System.out.println("Apakah tinggi " + height + " berada dalam rentang yang dapat diterima? " + (height >= minHeight && height <= maxHeight));

        // - Buat sistem penilaian menggunakan beberapa perbandingan:
        // score >= 90: "A", score >= 80: "B", score >= 70: "C", score >= 60: "D", selainnya: "F"
        score = 85;
        if (score >= 90) {
            System.out.println("Sistem penilaian: " + "A");
        } else if (score >= 80) {
            System.out.println("Sistem penilaian: " + "B");
        } else if (score >= 70) {
            System.out.println("Sistem penilaian: " + "C");
        } else if (score >= 60) {
            System.out.println("Sistem penilaian: " + "D");
        } else {
            System.out.println("Sistem penilaian: " + "F");
        }
    }
}