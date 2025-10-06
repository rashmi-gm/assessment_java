package Assissment1;


    class Printer {
        private boolean isOdd = true;

        // Print odd numbers
        public synchronized void printOdd(int number) {
            while (!isOdd) {
                try {
                    wait(); // wait until even thread notifies
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Odd Thread: " + number);
            isOdd = false;
            notify(); // notify even thread
        }

        // Print even numbers
        public synchronized void printEven(int number) {
            while (isOdd) {
                try {
                    wait(); // wait until odd thread notifies
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Even Thread: " + number);
            isOdd = true;
            notify(); // notify odd thread
        }
    }
public class Question2 {
        public static void main(String[] args) {
            Printer printer = new Printer();

            // Thread to print odd numbers
            Thread oddThread = new Thread(() -> {
                for (int i = 1; i <= 20; i += 2) {
                    printer.printOdd(i);
                }
            });

            // Thread to print even numbers
            Thread evenThread = new Thread(() -> {
                for (int i = 2; i <= 20; i += 2) {
                    printer.printEven(i);
                }
            });

            oddThread.start();
            evenThread.start();
        }
    }


