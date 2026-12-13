package es.marianasanz.psep.ut2.recarga;

public class AppRecarga {
    private static final int CAPACIDAD = 3;

    public static void main(String[] args) throws InterruptedException {
        String modo = args.length == 0 ? "normal" : args[0];
        if (args.length > 1 || !(modo.equals("normal") || modo.equals("cancelar"))) {
            throw new IllegalArgumentException("Usa normal o cancelar.");
        }

        EstacionRecarga estacion = new EstacionRecarga(CAPACIDAD);
        Vehiculo[] vehiculos = crearVehiculos(estacion, modo.equals("cancelar"));
        Thread[] hilos = crearHilos(vehiculos);
        System.out.printf("Modo %s. Vehículos: %d. Plazas: %d.%n", modo, hilos.length, CAPACIDAD);

        try {
            if (modo.equals("cancelar")) {
                EscenarioCancelacion.ejecutar(hilos);
            } else {
                iniciarTodos(hilos);
            }
            esperarATodos(hilos);
        } finally {
            // Si el escenario de demostración falla, pide terminar a los hilos vivos.
            for (Thread hilo : hilos) {
                if (hilo.isAlive()) {
                    hilo.interrupt();
                }
            }
        }

        mostrarResumen(vehiculos, estacion);
    }

    private static Vehiculo[] crearVehiculos(EstacionRecarga estacion, boolean cancelar) {
        // En cancelar, las tres primeras recargas duran más para poder observar la espera.
        long[] duraciones = cancelar
                ? new long[]{4000, 4200, 4400, 650, 950}
                : new long[]{1000, 1100, 1200, 650, 950};
        Vehiculo[] vehiculos = new Vehiculo[duraciones.length];
        for (int i = 0; i < vehiculos.length; i++) {
            vehiculos[i] = new Vehiculo("V-" + (i + 1), estacion, duraciones[i]);
        }
        return vehiculos;
    }

    private static Thread[] crearHilos(Vehiculo[] vehiculos) {
        // TODO 4. Crea un hilo por vehículo y guarda todos los hilos.
        Thread[] hilos = new Thread[vehiculos.length];

        for (int i = 0; i < vehiculos.length; i++) {
            hilos[i] = new Thread(vehiculos[i], vehiculos[i].getNombre());
        }
        return hilos;
    }

    private static void iniciarTodos(Thread[] hilos) {
        // TODO 4. Arranca todos los hilos en el modo normal.
        for (Thread hilo : hilos) {
            hilo.start();
        }
    }

    private static void esperarATodos(Thread[] hilos) throws InterruptedException {
        // TODO 4. Espera a que terminen todos los hilos.
        for (Thread hilo : hilos) {
            hilo.join();
        }
    }

    private static void mostrarResumen(Vehiculo[] vehiculos, EstacionRecarga estacion) {
        int completados = 0;
        int cancelados = 0;
        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo.isCompletado()) {
                completados++;
            }
            if (vehiculo.isCancelado()) {
                cancelados++;
            }
        }

        System.out.println("--- Resumen final ---");
        System.out.printf("COMPLETADOS=%d CANCELADOS=%d%n", completados, cancelados);
        System.out.printf("PERMISOS_DISPONIBLES=%d de %d%n",
                estacion.getPermisosDisponibles(), CAPACIDAD);
        System.out.printf("OCUPACION_FINAL=%d MAXIMO=%d%n",
                estacion.getRecargando(), estacion.getMaximo());
    }
}
