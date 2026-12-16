import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        this.elements = new Object[4];
        this.head = 0;
        this.tail = 0;
        this.size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            resize();
        }
        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    private void resize() {
        int newCapacity = elements.length * 2;
        Object[] newElements = new Object[newCapacity];

        for (int i = 0; i < size; i++) {
            int sourceIndex = (head + i) % elements.length;
            newElements[i] = elements[sourceIndex];
        }

        elements = newElements;
        head = 0;
        tail = size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş, eleman çıkarılamaz.");
        }
        T removedItem = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return removedItem;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Kuyruk boş, ilk eleman okunamaz.");
        }
        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder builder = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            int currentIndex = (head + i) % elements.length;
            builder.append(elements[currentIndex]);
            if (i < size - 1) {
                builder.append(", ");
            }
        }
        builder.append("]");
        return builder.toString();
    }
}