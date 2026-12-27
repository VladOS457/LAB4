package lab4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

/**
 * Точка входа. Дружественный интерфейс, ввод с клавиатуры, проверка.
 * Вариант 8: задания 1.1, 1.3, 2.2, 3.1–3.4.
 */
public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("  Лабораторная работа №4 — Вариант 8");
        System.out.println("  Сотников Владислав БАС-1-22");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт: ", 0, 7);
            System.out.println();
            switch (choice) {
                case 1 -> demoBox();
                case 2 -> demoComparable();
                case 3 -> demoMaxFromBoxes();
                case 4 -> demoMap();
                case 5 -> demoFilter();
                case 6 -> demoReduce();
                case 7 -> demoCollect();
                case 0 -> {
                    running = false;
                    System.out.println("Выход.");
                }
                default -> System.out.println("Неизвестный пункт.");
            }
            if (running) {
                System.out.println("\nНажмите Enter...");
                sc.nextLine();
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("──────────── МЕНЮ ────────────");
        System.out.println("1. Коробка (задание 1.1)");
        System.out.println("2. Сравнимое / Student (задание 1.3)");
        System.out.println("3. Максимум из коробок (задание 2.2)");
        System.out.println("4. Функция / map (задание 3.1)");
        System.out.println("5. Фильтр (задание 3.2)");
        System.out.println("6. Сокращение / reduce (задание 3.3)");
        System.out.println("7. Коллекционирование (задание 3.4)");
        System.out.println("0. Выход");
        System.out.println("──────────────────────────────");
    }

    private static void demoBox() {
        System.out.println("Обобщённая коробка (задание 1.1)");

        // Коробка для целых чисел (тип задан при создании)
        Box<Integer> box = new Box<>();
        System.out.println("1) Создана пустая коробка: " + box);
        System.out.println("   isFull()  = " + box.isFull());   // проверка заполненности
        System.out.println("   isEmpty() = " + box.isEmpty());

        // Разместить число (в условии пример — 3, вводим с клавиатуры)
        int value = readInt("2) Введите целое число для коробки (например 3): ");
        box.put(value);
        System.out.println("   После put: " + box);
        System.out.println("   isFull() = " + box.isFull());

        // Передать коробку в метод, извлечь, вывести
        System.out.println("3) Передаём коробку в метод extractAndPrint...");
        extractAndPrint(box);

        // После извлечения ссылка обнулена
        System.out.println("4) После извлечения: " + box);
        System.out.println("   isEmpty() = " + box.isEmpty());
        System.out.println("   peek()    = " + box.peek());  // null

        // Попытка положить в непустую коробку → исключение
        int v2 = readInt("5) Снова положите число в коробку: ");
        box.put(v2);
        System.out.println("   Коробка: " + box);

        int v3 = readInt("6) Попытка положить ещё одно число (должна быть ошибка): ");
        try {
            box.put(v3);
            System.out.println("   Ошибка: исключение не выброшено!");
        } catch (IllegalStateException e) {
            System.out.println("   Исключение: " + e.getMessage());
        }
        System.out.println("   Содержимое не изменилось: " + box);
    }

    /** Метод из условия: принимает коробку, извлекает значение, печатает */
    private static void extractAndPrint(Box<Integer> box) {
        Integer value = box.take();  // забрать + обнулить ссылку
        System.out.println("   Извлечено из коробки: " + value);
    }

    // 1.3 Сравнимое
    private static void demoComparable() {
        System.out.println("Сравнимое (Comparable<Student>)");
        String name1 = readNonEmpty("Имя первого студента: ");
        int grade1 = readInt("Оценка первого: ");
        int age1 = readInt("Возраст первого: ");
        Student s1 = new Student(name1, grade1, age1);

        String name2 = readNonEmpty("Имя второго студента: ");
        int grade2 = readInt("Оценка второго: ");
        int age2 = readInt("Возраст второго: ");
        Student s2 = new Student(name2, grade2, age2);

        System.out.println("Студент 1: " + s1);
        System.out.println("Студент 2: " + s2);
        int cmp = s1.compare(s2);
        if (cmp > 0) {
            System.out.println(s1.getName() + " больше (оценка выше)");
        } else if (cmp < 0) {
            System.out.println(s1.getName() + " меньше (оценка ниже)");
        } else {
            System.out.println("Оценки равны");
        }
        System.out.println("compare() вернул: " + cmp);
    }

    // 2.2 Максимум из коробок
    private static void demoMaxFromBoxes() {
        System.out.println("Максимум из коробок с числами");
        Box<Integer> b1 = new Box<>();
        Box<Double> b2 = new Box<>();
        Box<Float> b3 = new Box<>();

        b1.put(readInt("Целое для коробки 1 (Integer): "));
        System.out.print("Вещественное для коробки 2 (Double): ");
        b2.put(readDouble());
        System.out.print("Вещественное для коробки 3 (Float): ");
        b3.put((float) readDouble());

        System.out.println(b1);
        System.out.println(b2);
        System.out.println(b3);

        double max = GenericMethods.maxFromBoxes(b1, b2, b3);
        System.out.println("Максимум (double): " + max);
    }

    // 3.1 map / Function
    private static void demoMap() {
        System.out.println("Функция (map)");

        // 1. строки → длины
        System.out.println("1. Строки → длины:");
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        System.out.println("Исходный: " + strings);
        List<Integer> lengths = GenericMethods.map(strings, s -> s.length());
        System.out.println("Длины: " + lengths);

        // 2. числа → модули
        System.out.println("\n2. Числа → абсолютные значения:");
        List<Integer> nums = new ArrayList<>();
        System.out.println("Введите 3 целых числа:");
        for (int i = 0; i < 3; i++) {
            nums.add(readInt("  Число " + (i + 1) + ": "));
        }
        System.out.println("Исходный: " + nums);
        List<Integer> abs = GenericMethods.map(nums, n -> Math.abs(n));
        System.out.println("Модули: " + abs);

        // 3. массивы → максимумы
        System.out.println("\n3. Массивы → максимумы:");
        List<int[]> arrays = readIntArrays(3, 2, 5);
        printArrays(arrays);
        List<Integer> maxes = GenericMethods.map(arrays, arr -> {
            int m = arr[0];
            for (int x : arr) if (x > m) m = x;
            return m;
        });
        System.out.println("Максимумы: " + maxes);
    }

    // 3.2 filter
    private static void demoFilter() {
        System.out.println("Фильтр");

        // 1. строки длиной >= 3
        System.out.println("1. Строки длиной >= 3:");
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        System.out.println("Исходный: " + strings);
        List<String> filtered = GenericMethods.filter(strings, s -> s.length() >= 3);
        System.out.println("Результат: " + filtered);

        // 2. только положительные
        System.out.println("\n2. Убрать положительные (оставить <= 0):");
        List<Integer> nums = new ArrayList<>();
        System.out.println("Введите 5 целых чисел:");
        for (int i = 0; i < 5; i++) {
            nums.add(readInt("  Число " + (i + 1) + ": "));
        }
        System.out.println("Исходный: " + nums);
        List<Integer> nonPos = GenericMethods.filter(nums, n -> n <= 0);
        System.out.println("Без положительных: " + nonPos);

        // 3. массивы без положительных элементов
        System.out.println("\n3. Массивы без положительных элементов:");
        List<int[]> arrays = readIntArrays(4, 2, 4);
        printArrays(arrays);
        List<int[]> noPos = GenericMethods.filter(arrays, arr -> {
            for (int x : arr) if (x > 0) return false;
            return true;
        });
        System.out.println("Подходящие массивы:");
        if (noPos.isEmpty()) {
            System.out.println("  (нет)");
        } else {
            printArrays(noPos);
        }
    }

    // 3.3 reduce
    private static void demoReduce() {
        System.out.println("Сокращение (reduce)");

        // 1. строки → одна большая строка
        System.out.println("1. Строки → склейка:");
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        System.out.println("Исходный: " + strings);
        String joined = GenericMethods.reduce(strings, "", (a, b) -> a + b);
        System.out.println("Результат: \"" + joined + "\"");

        // 2. сумма чисел
        System.out.println("\n2. Сумма чисел:");
        List<Integer> nums = new ArrayList<>();
        System.out.println("Введите 3 целых числа:");
        for (int i = 0; i < 3; i++) {
            nums.add(readInt("  Число " + (i + 1) + ": "));
        }
        System.out.println("Исходный: " + nums);
        Integer sum = GenericMethods.reduce(nums, 0, (a, b) -> a + b);
        System.out.println("Сумма: " + sum);

        // 3. список списков → общее количество элементов
        System.out.println("\n3. Список списков → общее число элементов:");
        List<List<Integer>> lists = new ArrayList<>();
        int nLists = readInt("Сколько внутренних списков? (1–4): ", 1, 4);
        for (int i = 0; i < nLists; i++) {
            int size = readInt("  Размер списка " + (i + 1) + ": ", 0, 10);
            List<Integer> inner = new ArrayList<>();
            for (int j = 0; j < size; j++) {
                inner.add(readInt("    Элемент " + (j + 1) + ": "));
            }
            lists.add(inner);
        }
        System.out.println("Исходный: " + lists);

        // способ 1: reduce по размерам
        Integer total = GenericMethods.reduce(
                GenericMethods.map(lists, List::size),
                0,
                (a, b) -> a + b
        );
        System.out.println("Общее количество элементов: " + total);

        // пустой список — не null и не ошибка
        System.out.println("\nПустой список строк + identity \"\":");
        String emptyJoin = GenericMethods.reduce(new ArrayList<String>(), "", (a, b) -> a + b);
        System.out.println("Результат: \"" + emptyJoin + "\" (не null)");
    }

    // 3.4 collect
    private static void demoCollect() {
        System.out.println("Коллекционирование");

        // 1. числа → два подсписка: положительные и отрицательные
        System.out.println("1. Числа → положительные / отрицательные:");
        List<Integer> nums = new ArrayList<>();
        System.out.println("Введите 5 целых чисел:");
        for (int i = 0; i < 5; i++) {
            nums.add(readInt("  Число " + (i + 1) + ": "));
        }
        System.out.println("Исходный: " + nums);

        // P = List<List<Integer>> : [0] — положительные, [1] — отрицательные (0 можно в +)
        List<List<Integer>> parts = GenericMethods.collect(
                nums,
                () -> {
                    List<List<Integer>> res = new ArrayList<>();
                    res.add(new ArrayList<>()); // positive
                    res.add(new ArrayList<>()); // negative
                    return res;
                },
                (col, v) -> {
                    if (v >= 0) col.get(0).add(v);
                    else col.get(1).add(v);
                }
        );
        System.out.println("Положительные (>=0): " + parts.get(0));
        System.out.println("Отрицательные:       " + parts.get(1));

        // 2. строки → подсписки по одинаковой длине
        System.out.println("\n2. Строки → группы по длине:");
        List<String> strings = List.of("qwerty", "asdfg", "zx", "qw");
        System.out.println("Исходный: " + strings);

        Map<Integer, List<String>> byLen = GenericMethods.collect(
                strings,
                HashMap::new,
                (map, s) -> map.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s)
        );
        System.out.println("Группы по длине:");
        for (Map.Entry<Integer, List<String>> e : byLen.entrySet()) {
            System.out.println("  длина " + e.getKey() + ": " + e.getValue());
        }

        // 3. строки → набор без дубликатов (Set)
        System.out.println("\n3. Строки → Set (без одинаковых объектов):");
        List<String> withDup = List.of("qwerty", "asdfg", "qwerty", "qw");
        System.out.println("Исходный: " + withDup);
        Set<String> set = GenericMethods.collect(
                withDup,
                HashSet::new,
                Set::add
        );
        System.out.println("Set: " + set);
    }

    // ввод
    private static List<int[]> readIntArrays(int count, int minSize, int maxSize) {
        List<int[]> arrays = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            System.out.println("Массив " + (i + 1) + ":");
            int size = readInt("  Размер (" + minSize + "–" + maxSize + "): ", minSize, maxSize);
            int[] arr = new int[size];
            for (int j = 0; j < size; j++) {
                arr[j] = readInt("  Элемент " + (j + 1) + ": ");
            }
            arrays.add(arr);
        }
        return arrays;
    }

    private static void printArrays(List<int[]> arrays) {
        for (int i = 0; i < arrays.size(); i++) {
            System.out.print("  [" + (i + 1) + "] ");
            int[] a = arrays.get(i);
            System.out.print("[");
            for (int j = 0; j < a.length; j++) {
                if (j > 0) System.out.print(", ");
                System.out.print(a[j]);
            }
            System.out.println("]");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            int v = readInt(prompt);
            if (v >= min && v <= max) return v;
            System.out.println("Число от " + min + " до " + max + ".");
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Строка не может быть пустой.");
        }
    }
}
