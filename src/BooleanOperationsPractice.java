public class BooleanOperationsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Operasi Boolean
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * operator boolean, operasi logika, dan evaluasi short-circuit.
         */

        // ===== OPERATOR BOOLEAN DASAR =====
        System.out.println("=== OPERATOR BOOLEAN DASAR ===");

        // Latihan 1: Berlatih operator AND (&&)
        // - Buat variabel boolean: isLoggedIn = true, hasPermission = false
        boolean isLoggedIn = true;
        boolean hasPermission = false;

        // - Gunakan operator AND untuk mengecek apakah user bisa akses admin panel (kedua kondisi harus true)
        boolean canAccessAdmin = isLoggedIn && hasPermission;
        System.out.println("Bisa akses admin panel? " + canAccessAdmin);

        // - Test keempat kombinasi operator AND:
        // true && true, true && false, false && true, false && false
        System.out.println("true && true: " + (true && true));
        System.out.println("true && false: " + (true && false));
        System.out.println("false && true: " + (false && true));
        System.out.println("false && false: " + (false && false));

        // Latihan 2: Berlatih operator OR (||)
        // - Buat variabel boolean: isWeekend = false, isHoliday = true
        boolean isWeekend = false;
        boolean isHoliday = true;

        // - Gunakan operator OR untuk mengecek apakah hari libur (salah satu kondisi bisa true)
        boolean isDayOff = isWeekend || isHoliday;
        System.out.println("Apakah hari libur? " + isDayOff);

        // - Test keempat kombinasi operator OR:
        // true || true, true || false, false || true, false || false
        System.out.println("true || true: " + (true || true));
        System.out.println("true || false: " + (true || false));
        System.out.println("false || true: " + (false || true));
        System.out.println("false || false: " + (false || false));

        // Latihan 3: Berlatih operator NOT (!)
        // - Buat variabel boolean: isRaining = true
        boolean isRaining = true;

        // - Gunakan operator NOT untuk membuat variabel 'isSunny'
        boolean isSunny = !isRaining;
        System.out.println("Apakah cerah? " + isSunny);

        // - Terapkan operator NOT dua kali (!(!isRaining)) dan amati hasilnya
        boolean doubleNot = !!isRaining;
        System.out.println("!!isRaining: " + doubleNot);

        // - Gunakan NOT dengan perbandingan: !(5 > 3) dan jelaskan hasilnya
        System.out.println("!(5 > 3): " + !(5 > 3));
        // Penjelasan: Ekspresi (5 > 3) adalah 'true'. Operator NOT (!) membalik nilai boolean tersebut menjadi 'false'.

        // ===== EKSPRESI BOOLEAN GABUNGAN =====
        System.out.println("\n=== EKSPRESI BOOLEAN GABUNGAN ===");

        // Latihan 4: Gabungkan beberapa operator boolean
        // - Buat variabel untuk evaluasi siswa
        boolean attendanceGood = true;
        boolean gradesHigh = false;
        boolean behaviorGood = true;

        // - Buat ekspresi untuk "siswa outstanding": attendanceGood && gradesHigh && behaviorGood
        boolean isOutstanding = attendanceGood && gradesHigh && behaviorGood;
        System.out.println("Apakah siswa outstanding? " + isOutstanding);

        // - Buat ekspresi untuk "siswa memuaskan": attendanceGood && (gradesHigh || behaviorGood)
        boolean isSatisfactory = attendanceGood && (gradesHigh || behaviorGood);
        System.out.println("Apakah siswa memuaskan? " + isSatisfactory);

        // - Buat ekspresi untuk "perlu perbaikan": !attendanceGood || !behaviorGood
        boolean needsImprovement = !attendanceGood || !behaviorGood;
        System.out.println("Apakah siswa perlu perbaikan? " + needsImprovement);

        // ===== APLIKASI PRAKTIS =====
        System.out.println("\n=== APLIKASI PRAKTIS ===");

        // Latihan 5: Sistem kontrol akses
        // - Buat variabel untuk sistem keamanan
        boolean hasKeyCard = true;
        boolean knowsPassword = false;
        boolean isAuthorizedTime = true;
        boolean isEmergency = false;

        // - Buat logika untuk akses normal: hasKeyCard && knowsPassword && isAuthorizedTime
        boolean normalAccess = hasKeyCard && knowsPassword && isAuthorizedTime;
        System.out.println("Akses normal diizinkan? " + normalAccess);

        // - Buat logika untuk akses darurat: isEmergency || (hasKeyCard && isAuthorizedTime)
        boolean emergencyAccess = isEmergency || (hasKeyCard && isAuthorizedTime);
        System.out.println("Akses darurat diizinkan? " + emergencyAccess);

        // - Buat logika untuk akses ditolak: !(akses normal OR akses darurat)
        boolean accessDenied = !(normalAccess || emergencyAccess);
        System.out.println("Akses ditolak? " + accessDenied);

        // Latihan 6: Pengambilan keputusan berdasarkan cuaca
        // - Buat variabel kondisi cuaca
        boolean iisRaining = false;
        boolean isSnowing = true;
        int temperature = -5;
        boolean isCloudy = true;

        // - Tentukan apakah cuaca bagus untuk aktivitas outdoor
        // Cuaca bagus: tidak hujan AND tidak salju AND suhu > 0
        boolean goodForOutdoor = !iisRaining && !isSnowing && temperature > 0;
        System.out.println("Apakah cuaca bagus untuk aktivitas outdoor? " + goodForOutdoor);

        // - Tentukan apakah Anda butuh payung: isRaining OR (isCloudy AND temperature > 20)
        boolean needUmbrella = isRaining || (isCloudy && temperature > 20);
        System.out.println("Apakah butuh payung? " + needUmbrella);

        // - Tentukan apakah jalan mungkin berbahaya: isSnowing OR (isRaining AND temperature < 5)
        boolean dangerousRoad = isSnowing || (isRaining && temperature < 5);
        System.out.println("Apakah jalan berbahaya? " + dangerousRoad);

        // ===== EVALUASI SHORT-CIRCUIT =====
        System.out.println("\n=== EVALUASI SHORT-CIRCUIT ===");

        // Latihan 7: Demonstrasikan perilaku short-circuit dengan AND
        // - Buat variabel: a = 5, b = 0
        int a = 5;
        int b = 0;

        // - Buat ekspresi boolean: (b != 0) && (a / b > 2)
        // Ini TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean andShortCircuit = (b != 0) && (a / b > 2);
        System.out.println("(b != 0) && (a / b > 2): " + andShortCircuit);
        // Penjelasan: Ekspresi pertama (b != 0) dievaluasi sebagai `false`. Karena operator `&&` memerlukan kedua sisi untuk menjadi `true`, Java mengabaikan ekspresi kedua dan tidak mencoba membaginya dengan nol.

        // - Buat ekspresi lain: (b == 0) || (a / b > 2)
        // Ini juga TIDAK seharusnya menyebabkan division by zero karena evaluasi short-circuit
        boolean orShortCircuit = (b == 0) || (a / b > 2);
        System.out.println("(b == 0) || (a / b > 2): " + orShortCircuit);
        // Penjelasan: Ekspresi pertama (b == 0) dievaluasi sebagai `true`. Karena operator `||` hanya memerlukan satu sisi untuk menjadi `true`, Java mengabaikan ekspresi kedua dan tidak mencoba membaginya dengan nol.

        // - Jelaskan dalam komentar mengapa ekspresi ini aman

        // Latihan 8: Short-circuit dengan pemanggilan method (simulasi)
        // - Buat variabel untuk simulasi operasi mahal
        boolean expensiveCheck1 = false;
        boolean expensiveCheck2 = true;

        // - Simulasikan AND short-circuit: expensiveCheck1 && expensiveCheck2
        System.out.println("Simulasi AND short-circuit:");
        if (expensiveCheck1 && expensiveCheck2) {
            // Kode ini tidak akan pernah dieksekusi
        }
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        /*
         * Dalam `expensiveCheck1 && expensiveCheck2`:
         * `expensiveCheck1` akan dievaluasi. Karena nilainya `false`, ekspresi keseluruhan pasti `false`.
         * Java akan melakukan "short-circuit" dan tidak akan mengevaluasi `expensiveCheck2`.
         */

        // - Simulasikan OR short-circuit: expensiveCheck2 || expensiveCheck1
        System.out.println("Simulasi OR short-circuit:");
        if (expensiveCheck2 || expensiveCheck1) {
            // Kode ini akan dieksekusi
        }
        // Tambahkan komentar tentang "method" mana yang akan dipanggil
        /*
         * Dalam `expensiveCheck2 || expensiveCheck1`:
         * `expensiveCheck2` akan dievaluasi. Karena nilainya `true`, ekspresi keseluruhan pasti `true`.
         * Java akan melakukan "short-circuit" dan tidak akan mengevaluasi `expensiveCheck1`.
         */
    }
}