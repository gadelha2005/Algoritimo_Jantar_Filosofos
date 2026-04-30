import java.util.concurrent.Semaphore;

public class Mesa {

    private static final int numeroFilosofos = 5;
    
    private Semaphore[] garfos;
    private Semaphore garcom;
    private Filosofo[] filosofos;

    public Mesa(){
        garfos = new Semaphore[numeroFilosofos];
        filosofos = new Filosofo[numeroFilosofos];

        for(int i = 0 ; i < numeroFilosofos ; i++){
            garfos[i] = new Semaphore(1);
        }

        garcom = new Semaphore(numeroFilosofos - 1);

        for(int i = 0 ; i < numeroFilosofos ; i++){
            Semaphore garfoEsquerdo = garfos[i];
            Semaphore garfoDireito;
            
            if(i == numeroFilosofos - 1){
                garfoDireito = garfos[0];
            }
            else{
                garfoDireito = garfos[i + 1];
            }

            filosofos[i] = new Filosofo( i + 1, garfoEsquerdo, garfoDireito, garcom);
        }
    }

    public void iniciarJantar(){
        for(Filosofo filosofo : filosofos){
            filosofo.start();
        }
    }
}
