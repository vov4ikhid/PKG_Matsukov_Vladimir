# ЛР №4. Базовые растровые алгоритмы (JavaFX)

Мацуков Владимир, 11 группа.

## Запуск в IntelliJ IDEA
1. Открыть папку lab4 (или pom.xml как проект).
2. Установить Project SDK 21 (JDK 17 также подходит). Дождаться загрузки Maven-зависимостей.
3. В окне Maven выбрать Plugins → javafx → javafx:run (или выполнить `mvn javafx:run` при установленном Maven).
4. Выбрать алгоритм, ввести координаты, нажать «Построить». Для окружности задаются центр X₀,Y₀ и R. Масштаб меняется ползунком.
5. Вкладка «Производительность» запускает измерения на 10 000, 50 000, 100 000 и 200 000 примитивов и строит графики.

## Структура
- RasterEngine — шесть чистых статических алгоритмов.
- IRasterTarget — интерфейс записи пикселя.
- VirtualGrid — двумерный массив интенсивностей 257×257.
- GridPainter — отображение массива, осей, координат и масштаба.
- Main — интерфейс JavaFX.
- Benchmark — воспроизводимые измерения с фиксированным seed, прогревом и медианой.
- RasterChecks — автономные проверки (main), не требуют JavaFX.

## Проверка без JavaFX
Из папки проекта (JDK 17+):
```
javac -d out src/main/java/lab/IRasterTarget.java src/main/java/lab/RasterEngine.java src/main/java/lab/VirtualGrid.java src/main/java/lab/Benchmark.java src/test/java/lab/RasterChecks.java
java -cp out lab.RasterChecks
java -cp out lab.Benchmark
```

JavaFX 21 не поддерживает Windows XP. Проект предназначен для современных ОС; GUI в среде подготовки не запускался из-за отсутствия JavaFX/Maven. Исходники вычислительной части проверены JDK 21. EXE и публичный веб-сайт не предоставляются.
