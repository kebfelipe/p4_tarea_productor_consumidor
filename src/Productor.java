public class Productor extends Thread {

    private final Buffer buffer;
    private final String nombre;

    public Productor(Buffer buffer, String nombre) {
        this.buffer = buffer;
        this.nombre = nombre;
    }

    @Override
    public void run() {
        try {
            for(int i = 1; i <= 50; i++) {
                buffer.put(Thread.currentThread().getName(), nombre);
                Thread.sleep(100);
            }
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
