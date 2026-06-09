public class CocktailSort {

    public static void sort(int[] arr) {

        boolean swapped = true;
        int start = 0;
        int end = arr.length - 1;

        while (swapped) {

            swapped = false;

            for (int i = start; i < end; i++) {

                if (arr[i] > arr[i + 1]) {

                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped)
                break;

            swapped = false;
            end--;

            for (int i = end - 1; i >= start; i--) {

                if (arr[i] > arr[i + 1]) {

                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;

                    swapped = true;
                }
            }

            start++;
        }
    }

    public static void main(String[] args) {

        int[] vetor = {5, 3, 8, 1, 4};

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