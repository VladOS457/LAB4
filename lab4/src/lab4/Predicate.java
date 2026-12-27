package lab4;

/**
 * Предикат-проверка T → boolean (Задание 3.2).
 */
@FunctionalInterface
public interface Predicate<T> {
    boolean test(T value);
}
