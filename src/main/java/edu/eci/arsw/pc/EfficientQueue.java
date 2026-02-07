package edu.eci.arsw.pc;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Implementación eficiente de una cola acotada usando monitores de Java.
 */
public final class EfficientQueue<T> {
    private final Deque<T> queue = new ArrayDeque<>();
    private final int capacity;

    public EfficientQueue(int capacity) {
        this.capacity = capacity;
    }

    /**
     * Agrega un elemento a la cola. Si está llena, espera.
     */
    public void put(T item) throws InterruptedException {
        synchronized (this) {
            // Mientras la cola esté llena, el productor espera
            while (queue.size() == capacity) {
                this.wait();
            }
            queue.addLast(item);
            // Notificamos a los consumidores que hay un nuevo elemento
            this.notifyAll();
        }
    }

    /**
     * Retira un elemento de la cola. Si está vacía, espera.
     */
    public T take() throws InterruptedException {
        synchronized (this) {
            // Mientras la cola esté vacía, el consumidor espera
            while (queue.isEmpty()) {
                this.wait();
            }
            T item = queue.removeFirst();
            // Notificamos a los productores que hay espacio libre
            this.notifyAll();
            return item;
        }
    }

    public synchronized int size() {
        return queue.size();
    }
}
