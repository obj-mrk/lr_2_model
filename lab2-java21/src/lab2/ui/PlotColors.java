package lab2.ui;

import java.awt.Color;

/**
 * Палитра для визуализации.
 *
 * <p>Пользователь справедливо заметил, что графики лучше различать по оттенкам.
 * Здесь каждому Xi сопоставлен свой цвет. Для диаграмм рассеяния дополнительно
 * используется полупрозрачность, чтобы плотные области были визуально заметны.</p>
 */
public class PlotColors {

    private static final Color[] BASE_COLORS = {
            new Color(52, 101, 164),
            new Color(78, 154, 6),
            new Color(204, 0, 0),
            new Color(117, 80, 123)
    };

    private PlotColors() {
    }

    public static Color colorForVariable(int index) {
        return BASE_COLORS[index % BASE_COLORS.length];
    }

    public static Color translucentColorForPair(int firstIndex, int secondIndex) {
        Color first = colorForVariable(firstIndex);
        Color second = colorForVariable(secondIndex);
        int red = (first.getRed() + second.getRed()) / 2;
        int green = (first.getGreen() + second.getGreen()) / 2;
        int blue = (first.getBlue() + second.getBlue()) / 2;
        return new Color(red, green, blue, 70);
    }
}
