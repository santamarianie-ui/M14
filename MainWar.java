public class MainWar {

    public static void main(String[] args) {

        // Satu objek SistemTiket
        SistemTiket sistemTiket = new SistemTiket();

        // Satu objek BotCalo
        BotCalo bot = new BotCalo(sistemTiket);

        // Tiga thread
        Thread botA = new Thread(bot, "Bot A");
        Thread botB = new Thread(bot, "Bot B");
        Thread botC = new Thread(bot, "Bot C");

        // Menjalankan ketiga thread
        botA.start();
        botB.start();
        botC.start();
    }
}