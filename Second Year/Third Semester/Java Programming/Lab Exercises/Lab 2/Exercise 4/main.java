public class Main {
    public static void main(String[] args) {
        int[] a = { 6, 4, 3, 5, 1, 2 };

        System.out.print("Преди сортиране: ");
        QuickSortDemo.printArray(a);

        QuickSortDemo.quickSort(a, 0, a.length - 1);

        System.out.print("След сортиране:  ");
        QuickSortDemo.printArray(a);
    }

}
