package lab4;

/**
 * Способ сведения двух значений T в одно T (Задание 3.3).
 */
@FunctionalInterface
public interface Reducer<T> {
    T reduce(T a, T b);
}
