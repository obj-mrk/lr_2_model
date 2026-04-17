package lab2.generator;

import lab2.math.MatrixUtils;

import java.util.Random;

/**
 * Генератор коррелированных непрерывных случайных векторов.
 *
 * <p>Внутри используется стандартная схема:</p>
 * <ol>
 *     <li>Генерируется вектор U из независимых N(0,1).</li>
 *     <li>Выполняется линейное преобразование X = A * U + mX.</li>
 * </ol>
 *
 * <p>За счёт этого:</p>
 * <ul>
 *     <li>E[X] = mX</li>
 *     <li>Cov(X) = A * Cov(U) * A^T = A * I * A^T = A * A^T = KX</li>
 * </ul>
 */
public class CorrelatedRandomVectorGenerator {

    private final double[] meanVector;
    private final double[][] choleskyFactor;
    private final Random random;

    public CorrelatedRandomVectorGenerator(double[] meanVector, double[][] choleskyFactor) {
        this.meanVector = MatrixUtils.copyVector(meanVector);
        this.choleskyFactor = MatrixUtils.copyMatrix(choleskyFactor);
        this.random = new Random();
    }

    /**
     * Генерирует одну реализацию случайного вектора X.
     */
    public double[] generateVector() {
        double[] independentNormalVector = generateIndependentStandardNormalVector(meanVector.length);
        double[] correlatedCenteredVector = MatrixUtils.multiplyLowerTriangularByVector(choleskyFactor, independentNormalVector);
        return MatrixUtils.add(correlatedCenteredVector, meanVector);
    }

    /**
     * Генерирует выборку из size наблюдений.
     *
     * <p>Результат организован так: sample[row][column], где</p>
     * <ul>
     *     <li>row — номер наблюдения;</li>
     *     <li>column — номер компоненты случайного вектора.</li>
     * </ul>
     */
    public double[][] generateSample(int size) {
        double[][] sample = new double[size][meanVector.length];
        for (int i = 0; i < size; i++) {
            sample[i] = generateVector();
        }
        return sample;
    }

    /**
     * Генерация вектора независимых стандартных нормальных величин.
     *
     * <p>В Java метод Random#nextGaussian() возвращает величину с распределением N(0,1).</p>
     */
    public double[] generateIndependentStandardNormalVector(int dimension) {
        double[] vector = new double[dimension];
        for (int i = 0; i < dimension; i++) {
            vector[i] = random.nextGaussian();
        }
        return vector;
    }
}
