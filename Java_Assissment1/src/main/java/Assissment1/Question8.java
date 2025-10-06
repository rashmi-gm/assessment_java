package Assissment1;


    import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

    // Producer class
    class Producer implements Runnable {
        private BlockingQueue<Integer> queue;

        public Producer(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                try {
                    System.out.println("Produced: " + i);
                    queue.put(i); // blocks if queue is full
                    Thread.sleep(100); // simulate production time
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Consumer class
    class Consumer implements Runnable {
        private BlockingQueue<Integer> queue;

        public Consumer(BlockingQueue<Integer> queue) {
            this.queue = queue;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    Integer item = queue.take(); // blocks if queue is empty
                    System.out.println("Consumed: " + item);
                    Thread.sleep(150); // simulate consumption time
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // Main class
    public class Question8 {
        public static void main(String[] args) {
            // Create a blocking queue with capacity 5
            BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(5);

            Producer producer = new Producer(queue);
            Consumer consumer = new Consumer(queue);

            // Start producer and consumer threads
            new Thread(producer).start();
            new Thread(consumer).start();
        }
    }


