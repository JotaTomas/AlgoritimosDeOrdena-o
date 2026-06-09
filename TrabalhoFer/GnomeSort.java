public class GnomeSort {

    public static void sort(int[] arr) {

        int index = 0;

        while (index < arr.length) {

            if (index == 0 || arr[index] >= arr[index - 1]) {

                index++;

            } else {

                int temp = arr[index];
                arr[index] = arr[index - 1];
                arr[index - 1] = temp;

                index--;
            }
        }
    }

    public static void main(String[] args) {

        int[] vetor = {5, 3, 2, 4};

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