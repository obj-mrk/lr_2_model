Проект: Лабораторная работа 2 — моделирование коррелированных случайных величин

Структура проекта:
- src/lab2/app/Main.java                 — точка входа
- src/lab2/model/LabVariant.java         — исходные данные варианта
- src/lab2/math/MatrixUtils.java         — утилиты для матриц и векторов
- src/lab2/math/CholeskyDecomposition.java — разложение Холецкого
- src/lab2/generator/CorrelatedRandomVectorGenerator.java — генерация выборки
- src/lab2/stats/SampleStatistics.java   — выборочные оценки
- src/lab2/ui/PlotFrame.java             — окно визуализации
- src/lab2/ui/HistogramPanel.java        — гистограммы
- src/lab2/ui/ScatterPlotPanel.java      — диаграммы рассеяния
- src/lab2/ui/PlotColors.java            — оттенки для графиков

Компиляция из корня проекта:

Windows (cmd):
  javac -encoding UTF-8 -d out src\lab2\app\Main.java src\lab2\model\LabVariant.java src\lab2\math\MatrixUtils.java src\lab2\math\CholeskyDecomposition.java src\lab2\generator\CorrelatedRandomVectorGenerator.java src\lab2\stats\SampleStatistics.java src\lab2\ui\PlotColors.java src\lab2\ui\PlotFrame.java src\lab2\ui\HistogramPanel.java src\lab2\ui\ScatterPlotPanel.java
  java -cp out lab2.app.Main


