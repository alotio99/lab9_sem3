package task3;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Task3Main {

    public static void main(String[] args) {
        int totalOrders = 15;
        int ordersPerConsumer = 5;

        // создаем склад с вместимостью 5 и пулом из 3 потребителей
        ShoeWarehouseExecutor warehouse = new ShoeWarehouseExecutor(5, 3);

        // запускаем обработку заказов
        warehouse.startProcessing(totalOrders, ordersPerConsumer);

        // создаем пул в main для отправки заказов
        ExecutorService producerPool = Executors.newSingleThreadExecutor();

        System.out.println("--- Старт обработки заказов через ExecutorService ---");

        // отправляем одну задачу в пул производителя
        producerPool.submit(() -> {
            Random random = new Random();
            for (int i = 1; i <= totalOrders; i++) {
                // генерируем случайные данные для заказа
                String shoeType = ShoeWarehouseExecutor.SHOE_TYPES.get(random.nextInt(ShoeWarehouseExecutor.SHOE_TYPES.size()));
                int quantity = random.nextInt(5) + 1;

                Order order = new Order(i, shoeType, quantity);
                warehouse.receiveOrder(order);

                // пауза для наглядности
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        // завершаем работу пула производителя
        producerPool.shutdown();
        try {
            // ждем, пока производитель создаст все 15 заказов
            producerPool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // когда все заказы созданы, завершаем пул потребителей на складе
        warehouse.shutdown();

        System.out.println("--- Все заказы обработаны. Пул потоков завершен. ---");
    }
}
