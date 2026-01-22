public class DeadlockScenario {
    public static void main(String[] args) {
        final Object PEN = "PEN";
        final Object PAPER = "PAPER";

        Thread TaskMartin = new Thread(() -> {
            synchronized (PEN) {
                System.out.println("Martin using Pen waiting for Paper");
                try { Thread.sleep(100); } catch (Exception e) {}
                synchronized (PAPER) {
                    System.out.println("Martin picked Paper");
                }
            }
        });

        Thread TaskDavid = new Thread(() -> {
            synchronized (PAPER) {
                System.out.println("David using Paper waiting for Pen");
                try { Thread.sleep(100); } catch (Exception e) {}
                synchronized (PEN) {
                    System.out.println("David picked Pen");
                }
            }
        });

        TaskMartin.start();
        TaskDavid.start();
    }
}
