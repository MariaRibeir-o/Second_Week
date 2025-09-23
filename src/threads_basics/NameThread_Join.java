package threads_basics;
import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;

public class NameThread_Join extends Thread {

	private int id;
	private int maxNumber = 2;
	private int minNumber = 1;

	public NameThread_Join(int id) {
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
		NameThread_Join thread1 = new NameThread_Join(1);
		NameThread_Join thread2 = new NameThread_Join(2);
		
		thread1.start();
		thread2.start();
		
		try {
			thread1.join();
			thread2.join();
		} catch (InterruptedException e) {
			System.out.println("An exception occurred in the run method." + e);
		
		}
		System.out.println("Program ended.");
	}
}
