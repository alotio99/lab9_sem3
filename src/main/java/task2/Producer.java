package task2;

import java.util.Random;

// производитель создает заказы и кладет их на склад
public class Producer implements Runnable {
    private final ShoeWarehouse warehouse;
    private final int ordersToCreate;

    public Producer(ShoeWarehouse warehouse, int ordersToCreate) {
        this.warehouse = warehouse;
        this.ordersToCreate = ordersToCreate;
    }

    @Override
    public void run() {
        Random random = new Random();
        for (int i = 1; i <= ordersToCreate; i++) {
            // случайный тип обуви из доступных на складе
            String shoeType = ShoeWarehouse.SHOE_TYPES.get(random.nextInt(ShoeWarehouse.SHOE_TYPES.size()));
            // случайное количество пар от 1 до 5
            int quantity = random.nextInt(5) + 1;

            Order order = new Order(i, shoeType, quantity);
            warehouse.receiveOrder(order);

            // пауза, чтобы потоки успевали переключаться и чередоваться в консоли
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}