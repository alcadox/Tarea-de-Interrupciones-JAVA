import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        long tiempoLong;
        
        // instanciamos el scanner en un try con recursos para que se cierre automaticamente
        try (Scanner sc = new Scanner(System.in)) {

            System.out.print("Tiempo (opcional): ");
            String tiempo = sc.nextLine();
            
            // Si el usuario no ha introducido nada asignamos el tiempo por defecto
            if (tiempo.isEmpty()){
                tiempo = "3000";
            }

            // convertimos el string a un long para que sea compatible con el sleep
            tiempoLong = Long.parseLong(tiempo);
        }

        // instanciamos y lanzamos el hilo
        Thread hilo = new Thread(new Tarea(), "Hilo-Interrumpible");
        hilo.start();

        // esperamos el tiempo indicado o por defecto
        try {
            Thread.sleep(tiempoLong);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // interrumpimos el hilo lanzado una vez pase el tiempo indicado
        System.out.println("Interrumpiendo el hilo...");
        hilo.interrupt();
    }
}

class Tarea implements Runnable{

    @Override
    public void run() {
        int contador = 0;
        while (true){

            // aunque no sea posible pillarlo, por si acaso lo ponemos
            if (Thread.currentThread().isInterrupted()) {
                System.out.println("Hilo-Interrumpible detecta interrupción mediante isInterrupted()");
                System.out.println("Hilo-Interrumpible finaliza su ejecución.");
                return;
            }

            try {
                contador++;
                System.out.println("Hilo-Interrumpible trabajando... paso " + contador);
                
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // si el hilo es interrumpido entra aquí
                System.out.println("Hilo-Interrumpible interrumpido durante el sleep()");
                System.out.println("Hilo-Interrumpible finaliza su ejecución.");
                return;
            }
        }
    }
}