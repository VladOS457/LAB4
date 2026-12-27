package lab4;

/**
 * Способ передачи значения T в коллекцию P (Задание 3.4).
 */
@FunctionalInterface
public interface BiConsumer<P, T> {
    void accept(P collection, T value);
}
