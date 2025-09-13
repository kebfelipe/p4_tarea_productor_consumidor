public class Consumidor extends Thread {

    private final Buffer buffer;
    private final String nombre;

    public Consumidor(Buffer buffer, String nombre) {
        this.buffer = buffer;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            for(int i = 0; i < 100; i++) {
                buffer.get(Thread.currentThread().getName(), nombre);
                Thread.sleep(1000);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
