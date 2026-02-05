import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        for (int i = 1; i <= 5; i++) {
            int id = i;
            executor.submit(() -> {
                System.out.println("Task " + id + " running in single thread");
            });
        }

        executor.shutdown();
    }
}
