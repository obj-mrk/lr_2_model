package lab2.math;

/**
 * Разложение Холецкого симметричной положительно определённой матрицы.
 *
 * <p>Если KX — ковариационная матрица, то для неё ищется матрица A такая, что:</p>
 *
 * <pre>
 * KX = A * A^T
 * </pre>
 *
 * <p>Именно эта матрица A затем используется в формуле:</p>
 *
 * <pre>
 * X = A * U + mX
 * </pre>
 *
 * <p>где U — вектор независимых стандартных нормальных случайных величин.</p>
 */
public class CholeskyDecomposition {

    private CholeskyDecomposition() {
    }

    /**
     * Выполняет разложение Холецкого и возвращает нижнетреугольную матрицу A.
     *
     * @param matrix симметричная положительно определённая матрица
     * @return нижнетреугольная матрица A
     */
    public static double[][] decompose(double[][] matrix) {
        MatrixUtils.assertSymmetric(matrix, 1e-9);

        int n = matrix.length;
        double[][] lower = new double[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                double sum = 0.0;

                for (int k = 0; k < j; k++) {
                    sum += lower[i][k] * lower[j][k];
                }

                if (i == j) {
                    double diagonalValue = matrix[i][i] - sum;
                    if (diagonalValue <= 0.0) {
                        throw new IllegalArgumentException(
                                "Матрица не является положительно определённой, разложение Холецкого невозможно"
                        );
                    }
                    lower[i][j] = Math.sqrt(diagonalValue);
                } else {
                    lower[i][j] = (matrix[i][j] - sum) / lower[j][j];
                }
            }
        }

        return lower;
    }
}
