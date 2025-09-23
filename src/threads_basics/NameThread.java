package threads_basics;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

public class NameThread extends Thread {

	private int id;
	private int maxNumber = 2;
	private int minNumber = 1;

	public NameThread(int id) {
		this.id = id;
	}

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 10; i++) {
                System.out.printf("Identifier: ThreadID_%d. Execution: %d/10.%n", id, i);

                long numero = ThreadLocalRandom.current().nextLong(minNumber, maxNumber + 1);
				Duration duration = Duration.ofSeconds(numero);
				
				Thread.sleep(duration);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
			System.out.println("An exception occurred in the run method." + e);
		}
	}

	public static void main(String[] args) {
		NameThread thread1 = new NameThread(1);
		NameThread thread2 = new NameThread(2);
		
		thread1.start();
		thread2.start();
		
		System.out.println("Program ended.");
	}
}
