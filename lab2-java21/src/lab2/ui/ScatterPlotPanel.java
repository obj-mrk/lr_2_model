package lab2.ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Панель попарной диаграммы рассеяния Xi и Xj.
 *
 * <p>Если ковариация и корреляция выражены, облако точек будет вытянуто по наклонной оси.
 * Если зависимости почти нет, облако будет более "круглым" или беспорядочным.</p>
 */
public class ScatterPlotPanel extends JPanel {

    private final double[][] sample;
    private final int xIndex;
    private final int yIndex;
    private final double theoreticalCovariance;

    public ScatterPlotPanel(double[][] sample, int xIndex, int yIndex, double theoreticalCovariance) {
        this.sample = sample;
        this.xIndex = xIndex;
        this.yIndex = yIndex;
        this.theoreticalCovariance = theoreticalCovariance;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g = (Graphics2D) graphics;
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int left = 55;
        int right = 20;
        int top = 45;
        int bottom = 45;

        g.setColor(Color.BLACK);
        g.setFont(g.getFont().deriveFont(Font.BOLD, 14f));
        g.drawString(String.format("Scatter X%d vs X%d, cov=%.2f", xIndex + 1, yIndex + 1, theoreticalCovariance), 12, 22);

        double minX = min(sample, xIndex);
        double maxX = max(sample, xIndex);
        double minY = min(sample, yIndex);
        double maxY = max(sample, yIndex);

        if (maxX == minX) {
            maxX = minX + 1.0;
        }
        if (maxY == minY) {
            maxY = minY + 1.0;
        }

        g.setColor(Color.DARK_GRAY);
        g.drawLine(left, height - bottom, width - right, height - bottom);
        g.drawLine(left, height - bottom, left, top);

        g.setColor(PlotColors.translucentColorForPair(xIndex, yIndex));

        for (double[] point : sample) {
            int x = left + (int) ((point[xIndex] - minX) / (maxX - minX) * (width - left - right));
            int y = height - bottom - (int) ((point[yIndex] - minY) / (maxY - minY) * (height - top - bottom));
            g.fillOval(x - 2, y - 2, 4, 4);
        }

        g.setColor(Color.BLACK);
        g.setFont(g.getFont().deriveFont(11f));
        g.drawString(String.format("%.2f", minX), left - 10, height - 20);
        g.drawString(String.format("%.2f", maxX), width - right - 28, height - 20);
        g.drawString(String.format("%.2f", minY), 10, height - bottom + 5);
        g.drawString(String.format("%.2f", maxY), 10, top + 5);
    }

    @Override
    public java.awt.Dimension getPreferredSize() {
        return new java.awt.Dimension(640, 300);
    }

    private static double min(double[][] sample, int column) {
        double min = sample[0][column];
        for (double[] row : sample) {
            min = Math.min(min, row[column]);
        }
        return min;
    }

    private static double max(double[][] sample, int column) {
        double max = sample[0][column];
        for (double[] row : sample) {
            max = Math.max(max, row[column]);
        }
        return max;
    }
}
