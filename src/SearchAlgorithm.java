/**
 * Функциональный интерфейс для алгоритмов поиска.
 * Используется для унификации тестирования различных алгоритмов.
 */
@FunctionalInterface
public interface SearchAlgorithm {
    /**
     * Выполняет поиск элемента в массиве.
     *
     * @param array массив для поиска
     * @param target искомый элемент
     * @return количество сравнений, потребовавшихся для поиска
     */
    int search(int[] array, int target);
}
