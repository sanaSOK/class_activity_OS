import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

class PrintTask extends RecursiveAction {
    private int start, end;

    public PrintTask(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    protected void compute() {
        if (end - start <= 2) {
            for (int i = start; i <= end; i++) {
                System.out.println("Processing " + i + " in " +
                    Thread.currentThread().getName());
            }
        } else {
            int mid = (start + end) / 2;
            invokeAll(new PrintTask(start, mid), new PrintTask(mid+1, end));
        }
    }
}

public class ForkJoinDemo {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new PrintTask(1, 8));
    }
}

