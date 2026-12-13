package task2;

// потребитель забирает заказы со склада
public class Consumer implements Runnable {
    private final ShoeWarehouse warehouse;
    private final int ordersToProcess;

    public Consumer(ShoeWarehouse warehouse, int ordersToProcess) {
        this.warehouse = warehouse;
        this.ordersToProcess = ordersToProcess;
    }

    @Override
    public void run() {
        for (int i = 0; i < ordersToProcess; i++) {
            // забираем заказ со склада
            warehouse.fulfillOrder();

            // имитация реальной обработки заказа
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
