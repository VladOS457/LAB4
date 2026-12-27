package lab4;

/**
 * Способ создания результирующей коллекции (Задание 3.4).
 */
@FunctionalInterface
public interface Supplier<P> {
    P get();
}
