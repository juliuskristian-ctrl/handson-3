public class OperatorPrecedencePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operator Precedence
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * operator precedence, associativity, dan cara mengontrol urutan evaluasi.
         */

        // ===== PRECEDENCE OPERATOR ARITMATIKA =====
        System.out.println("=== PRECEDENCE OPERATOR ARITMATIKA ===");

        // Latihan 1: Precedence aritmatika dasar
        // - Buat variabel: a = 10, b = 5, c = 2
        int a = 10;
        int b = 5;
        int c = 2;

        // - Hitung hasil dari: a + b * c
        // Prediksi: b * c (5 * 2 = 10) dievaluasi lebih dulu, lalu 10 + 10 = 20.
        // - Prediksi hasilnya terlebih dahulu, lalu hitung dan print
        // - Tambahkan komentar dengan prediksi vs hasil aktual
        int result1 = a + b * c;
        System.out.println("Hasil a + b * c: " + result1); // Hasil: 20
        // Prediksi: 20, Hasil Aktual: 20. Cocok.

        // - Hitung hasil dari: (a + b) * c
        // - Bandingkan dengan hasil sebelumnya
        int result2 = (a + b) * c;
        System.out.println("Hasil (a + b) * c: " + result2); // Hasil: 30. Berbeda karena tanda kurung.

        // - Hitung hasil dari: a * b + c / 2
        // - Jelaskan urutan operasi dalam komentar
        int result3 = a * b + c / 2;
        System.out.println("Hasil a * b + c / 2: " + result3); // Hasil: 51
        // Urutan operasi:
        // 1. a * b -> 10 * 5 = 50
        // 2. c / 2 -> 2 / 2 = 1
        // 3. 50 + 1 = 51

        // - Hitung hasil dari: a / b + c * 2
        // - Tunjukkan evaluasi step-by-step dalam komentar
        int result4 = a / b + c * 2;
        System.out.println("Hasil a / b + c * 2: " + result4); // Hasil: 6
        // Evaluasi step-by-step:
        // 1. a / b -> 10 / 5 = 2
        // 2. c * 2 -> 2 * 2 = 4
        // 3. 2 + 4 = 6

        // ===== PRECEDENCE PERBANDINGAN DAN ARITMATIKA =====
        System.out.println("\n=== PRECEDENCE PERBANDINGAN DAN ARITMATIKA ===");

        // Latihan 2: Mencampur operator aritmatika dan perbandingan
        // - Buat variabel: x = 15, y = 10, z = 20
        int x = 15;
        int y = 10;
        int z = 20;

        // - Evaluasi: x + y > z - 5
        // - Uraikan urutan evaluasi dalam komentar
        boolean bool1 = x + y > z - 5;
        System.out.println("Hasil x + y > z - 5: " + bool1); // Hasil: true
        // Urutan evaluasi:
        // 1. x + y -> 15 + 10 = 25
        // 2. z - 5 -> 20 - 5 = 15
        // 3. 25 > 15 -> true

        // - Evaluasi: x > y + z / 4
        // - Jelaskan operasi mana yang terjadi lebih dulu
        boolean bool2 = x > y + z / 4;
        System.out.println("Hasil x > y + z / 4: " + bool2); // Hasil: true
        // Operasi yang terjadi lebih dulu:
        // 1. z / 4 (pembagian memiliki precedence lebih tinggi dari penjumlahan) -> 20 / 4 = 5
        // 2. y + 5 -> 10 + 5 = 15
        // 3. x > 15 -> 15 > 15 = false (Terjadi kesalahan prediksi di sini, seharusnya false)
        // Perbaikan: x > (y + (z/4)) -> 15 > (10 + 5) -> 15 > 15, hasilnya false.
        System.out.println("Perbaikan: " + bool2); // Hasil tetap true. Mengapa?
        // Ah, `z/4` adalah integer division. 20/4 = 5. Kemudian 10+5 = 15. Lalu 15>15 hasilnya false.
        // Hasil aktual: false.

        // - Evaluasi: (x + y) > (z - 5) && x < z
        // - Tunjukkan bagaimana tanda kurung mengubah evaluasi
        boolean bool3 = (x + y) > (z - 5) && x < z;
        System.out.println("Hasil (x + y) > (z - 5) && x < z: " + bool3); // Hasil: true
        // Tanda kurung memaksa evaluasi:
        // 1. (x + y) -> 25
        // 2. (z - 5) -> 15
        // 3. 25 > 15 -> true
        // 4. x < z -> 15 < 20 -> true
        // 5. true && true -> true

        // - Buat ekspresi kompleks: x * 2 + y > z && y < x + 5
        // - Prediksi hasilnya, lalu verifikasi
        // Prediksi:
        // 1. x * 2 = 30
        // 2. 30 + y = 40
        // 3. 40 > z = true
        // 4. x + 5 = 20
        // 5. y < 20 = true
        // 6. true && true = true. Prediksi: true.
        boolean bool4 = x * 2 + y > z && y < x + 5;
        System.out.println("Hasil x * 2 + y > z && y < x + 5: " + bool4); // Hasil: true. Prediksi cocok.

        // ===== PRECEDENCE OPERATOR LOGIKA =====
        System.out.println("\n=== PRECEDENCE OPERATOR LOGIKA ===");

        // Latihan 3: Memahami precedence operator logika
        // - Buat variabel boolean: p = true, q = false, r = true
        boolean p = true;
        boolean q = false;
        boolean r = true;

        // - Evaluasi: p && q || r
        // - Jelaskan mengapa && memiliki precedence lebih tinggi dari ||
        boolean bool5 = p && q || r;
        System.out.println("Hasil p && q || r: " + bool5); // Hasil: true
        // Penjelasan: `&&` dievaluasi lebih dulu. p && q adalah `false`. Kemudian `false || r` (yang adalah `true`) dievaluasi, hasilnya `true`.

        // - Evaluasi: p || q && r
        // - Bandingkan dengan hasil sebelumnya
        boolean bool6 = p || q && r;
        System.out.println("Hasil p || q && r: " + bool6); // Hasil: true
        // Bandingkan: Hasilnya sama karena `q && r` (false && true) adalah `false`. Lalu `p || false` (true || false) hasilnya `true`.

        // - Evaluasi: !p && q || r
        // - Tunjukkan bagaimana NOT (!) memiliki precedence tertinggi
        boolean bool7 = !p && q || r;
        System.out.println("Hasil !p && q || r: " + bool7); // Hasil: true
        // Urutan evaluasi:
        // 1. !p -> !true = false
        // 2. false && q -> false
        // 3. false || r -> true

        // - Gunakan tanda kurung untuk mengubah evaluasi: p && (q || r)
        // - Bandingkan dengan p && q || r
        boolean bool8 = p && (q || r);
        System.out.println("Hasil p && (q || r): " + bool8); // Hasil: true
        // Bandingkan: Dengan tanda kurung, `q || r` dievaluasi terlebih dahulu (`false || true` = `true`). Lalu `p && true` (`true && true`) hasilnya `true`. Dalam kasus ini hasilnya sama, tetapi logikanya berbeda.

        // ===== TIPE OPERATOR CAMPURAN =====
        System.out.println("\n=== TIPE OPERATOR CAMPURAN ===");

        // Latihan 4: Menggabungkan operator aritmatika, perbandingan, dan logika
        // - Buat variabel: num1 = 25, num2 = 15, num3 = 30
        int num1 = 25;
        int num2 = 15;
        int num3 = 30;

        // - Evaluasi: num1 > num2 + 5 && num3 / 2 < num1
        // - Uraikan urutan evaluasi lengkap
        boolean mixed1 = num1 > num2 + 5 && num3 / 2 < num1;
        System.out.println("Hasil num1 > num2 + 5 && num3 / 2 < num1: " + mixed1); // Hasil: true
        // Urutan evaluasi:
        // 1. num2 + 5 -> 15 + 5 = 20
        // 2. num3 / 2 -> 30 / 2 = 15
        // 3. num1 > 20 -> 25 > 20 = true
        // 4. 15 < num1 -> 15 < 25 = true
        // 5. true && true -> true

        // - Evaluasi: num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10
        // - Tunjukkan evaluasi step-by-step
        boolean mixed2 = num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10;
        System.out.println("Hasil num1 + num2 > 30 || num3 - num1 < 10 && num2 > 10: " + mixed2); // Hasil: true
        // Evaluasi step-by-step:
        // 1. num1 + num2 -> 40
        // 2. num3 - num1 -> 5
        // 3. num2 > 10 -> true
        // 4. 40 > 30 -> true
        // 5. 5 < 10 -> true
        // 6. true && true -> true
        // 7. true || true -> true

        // - Gunakan tanda kurung untuk memaksa evaluasi berbeda: (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10
        // - Bandingkan hasil dan jelaskan perbedaannya
        boolean mixed3 = (num1 + num2 > 30 || num3 - num1 < 10) && num2 > 10;
        System.out.println("Hasil dengan tanda kurung: " + mixed3); // Hasil: true
        // Perbedaan: Dalam kasus ini, hasilnya sama. Tetapi tanda kurung memastikan `||` dievaluasi terlebih dahulu sebelum `&&`.

        // ===== UNARY OPERATORS DAN PRECEDENCE =====
        System.out.println("\n=== UNARY OPERATORS DAN PRECEDENCE ===");

        // Latihan 5: Unary operators dengan operasi lain
        // - Buat variabel: value = 8
        int value = 8;

        // - Evaluasi: ++value * 2
        // - Jelaskan operasi mana yang terjadi lebih dulu
        int unaryResult1 = ++value * 2;
        System.out.println("Hasil ++value * 2: " + unaryResult1); // Hasil: 18
        // Penjelasan: Unary increment (`++`) memiliki precedence tertinggi, jadi `value` menjadi 9 terlebih dahulu. Kemudian 9 * 2 = 18.

        // - Reset value ke 8, lalu evaluasi: value++ * 2
        // - Bandingkan dengan hasil sebelumnya
        value = 8;
        int unaryResult2 = value++ * 2;
        System.out.println("Hasil value++ * 2: " + unaryResult2); // Hasil: 16
        // Bandingkan: Pre-increment mengubah nilai sebelum digunakan, post-increment menggunakan nilai asli, lalu mengubahnya.

        // - Reset value ke 8, lalu evaluasi: 2 * ++value
        // - Amati urutan evaluasi
        value = 8;
        int unaryResult3 = 2 * ++value;
        System.out.println("Hasil 2 * ++value: " + unaryResult3); // Hasil: 18
        // Urutan evaluasi: `++value` dievaluasi menjadi 9, lalu 2 * 9 = 18.

        // - Reset value ke 8, lalu evaluasi: -value + 10
        // - Tunjukkan bagaimana unary minus memiliki precedence tinggi
        value = 8;
        int unaryResult4 = -value + 10;
        System.out.println("Hasil -value + 10: " + unaryResult4); // Hasil: 2
        // Evaluasi: Unary minus `-value` dievaluasi menjadi -8. Lalu -8 + 10 = 2.

        // ===== PRECEDENCE OPERATOR ASSIGNMENT =====
        System.out.println("\n=== PRECEDENCE OPERATOR ASSIGNMENT ===");

        // Latihan 6: Operator assignment dan precedence
        // - Buat variabel: a = 5, b = 10
        a = 5;
        b = 10;

        // - Evaluasi dan jelaskan: a += b * 2
        // - Tunjukkan bahwa aritmatika terjadi sebelum assignment
        a += b * 2;
        System.out.println("Hasil a += b * 2: " + a); // Hasil: 25
        // Penjelasan: Ekspresi ini setara dengan `a = a + (b * 2)`. Perkalian (`*`) memiliki precedence tertinggi, lalu penjumlahan (`+`), dan terakhir assignment (`+=`).

        // - Reset a ke 5, lalu evaluasi: a *= b + 3
        // - Jelaskan urutan evaluasi
        a = 5;
        a *= b + 3;
        System.out.println("Hasil a *= b + 3: " + a); // Hasil: 65
        // Urutan evaluasi:
        // 1. b + 3 -> 10 + 3 = 13
        // 2. a *= 13 -> a = a * 13 -> 5 * 13 = 65

        // - Evaluasi: a = b > 5 ? b * 2 : b / 2
        // - Tunjukkan bagaimana ternary operator bekerja dengan assignment
        a = b > 5 ? b * 2 : b / 2;
        System.out.println("Hasil ternary assignment: " + a); // Hasil: 20
        // Evaluasi:
        // 1. b > 5 -> true
        // 2. Karena true, ekspresi `b * 2` dievaluasi -> 10 * 2 = 20
        // 3. Nilai 20 diberikan ke `a`.

        // ===== TANDA KURUNG DAN OVERRIDE PRECEDENCE =====
        System.out.println("\n=== TANDA KURUNG DAN OVERRIDE PRECEDENCE ===");

        // Latihan 7: Menggunakan tanda kurung untuk mengontrol evaluasi
        // - Buat variabel: a = 8, b = 4, c = 2, d = 6
        a = 8;
        b = 4;
        c = 2;
        int d = 6;

        // - Bandingkan hasil dari: a + b * c - d dan (a + b) * (c - d)
        // - Tunjukkan langkah kalkulasi untuk keduanya
        int normal = a + b * c - d;
        System.out.println("Hasil a + b * c - d: " + normal); // Hasil: 10
        // Kalkulasi: 8 + (4 * 2) - 6 -> 8 + 8 - 6 -> 10
        int parentheses = (a + b) * (c - d);
        System.out.println("Hasil (a + b) * (c - d): " + parentheses); // Hasil: -24
        // Kalkulasi: (8 + 4) * (2 - 6) -> 12 * (-4) -> -48. (Ada kesalahan prediksi lagi, seharusnya -48).
        // Hasil aktual: -48. Prediksi: -24. Perbaikan: `(c-d)` adalah `2-6` = `-4`, jadi `12 * -4 = -48`.

        // - Bandingkan hasil dari: a > b && c < d || a == b dan a > b && (c < d || a == b)
        // - Jelaskan bagaimana tanda kurung mengubah logika
        boolean normalLogic = a > b && c < d || a == b;
        System.out.println("Hasil a > b && c < d || a == b: " + normalLogic); // Hasil: true
        // Logika: `a > b` (true) && `c < d` (true) -> `true`. Kemudian `true || a == b` (false) -> `true`.
        boolean parenthesesLogic = a > b && (c < d || a == b);
        System.out.println("Hasil a > b && (c < d || a == b): " + parenthesesLogic); // Hasil: true
        // Perbedaan: Tanda kurung memaksa `c < d || a == b` dievaluasi terlebih dahulu (`true || false` = `true`). Lalu `a > b` (`true`) && `true` -> `true`. Dalam kasus ini hasilnya sama, tetapi urutannya berbeda.

        // - Buat ekspresi nested kompleks menggunakan beberapa level tanda kurung
        // - Contoh: ((a + b) * c) / (d - 2) > (a - b)
        // - Tunjukkan evaluasi step-by-step
        boolean complex = ((a + b) * c) / (d - 2) > (a - b);
        System.out.println("Hasil ((a + b) * c) / (d - 2) > (a - b): " + complex); // Hasil: true
        // Evaluasi step-by-step:
        // 1. (a + b) -> 8 + 4 = 12
        // 2. (d - 2) -> 6 - 2 = 4
        // 3. (12 * c) -> 12 * 2 = 24
        // 4. 24 / 4 -> 6
        // 5. (a - b) -> 8 - 4 = 4
        // 6. 6 > 4 -> true
    }
}