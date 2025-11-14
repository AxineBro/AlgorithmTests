import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 * Программа для сравнения эффективности алгоритмов поиска
 * путем подсчета среднего количества сравнений для каждого алгоритма.
 *
 * @author AxineIT
 * @version 1.0
 */
public class Main {

    /**
     * Реализация последовательного (линейного) поиска.
     * Поиск осуществляется путем последовательного перебора элементов массива.
     * Искомый элемент гарантировано присутствует в данном массиве
     *
     * @param array массив для поиска
     * @param target искомый элемент
     * @return количество сравнений, потребовавшихся для поиска
     * @timeComplexity O(n)
     * @spaceComplexity O(1)
     */
    private static int sequentialSearch(int[] array, int target){
        int numberComparisons = 0;

        for(int i = 0; i < array.length - 1; i++){
            numberComparisons++;
            if (array[i] == target) {
                printLog("Число сравнений для нахождения числа " +
                        target + " составило: " + numberComparisons);
                return numberComparisons;
            }
        }

        printLog("Число сравнений для нахождения числа " + target +
                " составило: " + numberComparisons);
        return numberComparisons;
    }

    /**
     * Реализация бинарного (двоичного) поиска.
     * Работает только на отсортированных массивах.
     *
     * @param a отсортированный массив для поиска
     * @param target искомый элемент
     * @return количество сравнений, потребовавшихся для поиска
     * @timeComplexity O(log n)
     * @spaceComplexity O(1)
     */
    private static int binarySearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        int counter = 0;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            int midVal = a[mid];

