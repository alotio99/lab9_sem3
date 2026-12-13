package task3;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

// склад, использующий пул потоков для обработки заказов
public class ShoeWarehouseExecutor {
    public static final List<String> SHOE_TYPES = List.of("Nik", "Abibas", "PuTa", "Readbook");

    private final Queue<Order> orders = new LinkedList<>();
    private final int capacity;

    // пул потоков внутри склада для обработки, потребители
    private final ExecutorService consumerPool;

    public ShoeWarehouseExecutor(int capacity, int consumerCount) {
        this.capacity = capacity;
        // создаем пул фиксированного размера для потребителей
        this.consumerPool = Executors.newFixedThreadPool(consumerCount);
    }

    public synchronized void receiveOrder(Order order) {
        // проверяем условие в цикле
        while (orders.size() >= capacity) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        orders.add(order);
        System.out.println("Поступил заказ: " + order);
        notifyAll();
    }

    public synchronized void fulfillOrder() {
        // проверяем условие в цикле
        while (orders.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        Order order = orders.poll();
        System.out.println(Thread.currentThread().getName() + " обработал заказ: " + order);
        notifyAll();
    }

    // метод для запуска потребителей через внутренний пул
    public void startProcessing(int totalOrders, int ordersPerConsumer) {
        // вычисляем, сколько задач нужно отправить в пул (15 / 5 = 3)
        int consumersCount = totalOrders / ordersPerConsumer;

        for (int i = 0; i < consumersCount; i++) {
            // отправляем задачу в пул потоков
            consumerPool.submit(() -> {
                // каждая задача забирает ровно 5 заказов
                for (int j = 0; j < ordersPerConsumer; j++) {
                    fulfillOrder();
                }
            });
        }
    }

    // метод для корректного завершения пула
    public void shutdown() {
        consumerPool.shutdown(); // прекращаем прием новых задач
        try {
            // ждем до 5 секунд, пока все задачи завершатся
            if (!consumerPool.awaitTermination(5, TimeUnit.SECONDS)) {
                consumerPool.shutdownNow(); // если не успели - прерываем
            }
        } catch (InterruptedException e) {
            consumerPool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}