import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TB {
    private static class Pemain {
        String tim;
        int tinggi;
        int berat;
        int nomor;

        Pemain(String tim, int nomor, int tinggi, int berat) {
            this.tim = tim;
            this.nomor = nomor;
            this.tinggi = tinggi;
            this.berat = berat;
        }

        @Override
        public String toString() {
            return String.format("%s-%02d | Tinggi: %d cm | Berat: %d kg", tim, nomor, tinggi, berat);
        }
    }

    public static void main(String[] args) {
        List<Pemain> pemain = new ArrayList<>();

        // Data Tim A
        pemain.add(new Pemain("A", 1, 168, 50));
        pemain.add(new Pemain("A", 2, 170, 60));
        pemain.add(new Pemain("A", 3, 165, 56));
        pemain.add(new Pemain("A", 4, 168, 55));
        pemain.add(new Pemain("A", 5, 172, 60));
        pemain.add(new Pemain("A", 6, 170, 70));
        pemain.add(new Pemain("A", 7, 169, 66));
        pemain.add(new Pemain("A", 8, 165, 56));
        pemain.add(new Pemain("A", 9, 171, 72));
        pemain.add(new Pemain("A", 10, 166, 56));

        // Data Tim B
        pemain.add(new Pemain("B", 1, 170, 66));
        pemain.add(new Pemain("B", 2, 167, 60));
        pemain.add(new Pemain("B", 3, 165, 59));
        pemain.add(new Pemain("B", 4, 166, 58));
        pemain.add(new Pemain("B", 5, 168, 58));
        pemain.add(new Pemain("B", 6, 175, 71));
        pemain.add(new Pemain("B", 7, 172, 68));
        pemain.add(new Pemain("B", 8, 171, 68));
        pemain.add(new Pemain("B", 9, 168, 65));
        pemain.add(new Pemain("B", 10, 169, 60));

        List<Pemain> heightAsc = new ArrayList<>(pemain);
        List<Pemain> heightDesc = new ArrayList<>(pemain);
        List<Pemain> weightAsc = new ArrayList<>(pemain);
        List<Pemain> weightDesc = new ArrayList<>(pemain);

        Comparator<Pemain> byTinggi = Comparator.comparingInt((Pemain p) -> p.tinggi)
                .thenComparing(p -> p.tim)
                .thenComparingInt(p -> p.nomor);
        Comparator<Pemain> byBerat = Comparator.comparingInt((Pemain p) -> p.berat)
                .thenComparing(p -> p.tim)
                .thenComparingInt(p -> p.nomor);

        Collections.sort(heightAsc, byTinggi);
        Collections.sort(heightDesc, byTinggi.reversed());
        Collections.sort(weightAsc, byBerat);
        Collections.sort(weightDesc, byBerat.reversed());

        System.out.println("Data pemain kedua tim terurut berdasarkan tinggi badan:");
        System.out.println("\nA. Ascending (menaik)");
        printList(heightAsc);
        System.out.println("\nB. Descending (menurun)");
        printList(heightDesc);

        System.out.println("\nData pemain kedua tim terurut berdasarkan berat badan:");
        System.out.println("\nC. Ascending (menaik)");
        printList(weightAsc);
        System.out.println("\nD. Descending (menurun)");
        printList(weightDesc);

        System.out.println("\nStatistik tinggi dan berat badan per tim:");
        printTeamStats(pemain, "A");
        printTeamStats(pemain, "B");

        List<Pemain> timC = new ArrayList<>();
        for (Pemain p : pemain) {
            if ("B".equals(p.tim)) {
                timC.add(new Pemain("C", p.nomor, p.tinggi, p.berat));
            }
        }

        System.out.println("\nSalin seluruh anggota Tim B ke Tim C yang baru dibentuk:");
        printList(timC);
    }

    private static void printList(List<Pemain> daftar) {
        for (Pemain p : daftar) {
            System.out.println(p);
        }
    }

    private static void printTeamStats(List<Pemain> pemain, String tim) {
        int minTinggi = Integer.MAX_VALUE;
        int maxTinggi = Integer.MIN_VALUE;
        int minBerat = Integer.MAX_VALUE;
        int maxBerat = Integer.MIN_VALUE;

        for (Pemain p : pemain) {
            if (!p.tim.equals(tim)) {
                continue;
            }
            if (p.tinggi < minTinggi) {
                minTinggi = p.tinggi;
            }
            if (p.tinggi > maxTinggi) {
                maxTinggi = p.tinggi;
            }
            if (p.berat < minBerat) {
                minBerat = p.berat;
            }
            if (p.berat > maxBerat) {
                maxBerat = p.berat;
            }
        }

        System.out.printf("\nTim %s:\n", tim);
        System.out.printf("  Tinggi badan minimum: %d cm\n", minTinggi);
        System.out.printf("  Tinggi badan maksimum: %d cm\n", maxTinggi);
        System.out.printf("  Berat badan minimum: %d kg\n", minBerat);
        System.out.printf("  Berat badan maksimum: %d kg\n", maxBerat);
    }
}
