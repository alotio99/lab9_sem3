package task1;

public class Task1Main {

    public static void main(String[] args) {
        // поток 1 — наследник Thread
        Thread evenThread = new EvenThread();
        evenThread.setName("Even-Thread");

        // поток 2 — на основе Runnable
        Thread oddThread = new Thread(new OddRunnable(), "Odd-Thread");

        // именно start(), а не run()
        // run() выполнился бы в текущем потоке main, без создания нового потока
        evenThread.start();
        oddThread.start();
    }
}
