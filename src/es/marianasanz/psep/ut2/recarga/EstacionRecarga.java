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
        System.out.println("El vehiculo " + nombre + " esta esperando");

        permisos.acquire();
        try {
            registrarEntrada(nombre);
            try {
                Thread.sleep(duracionMs);
            } finally {
                registrarEntrada(nombre);
            }
        } finally {
            permisos.release();
        }
    }

    private void registrarEntrada(String nombre) {
        // TODO 6. Amplía el registro con los datos de ocupación.
        System.out.printf("%s empieza a recargar.%n", nombre);
    }

    private void registrarSalida(String nombre) {
        // TODO 6. Actualiza la ocupación cuando un vehículo sale.
        System.out.printf("%s libera su plaza.%n", nombre);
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
