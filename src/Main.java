public class Main {

    private static boolean chickenWon = false;

    public static void main(String[] args) throws InterruptedException {

        Thread chickenThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Курица");
                chickenWon = true;
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        Thread eggThread = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Яйцо");
                chickenWon = false;
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        });

        chickenThread.start();
        eggThread.start();

        chickenThread.join();
        eggThread.join();

        System.out.println("Спор окончен. Победила " + (chickenWon ? "Курица" : "Яйцо"));
    }
}