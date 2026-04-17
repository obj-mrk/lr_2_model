package lab2.ui;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 * Панель гистограммы одной компоненты Xi.
 */
public class HistogramPanel extends JPanel {

    private final double[] values;
    private final int variableIndex;
    private final int bins;
    private final double theoreticalMean;
    private final double theoreticalVariance;

    public HistogramPanel(double[][] sample, int variableIndex, int bins, double theoreticalMean, double theoreticalVariance) {
        this.variableIndex = variableIndex;
        this.bins = bins;
        this.theoreticalMean = theoreticalMean;
        this.theoreticalVariance = theoreticalVariance;
        this.values = extractColumn(sample, variableIndex);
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
        g.drawString(String.format("Гистограмма X%d, m=%.2f, D=%.2f", variableIndex + 1, theoreticalMean, theoreticalVariance), 12, 22);

        double min = min(values);
        double max = max(values);
        if (max == min) {
            max = min + 1.0;
        }

        int[] counts = new int[bins];
        double binWidth = (max - min) / bins;
        for (double value : values) {
            int index = (int) ((value - min) / binWidth);
            if (index == bins) {
                index = bins - 1;
            }
            counts[index]++;
        }

        int maxCount = 1;
        for (int count : counts) {
            maxCount = Math.max(maxCount, count);
        }

        g.setColor(Color.DARK_GRAY);
        g.drawLine(left, height - bottom, width - right, height - bottom);
        g.drawLine(left, height - bottom, left, top);

        Color baseColor = PlotColors.colorForVariable(variableIndex);

        for (int i = 0; i < bins; i++) {
            int x = left + i * (width - left - right) / bins;
            int barWidth = Math.max(1, (width - left - right) / bins - 2);
            int barHeight = (int) ((double) counts[i] / maxCount * (height - top - bottom));
            int y = height - bottom - barHeight;

            g.setColor(baseColor.brighter());
            g.fillRect(x, y, barWidth, barHeight);
            g.setColor(baseColor.darker());
            g.drawRect(x, y, barWidth, barHeight);
        }

        g.setColor(Color.BLACK);
        g.setFont(g.getFont().deriveFont(11f));
        g.drawString(String.format("%.2f", min), left - 10, height - 20);
        g.drawString(String.format("%.2f", max), width - right - 28, height - 20);
        g.drawString(String.valueOf(maxCount), 15, top + 5);
        g.drawString("0", 25, height - bottom + 5);
    }

    @Override
    public java.awt.Dimension getPreferredSize() {
        return new java.awt.Dimension(640, 300);
    }

    private static double[] extractColumn(double[][] sample, int columnIndex) {
        double[] result = new double[sample.length];
        for (int i = 0; i < sample.length; i++) {
            result[i] = sample[i][columnIndex];
        }
        return result;
    }

    private static double min(double[] array) {
        double min = array[0];
        for (double value : array) {
            min = Math.min(min, value);
        }
        return min;
    }

    private static double max(double[] array) {
        double max = array[0];
        for (double value : array) {
            max = Math.max(max, value);
        }
        return max;
    }
}
