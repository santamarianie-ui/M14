public class BotCalo implements Runnable {

    private SistemTiket sistemTarget;

    // Constructor
    public BotCalo(SistemTiket sistemTarget) {
        this.sistemTarget = sistemTarget;
    }

    @Override
    public void run() {
        sistemTarget.beliTiket(4, Thread.currentThread().getName());
    }
}