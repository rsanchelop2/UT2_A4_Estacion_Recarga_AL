package es.marianasanz.psep.ut2.recarga;

import java.util.concurrent.Semaphore;

public class EstacionRecarga {
    private final Semaphore permisos;
    private int recargando;
    private int maximo;

    public EstacionRecarga(int capacidad) {
        if (capacidad < 1) {
            throw new IllegalArgumentException("La capacidad debe ser positiva.");
        }
        // TODO 1. Inicializa el semáforo común.
        permisos = new Semaphore(capacidad);
    }

    public void recargar(String nombre, long duracionMs) throws InterruptedException {
        // TODO 2. Solicitud, recarga y devolución del permiso.
        System.out.println(nombre + " solicita una plaza.");

        permisos.acquire();
        try {
            registrarEntrada(nombre);
            try {
                Thread.sleep(duracionMs);
                System.out.printf("%s completa la recarga.%n", nombre);
            } finally {
                registrarSalida(nombre);
            }
        } finally {
            permisos.release();
        }
    }

    private synchronized void registrarEntrada(String nombre) {
        recargando++;
        maximo = Math.max(maximo, recargando);
        System.out.printf("%s empieza a recargar. Ocupación: %d.%n", nombre, recargando);
    }

    private synchronized void registrarSalida(String nombre) {
        recargando--;
        System.out.printf("%s libera su plaza. Ocupación: %d.%n", nombre, recargando);
    }

    public int getPermisosDisponibles() {
        return permisos.availablePermits();
    }

    // El principal consulta estos datos una vez completados todos los join().
    public int getRecargando() {
        return recargando;
    }

    public int getMaximo() {
        return maximo;
    }
}
