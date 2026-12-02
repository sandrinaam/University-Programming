public class QuickSortDemo {
    // Разделяне: pivot (опорен) е последният елемент
    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;           // край на зоната с елементи <= pivot
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, high);  // pivot застава на крайната си позиция
        return i + 1;
    }

    static void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quickSort(a, low, p - 1);     // лявата част
            quickSort(a, p + 1, high);    // дясната част
        }
    }

    static void printArray(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }
}
