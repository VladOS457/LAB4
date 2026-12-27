package lab4;

/**
 * Функция преобразования T → P (Задание 3.1).
 */
@FunctionalInterface
public interface Function<T, P> {
    P apply(T value);
}
