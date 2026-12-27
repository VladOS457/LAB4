package lab4;

import java.util.ArrayList;
import java.util.List;

/**
 * Обобщённые методы заданий 2 и 3.
 */
public final class GenericMethods {

    private GenericMethods() {
    }

    /**
     * Задание 2.2 — максимум из набора коробок с числами.
     * Коробки могут быть параметризованы любыми Number.
     */
    @SafeVarargs
    public static double maxFromBoxes(Box<? extends Number>... boxes) {
        if (boxes == null || boxes.length == 0) {
            throw new IllegalArgumentException("Нужна хотя бы одна коробка");
        }
        Double max = null;
        for (Box<? extends Number> box : boxes) {
            if (box == null || box.isEmpty()) continue;
            double v = box.peek().doubleValue();
            if (max == null || v > max) {
                max = v;
            }
        }
        if (max == null) {
            throw new IllegalStateException("Все коробки пусты");
        }
        return max;
    }

    /**
     * Задание 3.1 — применить функцию к каждому элементу списка.
     * T и P могут совпадать или различаться.
     */
    public static <T, P> List<P> map(List<T> list, Function<T, P> function) {
        List<P> result = new ArrayList<>();
        if (list == null) return result;
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    /**
     * Задание 3.2 — фильтр: оставить только элементы, прошедшие test.
     */
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        if (list == null) return result;
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    /**
     * Задание 3.3 — сокращение (reduce) списка к одному значению типа T.
     * Если список пуст — возвращает identity (гарантия не null / не ошибка).
     */
    public static <T> T reduce(List<T> list, T identity, Reducer<T> reducer) {
        T result = identity;
        if (list == null) return result;
        for (T item : list) {
            result = reducer.reduce(result, item);
        }
        return result;
    }

    /**
     * Задание 3.3 (вариант без identity) — для непустого списка.
     * Для пустого списка использует identity, если передан, иначе бросает исключение
     * только если identity == null и список пуст — но по условию метод не должен
     * возвращать null и не выбрасывать ошибок при пустом списке → всегда передаём identity.
     */
    public static <T> T reduce(List<T> list, Reducer<T> reducer, T identity) {
        return reduce(list, identity, reducer);
    }

    /**
     * Задание 3.4 — коллекционирование.
     * 1) список исходных значений
     * 2) способ создания результирующей коллекции (Supplier)
     * 3) способ передачи значения в коллекцию (BiConsumer)
     */
    public static <T, P> P collect(List<T> list, Supplier<P> supplier, BiConsumer<P, T> consumer) {
        P collection = supplier.get();
        if (list == null) return collection;
        for (T item : list) {
            consumer.accept(collection, item);
        }
        return collection;
    }
}
