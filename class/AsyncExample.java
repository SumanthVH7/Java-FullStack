import java.util.concurrent.CompletableFuture;

public class SimpleAsyncExample {

    public static void main(String[] args) throws Exception {

        CompletableFuture<Void> runFuture = CompletableFuture.runAsync(() -> {
            System.out.println("runAsync: task running, no result returned");
        });

        CompletableFuture<String> supplyFuture = CompletableFuture.supplyAsync(() -> {
            return "supplyAsync: result returned";
        });

        runFuture.get();
        System.out.println(supplyFuture.get());
    }
}

