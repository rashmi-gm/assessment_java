package Assissment1;


    import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
public class Question4 {

        public static void main(String[] args) throws InterruptedException {

            // Example with HashMap (Not thread-safe)
            Map<Integer, String> hashMap = new HashMap<>();

            Runnable hashMapTask = () -> {
                for (int i = 1; i <= 1000; i++) {
                    hashMap.put(i, "Value " + i);
                }
            };

            Thread t1 = new Thread(hashMapTask);
            Thread t2 = new Thread(hashMapTask);

            t1.start();
            t2.start();
            t1.join();
            t2.join();

            // Size may not be 2000 due to race conditions
            System.out.println("HashMap size (expected 2000): " + hashMap.size());


            // Example with ConcurrentHashMap (Thread-safe)
            Map<Integer, String> concurrentMap = new ConcurrentHashMap<>();

            Runnable concurrentTask = () -> {
                for (int i = 1; i <= 1000; i++) {
                    concurrentMap.put(i, "Value " + i);
                }
            };

            Thread c1 = new Thread(concurrentTask);
            Thread c2 = new Thread(concurrentTask);

            c1.start();
            c2.start();
            c1.join();
            c2.join();

            // Size will always be 2000
            System.out.println("ConcurrentHashMap size (expected 2000): " + concurrentMap.size());
        }
    }


