package lab2.model;

import lab2.math.MatrixUtils;

/**
 * Класс хранит вариант лабораторной работы.
 *
 * <p>Здесь сосредоточены все исходные данные постановки:
 * размерность, вектор математических ожиданий и ковариационная матрица.</p>
 */
public class LabVariant {

    private final int dimension;
    private final double[] meanVector;
    private final double[][] covarianceMatrix;

    public LabVariant(int dimension, double[] meanVector, double[][] covarianceMatrix) {
        this.dimension = dimension;
        this.meanVector = MatrixUtils.copyVector(meanVector);
        this.covarianceMatrix = MatrixUtils.copyMatrix(covarianceMatrix);
    }

    /**
     * Возвращает вариант из задания пользователя.
     */
    public static LabVariant defaultVariant() {
        int n = 4;
        double[] mean = {1.0, 0.0, 1.0, 0.0};
        double[][] covariance = {
                {4.0, 1.0, 2.0, 0.0},
                {1.0, 9.0, 3.0, 0.0},
                {2.0, 3.0, 16.0, 0.0},
                {0.0, 0.0, 0.0, 9.0}
        };
        return new LabVariant(n, mean, covariance);
    }

    /**
     * Проверяет согласованность входных данных.
     *
     * <p>Для ковариационной матрицы важно как минимум:
     * <ul>
     *     <li>совпадение размерностей;</li>
     *     <li>симметричность;</li>
     *     <li>положительность диагональных элементов.</li>
     * </ul>
     * Полная положительная определённость дополнительно проверится на этапе
     * разложения Холецкого.</p>
     */
    public void validate() {
        if (meanVector.length != dimension) {
            throw new IllegalArgumentException("Размер вектора средних не совпадает с n");
        }
        if (covarianceMatrix.length != dimension) {
            throw new IllegalArgumentException("Количество строк матрицы KX не совпадает с n");
        }
        for (int i = 0; i < dimension; i++) {
            if (covarianceMatrix[i].length != dimension) {
                throw new IllegalArgumentException("Матрица KX должна быть квадратной");
            }
            if (covarianceMatrix[i][i] <= 0.0) {
                throw new IllegalArgumentException("На диагонали ковариационной матрицы должны быть положительные дисперсии");
            }
        }
        MatrixUtils.assertSymmetric(covarianceMatrix, 1e-9);
    }

    public int dimension() {
        return dimension;
    }

    public double[] meanVector() {
        return MatrixUtils.copyVector(meanVector);
    }

    public double[][] covarianceMatrix() {
        return MatrixUtils.copyMatrix(covarianceMatrix);
    }
}
