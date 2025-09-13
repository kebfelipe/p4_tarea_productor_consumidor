import java.util.concurrent.atomic.AtomicInteger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Buffer buffer = new Buffer(5);

        Productor productor = new Productor(buffer, "Productor 1");
        Productor productor2 = new Productor(buffer, "Productor 2");

        Consumidor consumidor = new Consumidor(buffer, "Consumidor 1");
        Consumidor consumidor2 = new Consumidor(buffer, "Consumidor 2");
        Consumidor consumidor3 = new Consumidor(buffer, "Consumidor 3");

        productor.start();
        productor2.start();

        consumidor.start();
        consumidor2.start();
        consumidor3.start();

        productor.join();
        productor2.join();
        consumidor.join();
        consumidor2.join();
        consumidor3.join();
    }
}