package lab4;

/**
 * Обобщённая коробка (Задание 1.1).
 * Хранит один объект типа T. При извлечении ссылка обнуляется.
 * Положить в непустую коробку — исключение.
 */
public class Box<T> {

    private T content;

    public Box() {
        this.content = null;
    }

    public Box(T content) {
        this.content = content;
    }

    /** Положить объект. Если коробка не пуста — исключение. */
    public void put(T object) {
        if (content != null) {
            throw new IllegalStateException("Коробка уже содержит объект");
        }
        this.content = object;
    }

    /** Извлечь объект и обнулить ссылку. */
    public T take() {
        T temp = content;
        content = null;
        return temp;
    }

    /** Посмотреть без извлечения. */
    public T peek() {
        return content;
    }

    public boolean isFull() {
        return content != null;
    }

    public boolean isEmpty() {
        return content == null;
    }

    public void clear() {
        content = null;
    }

    @Override
    public String toString() {
        return content == null ? "Коробка [пусто]" : "Коробка [" + content + "]";
    }
}
