package task2;

public class Task2Main {

    public static void main(String[] args) {
        // n = 15 заказов, по 5 на каждого из 3 потребителей
        int totalOrders = 15;
        int consumersCount = 3;
        int ordersPerConsumer = 5;

        // склад с максимальной вместимостью 5
        ShoeWarehouse warehouse = new ShoeWarehouse(5);

        // поток-производитель
        Thread producerThread = new Thread(new Producer(warehouse, totalOrders), "Producer");

        // массив потоков-потребителей
        Thread[] consumerThreads = new Thread[consumersCount];
        for (int i = 0; i < consumersCount; i++) {
            consumerThreads[i] = new Thread(new Consumer(warehouse, ordersPerConsumer), "Consumer-" + (i + 1));
        }

        // запускаем все потоки через start()
        System.out.println("--- Старт обработки заказов ---");
        producerThread.start();
        for (Thread consumer : consumerThreads) {
            consumer.start();
        }

        // ждем завершения всех потоков, чтобы main не завершился раньше времени
        try {
            producerThread.join();
            for (Thread consumer : consumerThreads) {
                consumer.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("--- Все заказы обработаны. Склад пуст. ---");
    }
}