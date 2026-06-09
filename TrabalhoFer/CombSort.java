public class CombSort {

    public static void sort(int[] arr) {

        int n = arr.length;
        int gap = n;
        boolean swapped = true;

        while (gap > 1 || swapped) {

            gap = (int) (gap / 1.3);

            if (gap < 1)
                gap = 1;

            swapped = false;

            for (int i = 0; i < n - gap; i++) {

                if (arr[i] > arr[i + gap]) {

                    int temp = arr[i];
                    arr[i] = arr[i + gap];
                    arr[i + gap] = temp;

                    swapped = true;
                }
            }
        }
    }

    public static void main(String[] args) {

        int[] vetor = {8, 4, 1, 56, 3, 44, 23};

        System.out.println("Antes da ordenação:");

        for (int n : vetor) {
            System.out.print(n + " ");
        }

        System.out.println();

        sort(vetor);

        System.out.println("Depois da ordenação:");

        for (int n : vetor) {
            System.out.print(n + " ");
        }
    }
}