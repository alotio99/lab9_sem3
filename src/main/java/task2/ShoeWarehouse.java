package task2;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

// склад обуви с ограниченной очередью
public class ShoeWarehouse {
    // список доступных типов товаров
    public static final List<String> SHOE_TYPES = List.of("Nik", "Abibas", "PuTa", "Readbook");

    // очередь заказов, LinkedList работает как очередь
    private final Queue<Order> orders = new LinkedList<>();

    private final int capacity;

    public ShoeWarehouse(int capacity) {
        this.capacity = capacity;
    }

    // метод вызывается потоком-производителем
    public synchronized void receiveOrder(Order order) {
        // проверяем условие в цикле
        // если очередь заполнена, ждём, пока потребитель заберёт заказ
        while (orders.size() >= capacity) {
            try {
                wait(); // освобождаем и ждём
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // восстанавливаем флаг прерывания
                return;
            }
        }

        orders.add(order);
        System.out.println("Поступил заказ: " + order);

        // будим все потоки, которые могли ждать изменения очереди
        notifyAll();
    }

    // метод вызывается потоком-потребителем
    public synchronized void fulfillOrder() {
        // если очередь пуста, потребитель ждёт
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        // забираем первый заказ
        Order order = orders.poll();
        System.out.println(Thread.currentThread().getName() + " обработал заказ: " + order);

        // будим производителя, чтобы он мог добавить новые заказы
        notifyAll();
    }
}
