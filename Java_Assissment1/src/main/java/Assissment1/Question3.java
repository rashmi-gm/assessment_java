package Assissment1;


    // Thread-safe Singleton with Double-Checked Locking
    class Singleton {
        // volatile ensures visibility across threads
        private static volatile Singleton instance;

        // private constructor to prevent instantiation
        private Singleton() {
            System.out.println("Singleton instance created!");
        }

        // global access method
        public static Singleton getInstance() {
            if (instance == null) {  // first check (no locking)
                synchronized (Singleton.class) {
                    if (instance == null) {  // second check (with locking)
                        instance = new Singleton();
                    }
                }
            }
            return instance;
        }

        // some example method
        public void showMessage() {
            System.out.println("Hello from Singleton!");
        }
    }
public class Question3 {

        public static void main(String[] args) {
            // multiple threads trying to get instance
            Runnable task = () -> {
                Singleton singleton = Singleton.getInstance();
                singleton.showMessage();
            };

            Thread t1 = new Thread(task);
            Thread t2 = new Thread(task);
            Thread t3 = new Thread(task);

            t1.start();
            t2.start();
            t3.start();
        }
    }


