import java.util.Scanner;

public class GcdQuickSort {

    // НОД по алгоритъма на Евклид
    static int gcd(int a, int b) {
        if (a < 0) a = -a;       // работим с абсолютни стойности
        if (b < 0) b = -b;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    // НОД на всички двойки съседни елементи (вляво-вдясно и горе-долу)
    static int[] buildGcdArray(int[][] A, int n, int m) {
        int count = n * (m - 1) + (n - 1) * m;   // брой на съседните двойки
        int[] res = new int[count];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (j + 1 < m) {                 // съсед вдясно
                    res[cnt] = gcd(A[i][j], A[i][j + 1]);
                    cnt++;
                }
                if (i + 1 < n) {                 // съсед отдолу
                    res[cnt] = gcd(A[i][j], A[i + 1][j]);
                    cnt++;
                }
            }
        }
        return res;
    }

    // Размяна на два елемента в масива
    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    // Разделяне по схемата на Ломуто: pivot е последният елемент
    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;            // край на зоната с елементи <= pivot
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, high);   // pivot застава на крайната си позиция
        return i + 1;
    }

    // Бърза сортировка
    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quickSort(a, low, p - 1);    // лявата част
            quickSort(a, p + 1, high);   // дясната част
        }
    }

    static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Брой редове n: ");
        int n = sc.nextInt();
        System.out.print("Брой стълбове m: ");
        int m = sc.nextInt();

        int[][] A = new int[n][m];
        System.out.println("Въведете елементите на матрицата:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        if (n * m < 2) {
            System.out.println("Матрицата трябва да има поне 2 елемента.");
            return;
        }

        int[] g = buildGcdArray(A, n, m);
        System.out.print("НОД преди сортиране: ");
        printArray(g);

        quickSort(g, 0, g.length - 1);
        System.out.print("НОД след сортиране:  ");
        printArray(g);
    }
}
