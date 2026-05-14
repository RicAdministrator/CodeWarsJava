import java.util.Arrays;

class Snail {
    public static void main(String[] args) {
        int[][] array = { { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 } };

        int[] r = snail(array);

        int[] expectedOutput = { 1, 2, 3, 6, 9, 8, 7, 4, 5 };

        for (int a : r) {
            System.out.println(a);
        }

        System.out.println(Arrays.equals(r, expectedOutput));
    }

    public static int[] snail(int[][] array) {
        int[] output = new int[array.length * array[0].length];
        int counter1 = 0;
        int counter2 = array[0].length - 1;
        int counter3 = 1;
        int counter4 = array[0].length - 2;
        int outputIndex = 0;
        do {
            for (int a = counter1; a <= counter2; a++) {
                output[outputIndex] = array[counter1][a];
                outputIndex++;
            }
            for (int a = counter3; a <= counter2; a++) {
                output[outputIndex] = array[a][counter2];
                outputIndex++;
            }
            for (int a = counter4; a >= counter1; a--) {
                output[outputIndex] = array[counter2][a];
                outputIndex++;
            }
            for (int a = counter4; a >= counter3; a--) {
                output[outputIndex] = array[a][counter1];
                outputIndex++;
            }
            counter1++;
            counter2--;
            counter3++;
            counter4--;
        } while (outputIndex < output.length);
        return output;
    }
}