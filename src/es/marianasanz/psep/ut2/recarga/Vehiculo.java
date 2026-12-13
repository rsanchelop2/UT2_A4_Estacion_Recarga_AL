package es.marianasanz.psep.ut2.recarga;

public class Vehiculo implements Runnable {
    private final String nombre;
    private final EstacionRecarga estacion;
    private final long duracionMs;
    private boolean completado;
    private boolean cancelado;

    public Vehiculo(String nombre, EstacionRecarga estacion, long duracionMs) {
        this.nombre = nombre;
        this.estacion = estacion;
        this.duracionMs = duracionMs;
    }

    @Override
    public void run() {
        // TODO 3. Pide la recarga y guarda el resultado.
        // La respuesta a una interrupción se evalúa en la ampliación 1.
        try {
            estacion.recargar(nombre, duracionMs);
            completado = true;
        } catch (InterruptedException e) {
            cancelado = true;
            Thread.currentThread().interrupt();
            System.out.println(nombre + " atiende la cancelación y termina.");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isCompletado() {
        return completado;
    }

    public boolean isCancelado() {
        return cancelado;
    }
}
