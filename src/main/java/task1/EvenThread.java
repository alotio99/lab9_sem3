package task1;


 // Поток-наследник Thread
 // Печатает пять чётных чисел

public class EvenThread extends Thread {

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            // getName() — имя потока, чтобы в консоли было видно, кто печатает
            System.out.println(getName() + " -> " + (i * 2));
        }
    }
}
