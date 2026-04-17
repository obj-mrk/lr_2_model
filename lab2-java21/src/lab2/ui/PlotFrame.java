package lab2.ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/**
 * Главное окно визуализации.
 *
 * <p>В верхней части показываются гистограммы по каждой компоненте X1..X4,
 * в нижней части — попарные диаграммы рассеяния. Такой формат наглядно показывает:</p>
 * <ul>
 *     <li>одномерные распределения компонент;</li>
 *     <li>наличие или отсутствие корреляции между парами компонент.</li>
 * </ul>
 */
public class PlotFrame extends JFrame {

    public PlotFrame(double[][] sample, double[] mean, double[][] covariance) {
        setTitle("Лабораторная работа 2 — моделирование коррелированных случайных величин");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1400, 900);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new GridLayout(0, 2, 12, 12));

        int dimension = sample[0].length;

        for (int i = 0; i < dimension; i++) {
            content.add(new HistogramPanel(sample, i, 30, mean[i], covariance[i][i]));
        }

        for (int i = 0; i < dimension; i++) {
            for (int j = i + 1; j < dimension; j++) {
                content.add(new ScatterPlotPanel(sample, i, j, covariance[i][j]));
            }
        }

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
    }
}
