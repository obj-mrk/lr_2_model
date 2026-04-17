package lab2.app;

import lab2.generator.CorrelatedRandomVectorGenerator;
import lab2.math.CholeskyDecomposition;
import lab2.math.MatrixUtils;
import lab2.model.LabVariant;
import lab2.stats.SampleStatistics;
import lab2.ui.PlotFrame;

import javax.swing.SwingUtilities;
import java.util.Locale;

public class Main {

    private static final int SAMPLE_SIZE = 10_000;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        LabVariant variant = LabVariant.defaultVariant();
        variant.validate();

        double[][] choleskyFactor = CholeskyDecomposition.decompose(variant.covarianceMatrix());

        CorrelatedRandomVectorGenerator generator = new CorrelatedRandomVectorGenerator(
                variant.meanVector(),
                choleskyFactor
        );

        double[][] sample = generator.generateSample(SAMPLE_SIZE);

        double[] sampleMean = SampleStatistics.mean(sample);
        double[][] sampleCovariance = SampleStatistics.covariance(sample, sampleMean);

        printHeader("Исходные данные лабораторной работы");
        System.out.println("Размерность n = " + variant.dimension());
        System.out.println("Размер выборки N = " + SAMPLE_SIZE);
        System.out.println("Вектор математических ожиданий mX:");
        MatrixUtils.printVector(variant.meanVector());
        System.out.println("Теоретическая ковариационная матрица KX:");
        MatrixUtils.printMatrix(variant.covarianceMatrix());

        printHeader("Матрица A (разложение Холецкого)");
        MatrixUtils.printMatrix(choleskyFactor);

        printHeader("Выборочные оценки");
        System.out.println("Выборочный вектор средних:");
        MatrixUtils.printVector(sampleMean);
        System.out.println("Выборочная ковариационная матрица:");
        MatrixUtils.printMatrix(sampleCovariance);

        printHeader("Погрешности относительно теории");
        System.out.println("Разность выборочных и теоретических средних:");
        MatrixUtils.printVector(MatrixUtils.subtract(sampleMean, variant.meanVector()));
        System.out.println("Разность выборочной и теоретической ковариационной матриц:");
        MatrixUtils.printMatrix(MatrixUtils.subtract(sampleCovariance, variant.covarianceMatrix()));

        SwingUtilities.invokeLater(() -> {
            PlotFrame frame = new PlotFrame(sample, variant.meanVector(), variant.covarianceMatrix());
            frame.setVisible(true);
        });
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("=".repeat(90));
        System.out.println(title);
        System.out.println("=".repeat(90));
    }
}
