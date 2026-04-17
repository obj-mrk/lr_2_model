package lab2.stats;

/**
 * Выборочные статистики для сгенерированных данных.
 */
public class SampleStatistics {

    private SampleStatistics() {
    }

    /**
     * Вычисляет выборочные средние по каждой компоненте.
     */
    public static double[] mean(double[][] sample) {
        int observations = sample.length;
        int dimension = sample[0].length;
        double[] mean = new double[dimension];

        for (double[] vector : sample) {
            for (int j = 0; j < dimension; j++) {
                mean[j] += vector[j];
            }
        }

        for (int j = 0; j < dimension; j++) {
            mean[j] /= observations;
        }

        return mean;
    }

    /**
     * Вычисляет выборочную ковариационную матрицу.
     *
     * <p>Используется классическая несмещённая оценка с делением на (N - 1).</p>
     */
    public static double[][] covariance(double[][] sample, double[] mean) {
        int observations = sample.length;
        int dimension = sample[0].length;
        double[][] covariance = new double[dimension][dimension];

        for (double[] vector : sample) {
            for (int i = 0; i < dimension; i++) {
                for (int j = 0; j < dimension; j++) {
                    covariance[i][j] += (vector[i] - mean[i]) * (vector[j] - mean[j]);
                }
            }
        }

        for (int i = 0; i < dimension; i++) {
            for (int j = 0; j < dimension; j++) {
                covariance[i][j] /= (observations - 1);
            }
        }

        return covariance;
    }
}
