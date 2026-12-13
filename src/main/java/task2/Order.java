package task2;

// заказ на обувь: id, тип обуви и количество пар
public record Order(int id, String shoeType, int quantity) {
    // record автоматически создаёт конструктор, геттеры и toString
}
