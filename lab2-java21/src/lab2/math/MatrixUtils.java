package lab2.math;

/**
 * Набор вспомогательных операций над векторами и матрицами.
 *
 * <p>Класс сделан отдельным, чтобы математическая логика не была размазана
 * по генератору, статистике и UI.</p>
 */
public class MatrixUtils {

    private MatrixUtils() {
    }

    public static double[] copyVector(double[] source) {
        double[] copy = new double[source.length];
        System.arraycopy(source, 0, copy, 0, source.length);
        return copy;
    }

    public static double[][] copyMatrix(double[][] source) {
        double[][] copy = new double[source.length][];
        for (int i = 0; i < source.length; i++) {
            copy[i] = copyVector(source[i]);
        }
        return copy;
    }

    /**
     * Проверяет симметричность матрицы с заданной погрешностью.
     */
    public static void assertSymmetric(double[][] matrix, double eps) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                if (Math.abs(matrix[i][j] - matrix[j][i]) > eps) {
                    throw new IllegalArgumentException("Матрица несимметрична: элементы [" + i + "][" + j + "] и [" + j + "][" + i + "] различаются");
                }
            }
        }
    }

    /**
     * Умножение нижнетреугольной матрицы A на вектор U.
     *
     * <p>Здесь можно было бы использовать общее матричное умножение, но для
     * лабораторной лучше явно показать формирование X = A * U + mX.</p>
     */
    public static double[] multiplyLowerTriangularByVector(double[][] lowerTriangularMatrix, double[] vector) {
        int n = lowerTriangularMatrix.length;
        double[] result = new double[n];
        for (int i = 0; i < n; i++) {
            double sum = 0.0;
            for (int j = 0; j <= i; j++) {
                sum += lowerTriangularMatrix[i][j] * vector[j];
            }
            result[i] = sum;
        }
        return result;
    }

    public static double[] add(double[] left, double[] right) {
        if (left.length != right.length) {
            throw new IllegalArgumentException("Размерности векторов не совпадают");
        }
        double[] result = new double[left.length];
        for (int i = 0; i < left.length; i++) {
            result[i] = left[i] + right[i];
        }
        return result;
    }

    public static double[] subtract(double[] left, double[] right) {
        if (left.length != right.length) {
            throw new IllegalArgumentException("Размерности векторов не совпадают");
        }
        double[] result = new double[left.length];
        for (int i = 0; i < left.length; i++) {
            result[i] = left[i] - right[i];
        }
        return result;
    }

    public static double[][] subtract(double[][] left, double[][] right) {
        if (left.length != right.length || left[0].length != right[0].length) {
            throw new IllegalArgumentException("Размерности матриц не совпадают");
        }
        double[][] result = new double[left.length][left[0].length];
        for (int i = 0; i < left.length; i++) {
            for (int j = 0; j < left[i].length; j++) {
                result[i][j] = left[i][j] - right[i][j];
            }
        }
        return result;
    }

    public static void printVector(double[] vector) {
        System.out.print("[");
        for (int i = 0; i < vector.length; i++) {
            System.out.printf("%10.5f", vector[i]);
            if (i < vector.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    public static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            printVector(row);
        }
    }
}
