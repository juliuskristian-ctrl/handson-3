public class UnaryOperatorsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Unary Operators
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * unary operators, terutama perbedaan antara pre dan post increment/decrement.
         */

        // ===== OPERATOR INCREMENT DAN DECREMENT =====
        System.out.println("=== OPERATOR INCREMENT DAN DECREMENT ===");

        // Latihan 1: Increment dan decrement dasar
        // - Buat variabel 'counter' dengan nilai 5
        int counter = 5;

        // - Gunakan pre-increment (++counter) dan print hasilnya
        System.out.println("Pre-increment (++counter): " + ++counter); // Output: 6

        // - Gunakan post-increment (counter++) dan print hasilnya
        System.out.println("Post-increment (counter++): " + counter++); // Output: 6 (lalu counter menjadi 7)
        System.out.println("Nilai counter setelah post-increment: " + counter); // Output: 7

        // - Reset counter ke 5, lalu gunakan pre-decrement (--counter) dan print hasilnya
        counter = 5;
        System.out.println("Pre-decrement (--counter): " + --counter); // Output: 4

        // - Gunakan post-decrement (counter--) dan print hasilnya
        System.out.println("Post-decrement (counter--): " + counter--); // Output: 4 (lalu counter menjadi 3)
        System.out.println("Nilai counter setelah post-decrement: " + counter); // Output: 3

        // ===== PERILAKU PRE vs POST INCREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST INCREMENT ===");

        // Latihan 2: Pahami perbedaan antara pre dan post increment
        // - Buat dua variabel: a = 10, b = 10
        int a = 10, b = 10;

        // - Buat variabel 'result1' dan assign nilai dari ++a (pre-increment)
        // - Print kedua 'a' dan 'result1' - amati nilainya
        int result1 = ++a;
        System.out.println("Pre-increment: a = " + a + ", result1 = " + result1); // a: 11, result1: 11

        // - Buat variabel 'result2' dan assign nilai dari b++ (post-increment)
        // - Print kedua 'b' dan 'result2' - amati nilainya
        int result2 = b++;
        System.out.println("Post-increment: b = " + b + ", result2 = " + result2); // b: 11, result2: 10

        // - Jelaskan dalam komentar apa yang Anda amati tentang perbedaannya
        /* * Perbedaan yang diamati:
         * - Pre-increment (++a): Nilai 'a' di-increment terlebih dahulu, kemudian nilai yang telah di-increment tersebut diberikan ke 'result1'.
         * - Post-increment (b++): Nilai 'b' diberikan ke 'result2' terlebih dahulu, kemudian nilai 'b' di-increment.
         */

        // ===== PERILAKU PRE vs POST DECREMENT =====
        System.out.println("\n=== PERILAKU PRE vs POST DECREMENT ===");

        // Latihan 3: Pahami perbedaan antara pre dan post decrement
        // - Buat dua variabel: x = 8, y = 8
        int x = 8, y = 8;

        // - Print nilai dari --x (pre-decrement) dan kemudian print x lagi
        System.out.println("Nilai --x (pre-decrement): " + --x); // Output: 7
        System.out.println("Nilai x setelah pre-decrement: " + x); // Output: 7

        // - Print nilai dari y-- (post-decrement) dan kemudian print y lagi
        System.out.println("Nilai y-- (post-decrement): " + y--); // Output: 8
        System.out.println("Nilai y setelah post-decrement: " + y); // Output: 7

        // - Tulis komentar yang menjelaskan kapan decrement terjadi pada setiap kasus
        /*
         * Penjelasan:
         * - Pre-decrement (--x): Nilai 'x' dikurangi 1 **sebelum** digunakan dalam ekspresi.
         * - Post-decrement (y--): Nilai 'y' digunakan dalam ekspresi **sebelum** dikurangi 1.
         */

        // ===== UNARY PLUS DAN MINUS =====
        System.out.println("\n=== UNARY PLUS DAN MINUS ===");

        // Latihan 4: Berlatih operator unary plus dan minus
        // - Buat variabel integer positif 'positive' dengan nilai 42
        int positive = 42;

        // - Buat variabel integer negatif 'negative' menggunakan operator unary minus pada positive
        int negative = -positive;

        // - Buat variabel 'backToPositive' menggunakan unary minus pada negative (membuatnya positif lagi)
        int backToPositive = -negative;

        // - Print ketiga variabel tersebut
        System.out.println("positive: " + positive);
        System.out.println("negative: " + negative);
        System.out.println("backToPositive: " + backToPositive);

        // - Demonstrasikan bahwa unary plus tidak mengubah nilai (buat variabel dengan +positive)
        int unchanged = +positive;
        System.out.println("Unary plus tidak mengubah nilai: +" + positive + " = " + unchanged);

        // ===== OPERATOR BOOLEAN NOT =====
        System.out.println("\n=== OPERATOR BOOLEAN NOT ===");

        // Latihan 5: Berlatih operator boolean NOT
        // - Buat variabel boolean 'isReady' dengan nilai true
        boolean isReady = true;

        // - Buat boolean lain 'isNotReady' menggunakan operator NOT (!) pada isReady
        boolean isNotReady = !isReady;

        // - Print kedua variabel
        System.out.println("isReady: " + isReady);
        System.out.println("isNotReady: " + isNotReady);

        // - Buat ekspresi boolean yang mengecek apakah suatu angka TIDAK sama dengan nol
        // Gunakan angka apapun dan print hasilnya
        int number = 5;
        System.out.println("Apakah angka " + number + " TIDAK sama dengan nol? " + (number != 0));

        // - Rangkai beberapa operator NOT: buat variabel dengan !!isReady dan amati hasilnya
        boolean doubleNot = !!isReady;
        System.out.println("!!isReady: " + doubleNot); // Nilai kembali ke aslinya

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 6: Gunakan unary operators dalam skenario praktis
        // - Buat variabel 'attempts' dimulai dari 0
        int attempts = 0;

        // - Simulasikan tiga percobaan login yang gagal dengan increment 'attempts' setiap kali
        // Print "Attempt: " + attempts setelah setiap increment
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);
        attempts++;
        System.out.println("Attempt: " + attempts);

        // - Buat variabel 'lives' dimulai dari 3
        int lives = 3;

        // - Simulasikan kehilangan nyawa dalam game dengan decrement 'lives'
        // Print "Lives remaining: " + lives setelah setiap decrement
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);
        lives--;
        System.out.println("Lives remaining: " + lives);

        // Latihan 7: Loop counters dengan increment/decrement
        // - Gunakan while loop yang berjalan 5 kali menggunakan post-increment
        // Buat variabel 'i' dimulai dari 1, kondisi: i <= 5, increment: i++
        // Print loop counter setiap iterasi
        int i = 1;
        System.out.println("Loop 1-5:");
        while (i <= 5) {
            System.out.println("Loop counter: " + i);
            i++;
        }

        // - Gunakan while loop yang menghitung mundur dari 3 ke 1 menggunakan post-decrement
        // Buat variabel 'countdown' dimulai dari 3, kondisi: countdown > 0, decrement: countdown--
        // Print "Countdown: " + countdown setiap iterasi
        int countdown = 3;
        System.out.println("Countdown 3-1:");
        while (countdown > 0) {
            System.out.println("Countdown: " + countdown);
            countdown--;
        }

        // ===== SKENARIO MENANTANG =====
        System.out.println("\n=== SKENARIO MENANTANG ===");

        // Latihan 8: Skenario increment/decrement kompleks
        // - Buat variabel 'value' dengan nilai awal 5
        int value = 5;

        // - Hitung dan simpan hasil dari: value++ + ++value
        // Prediksi:
        // 1. value++: Menggunakan nilai 5, lalu value menjadi 6.
        // 2. ++value: Mengubah value menjadi 7, lalu menggunakan nilai 7.
        // 3. Penjumlahan: 5 + 7 = 12.
        // 4. Nilai akhir value: 7.
        int complexResult1 = value++ + ++value;
        System.out.println("Hasil value++ + ++value: " + complexResult1);
        System.out.println("Nilai akhir 'value': " + value);
        // Hasil sesuai prediksi.

        // - Reset value ke 5, lalu hitung: --value + value--
        // Prediksi:
        // 1. --value: Mengubah value menjadi 4, lalu menggunakan nilai 4.
        // 2. value--: Menggunakan nilai 4, lalu value menjadi 3.
        // 3. Penjumlahan: 4 + 4 = 8.
        // 4. Nilai akhir value: 3.
        value = 5;
        int complexResult2 = --value + value--;
        System.out.println("Hasil --value + value--: " + complexResult2);
        System.out.println("Nilai akhir 'value': " + value);
        // Hasil sesuai prediksi.

        // - Prediksi hasilnya sebelum menjalankan dan tambahkan komentar dengan prediksi Anda

        // Latihan 9: Increment/Decrement dengan pemanggilan method
        // - Buat variabel 'score' dengan nilai 10
        int score = 10;

        // - Print hasil dari Math.max(++score, 12)
        // Kemudian print nilai score saat ini
        System.out.println("Math.max(++score, 12): " + Math.max(++score, 12));
        System.out.println("Nilai score setelah pre-increment: " + score);

        // - Reset score ke 10, lalu print hasil dari Math.max(score++, 12)
        // Kemudian print nilai score saat ini
        score = 10;
        System.out.println("Math.max(score++, 12): " + Math.max(score++, 12));
        System.out.println("Nilai score setelah post-increment: " + score);

        // - Komentari perbedaan perilaku yang Anda amati
        /*
         * Perbedaan yang diamati:
         * - Saat menggunakan `++score` (pre-increment), nilai `score` di-increment menjadi 11 terlebih dahulu sebelum dikirim ke `Math.max()`. Hasilnya `Math.max(11, 12)` adalah 12.
         * - Saat menggunakan `score++` (post-increment), nilai `score` yang masih 10 dikirim ke `Math.max()`. Hasilnya `Math.max(10, 12)` adalah 12. Kemudian, setelah pemanggilan method selesai, `score` di-increment menjadi 11.
         */
    }
}