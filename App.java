
public class App {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("\n==== Exercício 1 - Thread de contagem ====");
        exemploJoinSleep();

        System.out.println("\nFim da execução!");
    }

    static void exemploJoinSleep() throws InterruptedException {
        Thread t3 = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Thread 1 executando - passo " + i);
                try {
                    Thread.sleep(500); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                System.out.println("Thread 2 executando - passo " + i);
                try {
                    Thread.sleep(500); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("As duas threads terminaram!");
    }
}
