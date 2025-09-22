// package ComputeArray;

public class ComputeArray {
    public static int[] computeArray(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Null value");
        }
        int[] res = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            int elem = array[i];
            if (elem % 3 == 0) {
                res[i] = elem * 5;
            } else if (elem % 3 == 1) {
                res[i] = elem + 7;
            } else {
                res[i] = elem;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] array = ComputeArray.computeArray(new int[] { 9, 13, 8, 23, 1, 0, 89 });
        for (int i : array) {
            System.out.print(i + " ");
        }
    }
}
