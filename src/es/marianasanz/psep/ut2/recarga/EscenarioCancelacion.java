package es.marianasanz.psep.ut2.recarga;

/** Prepara los dos momentos de cancelación para la demostración. */
final class EscenarioCancelacion {
    private EscenarioCancelacion() {
    }

    static void ejecutar(Thread[] hilos) throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            hilos[i].start();
        }
        for (int i = 0; i < 3; i++) {
            esperarEstado(hilos[i], Thread.State.TIMED_WAITING);
        }

        Thread enEspera = hilos[3];
        Thread siguiente = hilos[4];
        enEspera.start();
        siguiente.start();
        esperarEstado(enEspera, Thread.State.WAITING);
        esperarEstado(siguiente, Thread.State.WAITING);
        cancelar(enEspera);
        enEspera.join();
        esperarEstado(siguiente, Thread.State.WAITING);

        Thread recargando = hilos[0];
        esperarEstado(recargando, Thread.State.TIMED_WAITING);
        cancelar(recargando);
    }

    private static void cancelar(Thread hilo) {
        System.out.printf("Main solicita cancelar a %s.%n", hilo.getName());
        // TODO 5. Solicita la interrupción del hilo recibido.
        throw new UnsupportedOperationException("TODO 5");
    }

    private static void esperarEstado(Thread hilo, Thread.State esperado)
            throws InterruptedException {
        long inicio = System.nanoTime();
        Thread.State estado = hilo.getState();
        while (estado != esperado) {
            if (estado == Thread.State.TERMINATED
                    || System.nanoTime() - inicio >= 2_000_000_000L) {
                throw new IllegalStateException("No se observó " + hilo.getName() + " en "
                        + esperado + " (último estado: " + estado + ").");
            }
            Thread.sleep(2);
            estado = hilo.getState();
        }
        System.out.printf("Main observa a %s en %s.%n", hilo.getName(), esperado);
    }
}
