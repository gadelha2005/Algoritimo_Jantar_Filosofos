import java.util.Random;
import java.util.concurrent.Semaphore;

public class Filosofo extends Thread {
    
    private int id;
    private Semaphore garfoEsquerdo;
    private Semaphore garfoDireito;
    private Semaphore garcom;
    private Random random;

    public Filosofo(int id, Semaphore garfoEsquerdo, Semaphore garfoDireito, Semaphore garcom) {
        this.id = id;
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
        this.garcom = garcom;
        this.random = new Random();
    }

    @Override
    public void run() {
        try {
            while (true) {
                pensar();
                pegarGarfos();
                comer();
                devolverGarfos();

                System.out.println("=================================\n");
            }
        } catch (InterruptedException e) {
            System.out.println("Filósofo " + id + " foi interrompido");
        }
    }

    private void pensar() throws InterruptedException {
        System.out.println("\nFilósofo " + id + " Pensando");
        Thread.sleep(random.nextInt(5000) + 5000); 
    }

    private void pegarGarfos() throws InterruptedException {
        System.out.println("Filósofo " + id + " Tentando pegar os garfos");

        garcom.acquire();

        garfoEsquerdo.acquire();
        garfoDireito.acquire();

        System.out.println("Filósofo " + id + " Pegou os dois garfos");
    }

    private void comer() throws InterruptedException {
        System.out.println("Filósofo " + id + " Comendo");
        Thread.sleep(random.nextInt(5000) + 5000); 
    }

    private void devolverGarfos() {
        garfoDireito.release();
        garfoEsquerdo.release();

        garcom.release();

        System.out.println("Filósofo " + id + " Devolveu os garfos\n");
    }
}