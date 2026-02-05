import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPoolDemo {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newCachedThreadPool();

        for (int i = 1; i <= 10; i++) {
            int id = i;
            executor.submit(() -> {
                System.out.println("Task " + id + " running in thread: " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}

