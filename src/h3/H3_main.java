package h3;

public class H3_main {

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        System.out.println(compareArraysVal(a, b)); // false
        System.out.println(compareArraysVal(a, c)); // true
        System.out.println(compareArraysVal(a, d)); // false
        System.out.println(compareArraysVal(a, e)); // true
        System.out.println(compareArraysVal(a, f)); // false
        System.out.println(compareArraysVal(f, f)); // true
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        // Prüfen, ob die Längen gleich sind
        if (a.length != b.length) {
            return false;
        }

        // Arrays selbst sortieren (Bubble Sort)
        bubbleSort(a);
        bubbleSort(b);

        // Werte an den gleichen Positionen vergleichen
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true; // Alles passt
    }

    // Bubble Sort Methode
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Werte tauschen
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}


