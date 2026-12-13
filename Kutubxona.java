import java.util.Scanner;

public class Kutubxona {
    static final int MAX = 100;
    static String[] nomlar = new String[MAX];
    static String[] mualliflar = new String[MAX];
    static int soni = 0;

    static void qoshish(String nom, String muallif) {
        if (nom.isEmpty() || muallif.isEmpty() || soni >= MAX) {
            System.out.println("Kitob qo'shilmadi!");
            return;
        }
        nomlar[soni] = nom;
        mualliflar[soni] = muallif;
        soni++;
    }

    // Turli tutuq belgilarini va katta-kichik harflarni bir xil qiladi
    static String kichik(String matn) {
        return matn.trim().toLowerCase().replaceAll("[’‘ʻʼ`]", "'");
    }

    static void chiqarish(int i) {
        System.out.println(nomlar[i] + " - " + mualliflar[i]);
    }

    static void hammasi() {
        for (int i = 0; i < soni; i++) {
            chiqarish(i);
        }
    }

    // Chiziqli qidiruv
    static void qidirish(String[] massiv, String soz) {
        boolean topildi = false;
        for (int i = 0; i < soni; i++) {
            if (!soz.isEmpty() && kichik(massiv[i]).contains(kichik(soz))) {
                chiqarish(i);
                topildi = true;
            }
        }
        if (!topildi) {
            System.out.println("Kitob topilmadi.");
        }
    }

    // Pufakcha (bubble sort) usulida saralash
    static void saralash() {
        for (int i = 0; i < soni - 1; i++) {
            for (int j = 0; j < soni - 1 - i; j++) {
                if (kichik(nomlar[j]).compareTo(kichik(nomlar[j + 1])) > 0) {
                    String t = nomlar[j];
                    nomlar[j] = nomlar[j + 1];
                    nomlar[j + 1] = t;

                    t = mualliflar[j];
                    mualliflar[j] = mualliflar[j + 1];
                    mualliflar[j + 1] = t;
                }
            }
        }
    }

    static void hisoblash() {
        for (int i = 0; i < soni; i++) {
            int belgilar = nomlar[i].length();
            int sozlar = nomlar[i].trim().split("\\s+").length;
            System.out.println(nomlar[i] + ": " + belgilar + " belgi, " + sozlar + " so'z");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        qoshish("O'tkan kunlar", "Abdulla Qodiriy");
        qoshish("Mehrobdan chayon", "Abdulla Qodiriy");
        qoshish("Kecha va kunduz", "Cho'lpon");
        qoshish("Sarob", "Abdulla Qahhor");
        qoshish("Shum bola", "G'afur G'ulom");

        while (true) {
            System.out.println("\n===== KUTUBXONA =====");
            System.out.println("1. Barcha kitoblar");
            System.out.println("2. Kitob qo'shish");
            System.out.println("3. Nom bo'yicha qidirish");
            System.out.println("4. Muallif bo'yicha qidirish");
            System.out.println("5. Alfavit bo'yicha saralash");
            System.out.println("6. Belgi va so'zlar soni");
            System.out.println("0. Chiqish");
            System.out.print("Tanlov: ");

            if (!sc.hasNextLine()) {
                break;
            }
            String tanlov = sc.nextLine().trim();

            switch (tanlov) {
                case "1":
                    hammasi();
                    break;
                case "2":
                    System.out.print("Kitob nomi: ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Muallif: ");
                    String muallif = sc.nextLine().trim();
                    qoshish(nom, muallif);
                    break;
                case "3":
                    System.out.print("Kitob nomi: ");
                    qidirish(nomlar, sc.nextLine().trim());
                    break;
                case "4":
                    System.out.print("Muallif: ");
                    qidirish(mualliflar, sc.nextLine().trim());
                    break;
                case "5":
                    saralash();
                    hammasi();
                    break;
                case "6":
                    hisoblash();
                    break;
                case "0":
                    System.out.println("Dastur tugadi.");
                    return;
                default:
                    System.out.println("Noto'g'ri tanlov!");
            }
        }
    }
}
