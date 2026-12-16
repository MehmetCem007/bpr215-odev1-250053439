public interface SimpleQueue<T> {
    void enqueue(T item);
    T dequeue();  // kuyruk boşsa NoSuchElementException
    T peek();     // kuyruk boşsa NoSuchElementException
    boolean isEmpty();
    int size();
}