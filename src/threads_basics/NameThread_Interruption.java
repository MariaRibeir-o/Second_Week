package threads_basics;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

public class NameThread_Interruption extends Thread {

    private final int id;
    private final int maxNumber = 2;
    private final int minNumber = 1;

    public NameThread_Interruption(int id) {
        this.id = id;
    }

    @Override
    public void run() {
        int i = 1;
        try {
            while (!isInterrupted()) {
                System.out.printf("Identifier: ThreadID_%d. Execution: %d/10.%n", id, i);

                long numero = ThreadLocalRandom.current().nextLong(minNumber, maxNumber + 1);
                Duration duration = Duration.ofSeconds(numero);

                Thread.sleep(duration);
                i++;
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted => ThreadID_" + id);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        NameThread_Interruption thread1 = new NameThread_Interruption(1);
        NameThread_Interruption thread2 = new NameThread_Interruption(2);

        thread1.start();
        thread2.start();

        Thread.sleep(4000);

        thread1.interrupt();
        thread2.interrupt();

        System.out.println("Program ended.");
    }
}