            counter++;
            if (midVal < target)
                low = mid + 1;
            else if (midVal > target)
                high = mid - 1;
            else {
                printLog("Число сравнений для нахождения числа " +
                        target + " составило: " + counter);
                return counter;
            }
        }
        printLog("Число сравнений для нахождения числа " + target +
                " составило: " + counter);
        return counter;
    }

    /**
     * Реализация интерполяционного поиска.
     * Улучшенная версия бинарного поиска для равномерно распределенных данных.
     *
     * @param a отсортированный массив для поиска
     * @param target искомый элемент
     * @return количество сравнений, потребовавшихся для поиска
     * @timeComplexity O(log log n) в лучшем случае, O(n) в худшем
     * @spaceComplexity O(1)
     */
    private static int interpolationSearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        int counter = 0;

        while (low <= high && target >= a[low] && target <= a[high]) {
            if (a[high] == a[low]) {
                break;
            }

            int mid = low + ((target - a[low]) * (high - low)) / (a[high]
                    - a[low]);

            if (mid < low || mid > high) {
                break;
            }

            int midVal = a[mid];

            counter++;
            if (midVal < target)
                low = mid + 1;
            else if (midVal > target)
                high = mid - 1;
            else
                printLog("Число сравнений для нахождения числа " + target +
                        " составило: " + counter);
            return counter;
        }
        printLog("Число сравнений для нахождения числа " + target +
                " составило: " + counter);

        if (low <= high) {
            counter++;
            if (a[low] == target) {
                printLog("Число сравнений для нахождения числа " + target +
                        " составило: " + counter);
                return counter;
            }
        }

        return counter;
    }

    /**
     * Универсальный метод для тестирования алгоритмов поиска.
     * Вычисляет среднее количество сравнений для всех элементов массива.
     *
     * @param array массив для тестирования
     * @param algorithm реализация алгоритма поиска
     * @param algorithmName название алгоритма для вывода
     * @param needSorting требуется ли предварительная сортировка массива
     */
    private static void testSearchAlgorithm(int[] array,
                                            SearchAlgorithm algorithm,
                                            String algorithmName,
                                            Boolean needSorting) {
        printHead(algorithmName);

        double sum = 0;
        int[] searchArray = array.clone();

        if (needSorting) {
            Arrays.sort(searchArray);
        }

        for (int i = 0; i < array.length; i++) {
            int comparisons = algorithm.search(searchArray, i + 1);
            sum += comparisons;
            printLog("Число сравнений для нахождения числа " + (i + 1) +
                    " составило: " + comparisons);
        }

        double average = sum / array.length;
        printResult("Среднее число сравнений для " + algorithmName.toLowerCase() +
                " составило: " + average);
    }

    /**
     * Запускает тестирование всех алгоритмов поиска на заданном массиве.
     *
     * @param array массив для тестирования
     */
    private static  void testingSearch(int[] array){
        testSearchAlgorithm(array, Main::sequentialSearch, "Последовательный поиск", false);
        testSearchAlgorithm(array, Main::binarySearch, "Бинарный поиск", true);
        testSearchAlgorithm(array, Main::interpolationSearch, "Интерполяционный поиск", true);
    }

    /**
     * Реализация алгоритма сортировки вставками (Insertion Sort).
     * Алгоритм последовательно берет каждый элемент и вставляет его
     * в правильную позицию в уже отсортированной части массива.
     *
     * @param array массив для сортировки
     * @return количество произведенных сравнений
     * @timeComplexity O(n²) в худшем и среднем случае, O(n) в лучшем случае
     * (уже отсортированный массив)
     * @spaceComplexity O(1) (in-place сортировка)
     * @stableSort да (сохраняет порядок равных элементов)
     */
    private static int insertionSort(int[] array) {
        int comparisons = 0;


        for (int i = 1; i < array.length; i++) {
            int currentElement = array[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (array[j] > currentElement) {
                    array[j + 1] = array[j];
                    j--;
                } else {
                    break;
                }
            }

            array[j + 1] = currentElement;

            printLog("После итерации " + i + ": " + Arrays.toString(array) +
                    " (сравнений: " + comparisons + ")");
        }

        printLog("После всех итераций: " + Arrays.toString(array));
        return comparisons;
    }

    /**
     * Реализация алгоритма шейкерной сортировки (Shaker Sort/Cocktail Sort).
     * Улучшенная версия пузырьковой сортировки, которая проходит по массиву
     * в обоих направлениях - слева направо и справа налево.
     *
     * @param array массив для сортировки
     * @return количество произведенных сравнений
     * @timeComplexity O(n²) в худшем и среднем случае, O(n) в лучшем случае
     * (уже отсортированный массив)
     * @spaceComplexity O(1) (in-place сортировка)
     * @stableSort да (сохраняет порядок равных элементов)
     */
    private static int shakerSort(int[] array) {
        int comparisons = 0;
        int left = 0;
        int right = array.length - 1;
        int iteration = 0;

        while (left < right) {
            iteration++;

            for (int i = left; i < right; i++) {
                comparisons++;
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                }
            }
            right--;

            for (int i = right; i > left; i--) {
                comparisons++;
                if (array[i] < array[i - 1]) {
                    int temp = array[i];
                    array[i] = array[i - 1];
                    array[i - 1] = temp;
                }
            }
            left++;

            printLog("После итерации " + iteration + " (границы [" + left +
                    "-" + right + "]): " + Arrays.toString(array) +
                    " (сравнений: " + comparisons + ")");
        }

        return comparisons;
    }

    /**
     * Реализация алгоритма сортировки Шелла с последовательностью 2h+1 (1, 3, 7, 15, 31, ...).
     * Алгоритм использует убывающие приращения для частичной сортировки подмассивов.
     *
     * @param array массив для сортировки
     * @return количество произведенных сравнений
     * @timeComplexity O(n^(3/2)) в худшем случае, зависит от выбора последовательности
     * @spaceComplexity O(1) (in-place сортировка)
     * @stableSort нет (не сохраняет порядок равных элементов)
     */
    private static int shellSort1(int[] array) {
        int comparisons = 0;
        int n = array.length;
        if (n <= 1) return 0;

        printLog("Начало сортировки Шелла (последовательность 2h+1)");

        double log2 = Math.log(n) / Math.log(2);
        int floor_log = (int) Math.floor(log2);
        int max_s = floor_log - 1;
        if (max_s < 0) max_s = 0;

        int h = 1;
        for (int i = 0; i <= max_s; i++) {
            if (i > 0) h = 2 * h + 1;
            if (h >= n) {
                h = (h - 1) / 2;
                break;
            }
        }

        printLog("Максимальное h: " + h);

        while (h >= 1) {
            printLog("Текущий шаг h: " + h);

            for (int i = h; i < n; i++) {
                int temp = array[i];
                int j = i;

                while (j >= h) {
                    comparisons++;
                    if (array[j - h] > temp) {
                        array[j] = array[j - h];
                        j -= h;
                    } else {
                        break;
                    }
                }
                array[j] = temp;
            }

            printLog("После шага h=" + h + ": " + Arrays.toString(array) +
                    " (сравнений: " + comparisons + ")");

            h = (h - 1) / 2;
        }

        return comparisons;
    }

    /**
     * Реализация алгоритма сортировки Шелла с последовательностью 3h+1 (1, 4, 13, 40, 121, ...).
     * Использует последовательность Кнута для лучшей производительности.
     *
     * @param array массив для сортировки
     * @return количество произведенных сравнений
     * @timeComplexity O(n^(3/2)) в худшем случае
     * @spaceComplexity O(1) (in-place сортировка)
     * @stableSort нет (не сохраняет порядок равных элементов)
     */
    private static int shellSort2(int[] array) {
        int comparisons = 0;
        int n = array.length;
        if (n <= 1) return 0;

        printLog("Начало сортировки Шелла (последовательность 3h+1)");

        double log3 = Math.log(2 * n + 1) / Math.log(3);
        int floor_log = (int) Math.floor(log3);
        int max_s = floor_log - 1;
        if (max_s < 0) max_s = 0;

        int h = 1;
        for (int i = 0; i <= max_s; i++) {
            if (i > 0) h = 3 * h + 1;
            if (h >= n) {
                h = (h - 1) / 3;
                break;
            }
        }

        printLog("Максимальное h: " + h);

        while (h >= 1) {
            printLog("Текущий шаг h: " + h);

            for (int i = h; i < n; i++) {
                int temp = array[i];
                int j = i;

                while (j >= h) {
                    comparisons++;
                    if (array[j - h] > temp) {
                        array[j] = array[j - h];
                        j -= h;
                    } else {
                        break;
                    }
                }
                array[j] = temp;
            }

            printLog("После шага h=" + h + ": " + Arrays.toString(array) +
                    " (сравнений: " + comparisons + ")");

            h = (h - 1) / 3;
        }

        return comparisons;
    }

    /**
     * Универсальный метод для тестирования алгоритмов сортировки.
     * Вычисляет количество сравнений для сортировки массива.
     *
     * @param array массив для тестирования
     * @param algorithm реализация алгоритма сортировки
     * @param algorithmName название алгоритма для вывода
     */
    private static void testSortAlgorithm(int[] array,
                                          SortAlgorithm algorithm,
                                          String algorithmName) {
        printHead(algorithmName);

        int[] testArray = array.clone();
        printLog("Исходный массив: " + Arrays.toString(testArray));

        int comparisons = algorithm.sort(testArray);

        printResult("Отсортированный массив: " + Arrays.toString(testArray));
        printResult("Количество сравнений: " + comparisons);
    }

    /**
     * Запускает тестирование всех алгоритмов сортировки данного массива.
     *
     * @param array массив для тестирования
     */
    private static  void testingSort(int[] array){
        testSortAlgorithm(array, Main::insertionSort, "Сортировка вставками");
        testSortAlgorithm(array, Main::shakerSort, "Шейкерная сортировка");
        testSortAlgorithm(array, Main::shellSort1, "Сортировка Шелла (2h+1)");
        testSortAlgorithm(array, Main::shellSort2, "Сортировка Шелла (3h+1)");
    }

    /**
     * Реализация быстрой сортировки (Quick Sort, Lomuto partition scheme).
     * Pivot - последний элемент. Подсчёт сравнений в partition.
     *
     * @param array массив для сортировки
     * @return количество произведенных сравнений
     * @timeComplexity O(n log n) среднее, O(n²) в худшем
     * @spaceComplexity O(log n) (рекурсия)
     * @stableSort нет
     */
    private static int quickSort(int[] array) {
        return quickSortHelper(array, 0, array.length - 1, 0);
    }

    private static int quickSortHelper(int[] array, int low, int high, int comparisons) {
        if (low >= high) return comparisons;

        int[] result = partition(array, low, high, comparisons);
        int pivotIndex = result[0];
        comparisons = result[1];

        printLog("После partition (low=" + low + ", high=" + high +
                ", pivot=" + array[pivotIndex] + "): " +
                Arrays.toString(array) + " (сравнений: " + comparisons + ")");

        comparisons = quickSortHelper(array, low, pivotIndex - 1, comparisons);
        comparisons = quickSortHelper(array, pivotIndex + 1, high, comparisons);

        return comparisons;
    }

    private static int[] partition(int[] array, int low, int high, int comparisons) {
        int pivot = array[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            comparisons++;
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;

        return new int[]{i + 1, comparisons};
    }

    /**
     * Генератор всех перестановок массива (рекурсивно).
     *
     * @param array базовый массив (1..N)
     * @param start начало текущей перестановки
     * @param result список для хранения всех перестановок
     */
    private static void generatePermutations(int[] array, int start, List<int[]> result) {
        if (start == array.length) {
            result.add(array.clone());
            return;
        }

        for (int i = start; i < array.length; i++) {
            int temp = array[start];
            array[start] = array[i];
            array[i] = temp;

            generatePermutations(array, start + 1, result);

            temp = array[start];
            array[start] = array[i];
            array[i] = temp;
        }
    }

    /**
     * Анализ худшего случая для быстрой сортировки: находит перестановки 1..N, на которых требуется максимальное число сравнений.
     *
     * @param n размер массива
     */
    private static void testQuickSortWorstCases(int n) {
        printHead("Быстрая сортировка (поиск worst-case массивов)");

        int[] base = new int[n];
        for (int i = 0; i < n; i++) {
            base[i] = i + 1;
        }

        List<int[]> perms = new ArrayList<>();
        generatePermutations(base, 0, perms);

        int maxComparisons = 0;
        List<int[]> worstArrays = new ArrayList<>();

        for (int[] perm : perms) {
            int[] copy = perm.clone();
            int comp = quickSort(copy);
            if (comp > maxComparisons) {
                maxComparisons = comp;
                worstArrays.clear();
                worstArrays.add(perm);
            } else if (comp == maxComparisons) {
                worstArrays.add(perm);
            }
        }

        printResult("Максимальное число сравнений: " + maxComparisons);
        printResult("Массивы, вызывающие это (worst-case):");
        for (int[] arr : worstArrays) {
            printLog(Arrays.toString(arr));
        }
    }

    /**
     * Выводит заголовок раздела.
     *
     * @param msg текст заголовка
     */
    private static void printHead(String msg) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("=== " + msg + " ===");
        System.out.println("=".repeat(50));
    }

    /**
     * Выводит лог-сообщение.
     *
     * @param msg текст сообщения
     */
    private static void printLog(String msg) {
        System.out.println(msg);
    }

    /**
     * Выводит итоговый результат.
     *
     * @param msg текст результата
     */
    private static void printResult(String msg) {
        System.out.println("\n>>> " + msg + " <<<");
    }

    /**
     * Главный метод программы.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите N:");
        int n = sc.nextInt();
        int[] array = new int[n];
        System.out.println("Введите " + n + " чисел:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        testingSearch(array);
        testingSort(array);
        testQuickSortWorstCases(n);
    }
}