import java.util.concurrent.atomic.AtomicInteger;

public class Buffer {

    private final int[] buffer;
    private final AtomicInteger count = new AtomicInteger(0);
    private final AtomicInteger datoAgregar = new AtomicInteger(0);
    private int in;
    private int out;
    private String nombre;

    public Buffer(int size) {
        this.buffer = new int[size];
        in = out = 0;
    }

    public synchronized void put(String nombreHilo, String nombre) throws InterruptedException {
        //validar si el buffer compartido llego a su tamanio maximo
        while(count.get() == buffer.length) {
            wait();
        }
        datoAgregar.incrementAndGet();
        buffer[in] = datoAgregar.get();
        in = (in + 1) % buffer.length;
        count.getAndIncrement();
        System.out.println(nombre + " produjo: " + datoAgregar.get() + " - Hilo: " + nombreHilo);
        notifyAll();
    }

    public synchronized int get(String nombreHilo, String nombre)  throws InterruptedException {
        while(count.get() == 0) {
            wait();
        }

        int value = buffer[out];
        out = (out + 1) % buffer.length;
        count.decrementAndGet();
        System.out.println(nombre + " consumio: " + value + " - Hilo: " + nombreHilo);
        notifyAll();
        return value;
    }
}
