import java.util.Random;
import java.util.concurrent.Semaphore;

public class Filosofo extends Thread {

    private static final char ESC = 27;
    private static final String RESET = ESC + "[0m";
    private static final String BOLD  = ESC + "[1m";
    private static final String[] CORES = {
        ESC + "[34m", 
        ESC + "[32m", 
        ESC + "[33m", 
        ESC + "[35m", 
        ESC + "[36m", 
    };

    private static final String CINZA = ESC + "[90m";
    private static final String LINHA = CINZA + "-".repeat(52) + RESET;

    private int id;
    private String cor;
    private Semaphore garfoEsquerdo;
    private Semaphore garfoDireito;
    private Semaphore garcom;
    private Random random;

    public Filosofo(int id, Semaphore garfoEsquerdo, Semaphore garfoDireito, Semaphore garcom) {
        this.id = id;
        this.cor = CORES[(id - 1) % CORES.length];
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
        this.garcom = garcom;
        this.random = new Random();
    }

    private void log(String icone, String acao) {
        System.out.printf("%s%s[F%d]%s %s %s%n", cor, BOLD, id, RESET, icone, acao);
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                pegarGarfos();
                comer();
                devolverGarfos();
            }
        } catch (InterruptedException e) {
            log("(!)", "foi interrompido.");
        }
    }

    private void pensar() throws InterruptedException {
        int tempo = random.nextInt(5000) + 5000;
        log("(~)", String.format("PENSANDO...  [%ds]", tempo / 1000));
        Thread.sleep(tempo);
    }

    private void pegarGarfos() throws InterruptedException {
        log("(?)", "Fazendo pedido ao garcom...");
        garcom.acquire();
        log("(+)", "Pedido aceito! Pegando garfo esquerdo...");
        garfoEsquerdo.acquire();
        log("(+)", "Pegando garfo direito...");
        garfoDireito.acquire();
        log("(>>)", "Pegou os dois garfos!");
    }

    private void comer() throws InterruptedException {
        int tempo = random.nextInt(5000) + 5000;
        log("(*)", String.format("COMENDO...  [%ds]", tempo / 1000));
        Thread.sleep(tempo);
    }

    private void devolverGarfos() {
        garfoDireito.release();
        log("(<)", "Devolveu garfo direito.");
        garfoEsquerdo.release();
        log("(<)", "Devolveu garfo esquerdo.");
        garcom.release();
        log("(-)", "Liberou o garcom.");
        System.out.println(LINHA);
    }
}
