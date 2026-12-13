package task1;

// Поток на основе Runnable: печатает 5 нечётных чисел
public class OddRunnable implements Runnable {

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            // У Runnable нет своего getName(), поэтому берём текущий поток
            System.out.println(Thread.currentThread().getName() + " -> " + (i * 2 + 1));
        }
    }
}
