import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BinarySearch {
    private static class Pemain {
        String tim;
        int nomor;
        int tinggi;
        int berat;

        Pemain(String tim, int nomor, int tinggi, int berat) {
            this.tim = tim;
            this.nomor = nomor;
            this.tinggi = tinggi;
            this.berat = berat;
        }

        @Override
        public String toString() {
            return String.format("Tim %s-%02d | Tinggi: %d cm | Berat: %d kg", tim, nomor, tinggi, berat);
        }
    }

    public static void main(String[] args) {
        List<Pemain> timA = new ArrayList<>();
        List<Pemain> timB = new ArrayList<>();

        // Data Tim A
        timA.add(new Pemain("A", 1, 168, 50));
        timA.add(new Pemain("A", 2, 170, 60));
        timA.add(new Pemain("A", 3, 165, 56));
        timA.add(new Pemain("A", 4, 168, 55));
        timA.add(new Pemain("A", 5, 172, 60));
        timA.add(new Pemain("A", 6, 170, 70));
        timA.add(new Pemain("A", 7, 169, 66));
        timA.add(new Pemain("A", 8, 165, 56));
        timA.add(new Pemain("A", 9, 171, 72));
        timA.add(new Pemain("A", 10, 166, 56));

        // Data Tim B
        timB.add(new Pemain("B", 1, 170, 66));
        timB.add(new Pemain("B", 2, 167, 60));
        timB.add(new Pemain("B", 3, 165, 59));
        timB.add(new Pemain("B", 4, 166, 58));
        timB.add(new Pemain("B", 5, 168, 58));
        timB.add(new Pemain("B", 6, 175, 71));
        timB.add(new Pemain("B", 7, 172, 68));
        timB.add(new Pemain("B", 8, 171, 68));
        timB.add(new Pemain("B", 9, 168, 65));
        timB.add(new Pemain("B", 10, 169, 60));

        Comparator<Pemain> byTinggi = Comparator.comparingInt(p -> p.tinggi);
        Comparator<Pemain> byBerat = Comparator.comparingInt(p -> p.berat);
        Collections.sort(timA, byTinggi);
        Collections.sort(timB, byTinggi);
        List<Pemain> timAByWeight = new ArrayList<>(timA);
        Collections.sort(timAByWeight, byBerat);
        List<Pemain> timBByWeight = new ArrayList<>(timB);
        Collections.sort(timBByWeight, byBerat);

        System.out.println("Data Tim A (tersortir berdasarkan tinggi):");
        printList(timA);
        System.out.println("\nData Tim B (tersortir berdasarkan tinggi):");
        printList(timB);

        int targetTinggiA = 165;
        int targetTinggiB = 171;
        int count168 = 168;
        int count160 = 160;
        int weight56 = 56;
        int weight53 = 53;

        Pemain hasilA = binarySearchByHeight(timA, targetTinggiA);
        Pemain hasilB = binarySearchByHeight(timB, targetTinggiB);

        System.out.println("\nHasil binary search pada Tim A untuk tinggi " + targetTinggiA + " cm:");
        System.out.println(hasilA != null ? hasilA : "Pemain tidak ditemukan.");

        System.out.println("\nHasil binary search pada Tim B untuk tinggi " + targetTinggiB + " cm:");
        System.out.println(hasilB != null ? hasilB : "Pemain tidak ditemukan.");

        int jumlah168 = countOccurrencesByHeight(timB, count168);
        int jumlah160 = countOccurrencesByHeight(timB, count160);
        System.out.println("\nJumlah pemain Tim B dengan tinggi " + count168 + " cm: " + jumlah168);
        System.out.println("Jumlah pemain Tim B dengan tinggi " + count160 + " cm: " + jumlah160);

        int jumlah56 = countOccurrencesByWeight(timAByWeight, weight56);
        int jumlah53 = countOccurrencesByWeight(timAByWeight, weight53);
        System.out.println("\nJumlah pemain Tim A dengan berat " + weight56 + " kg: " + jumlah56);
        System.out.println("Jumlah pemain Tim A dengan berat " + weight53 + " kg: " + jumlah53);

        List<Integer> matchingHeights = new ArrayList<>();
        List<Integer> matchingWeights = new ArrayList<>();

        for (Pemain p : timA) {
            if (!matchingHeights.contains(p.tinggi) && binarySearchByHeight(timB, p.tinggi) != null) {
                matchingHeights.add(p.tinggi);
            }
        }
        for (Pemain p : timAByWeight) {
            if (!matchingWeights.contains(p.berat) && binarySearchByWeight(timBByWeight, p.berat) != null) {
                matchingWeights.add(p.berat);
            }
        }

        System.out.println("\nApakah ada pemain Tim A dengan tinggi yang sama dengan pemain Tim B?");
        if (matchingHeights.isEmpty()) {
            System.out.println("Tidak ada.");
        } else {
            System.out.println("Ya. Tinggi yang sama: " + matchingHeights);
        }

        System.out.println("\nApakah ada pemain Tim A dengan berat yang sama dengan pemain Tim B?");
        if (matchingWeights.isEmpty()) {
            System.out.println("Tidak ada.");
        } else {
            System.out.println("Ya. Berat yang sama: " + matchingWeights);
        }
    }

    private static int countOccurrencesByHeight(List<Pemain> daftar, int targetTinggi) {
        int first = findFirstOccurrence(daftar, targetTinggi);
        if (first == -1) {
            return 0;
        }
        int last = findLastOccurrence(daftar, targetTinggi);
        return last - first + 1;
    }

    private static int countOccurrencesByWeight(List<Pemain> daftar, int targetBerat) {
        int first = findFirstWeightOccurrence(daftar, targetBerat);
        if (first == -1) {
            return 0;
        }
        int last = findLastWeightOccurrence(daftar, targetBerat);
        return last - first + 1;
    }

    private static int findFirstOccurrence(List<Pemain> daftar, int targetTinggi) {
        int left = 0;
        int right = daftar.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);
            if (p.tinggi == targetTinggi) {
                result = mid;
                right = mid - 1;
            } else if (p.tinggi < targetTinggi) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private static int findLastOccurrence(List<Pemain> daftar, int targetTinggi) {
        int left = 0;
        int right = daftar.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);
            if (p.tinggi == targetTinggi) {
                result = mid;
                left = mid + 1;
            } else if (p.tinggi < targetTinggi) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private static int findFirstWeightOccurrence(List<Pemain> daftar, int targetBerat) {
        int left = 0;
        int right = daftar.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);
            if (p.berat == targetBerat) {
                result = mid;
                right = mid - 1;
            } else if (p.berat < targetBerat) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private static int findLastWeightOccurrence(List<Pemain> daftar, int targetBerat) {
        int left = 0;
        int right = daftar.size() - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);
            if (p.berat == targetBerat) {
                result = mid;
                left = mid + 1;
            } else if (p.berat < targetBerat) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }

    private static Pemain binarySearchByHeight(List<Pemain> daftar, int targetTinggi) {
        int left = 0;
        int right = daftar.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);

            if (p.tinggi == targetTinggi) {
                return p;
            }
            if (p.tinggi < targetTinggi) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }

    private static Pemain binarySearchByWeight(List<Pemain> daftar, int targetBerat) {
        int left = 0;
        int right = daftar.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            Pemain p = daftar.get(mid);

            if (p.berat == targetBerat) {
                return p;
            }
            if (p.berat < targetBerat) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return null;
    }

    private static void printList(List<Pemain> daftar) {
        for (Pemain p : daftar) {
            System.out.println(p);
        }
    }
}
