public class CountingSort {
    // Sorting Algorithm //
    public static int[] countingSort(int[] A) {
        int[] B = new int[A.length];
        int[] C = new int[getMax(A) + 1];

        // Set all element in C to 0
        for (int i = 0; i < C.length; i++) {
            C[i] = 0;
        }
        // Each element in C will define duplicated amount of element in A
        for (int j = 0; j < A.length; j++) {
            C[A[j]]++;
        }
        // Less than or equal to the element
        for (int i = 1; i < C.length; i++) {
            C[i] = C[i] + C[i-1];
        }
        // Apply the sorting into B
        for (int j = B.length - 1; j >= 0; j--) {
            B[C[A[j]] - 1] = A[j];
            C[A[j]]--;
        }

        return B;
    }

    public static int[] extendedCountingSort(int[] A) {
        int[] B = new int[A.length];
        int[] C = new int[getMax(A) + 1 - getMin(A)];

        for (int i = 0; i < C.length; i++)
            C[i] = 0;
        for (int j = 0; j < A.length; j++)
            C[A[j] - getMin(A)]++;
        for (int i = 1; i < C.length; i++)
            C[i] = C[i] + C[i-1];
        for (int j = B.length - 1; j >= 0; j--) {
            B[C[A[j] - getMin(A)] - 1] = A[j];
            C[A[j] - getMin(A)]--;
        }
        return B;
    }

    public static double[] decimalCountingSort(double[] A) {
        int mltpX = getDecimalMultiplier(A);
        double[] B = new double[A.length];
        int[] C = new int[(int)(getMaxDecimal(A) * mltpX) + 1];

        for (int i = 0; i < C.length; i++)
            C[i] = 0;
        for (int j = 0; j < A.length; j++)
            C[(int)(A[j] * mltpX)]++;
        for (int i = 1; i < C.length; i++)
            C[i] = C[i] + C[i-1];
        for (int j = B.length - 1; j >= 0; j--) {
            B[C[(int)(A[j] * mltpX)] - 1] = A[j];
            C[(int)(A[j] * mltpX)]--;
        }
        return B;
    }

    // Extra Function //
    public static int getMax(int[] A) {
        int max = A[0];
        for (int i = 1; i < A.length; i++) {
            if (max < A[i])
                max = A[i];
        }
        return max;
    }
    public static int getMin(int[] A) {
        int min = A[0];
        for (int i = 1; i < A.length; i++) {
            if (min > A[i])
                min = A[i];
        }
        return min;
    }
    public static double getMaxDecimal(double[] A) {
        double max = A[0];
        for (int i = 0; i < A.length; i++)
            if (max < A[i])
                max = A[i];
        return max;
    }
    public static int getDecimalMultiplier(double[] A) {
        for (int i = 0; i < A.length; i++) {
            if ((A[i] != 0) && (A[i] != (int)(A[i]))) {
                String number = Double.toString(A[i]);
                int index = number.indexOf('.');
                int precision = (index < 0) ? 0 : number.length() - index - 1;
                return (int) Math.pow(10, precision);
            }
        }
        return 1;
    }
}
