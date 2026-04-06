class ArbitroAmateur extends LigaAmateur {
    String nombreArbitro;
    int edad;
    String nivel;

    public ArbitroAmateur(String nombre, int jugadores, String tipo,
                          int duracion, String superficie, String arbitraje,
                          String nombreLiga, int equipos, String region,
                          String nombreArbitro, int edad, String nivel) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje,
                nombreLiga, equipos, region);

        this.nombreArbitro = nombreArbitro;
        this.edad = edad;
        this.nivel = nivel;
    }

    public void mostrar() {
        System.out.println("=== DATOS DEL ARBITRO AMATEUR ===");

        // Nivel 1
        System.out.println("Deporte: " + nombre);
        System.out.println("Jugadores: " + jugadores);
        System.out.println("Tipo: " + tipo);

        // Nivel 2
        System.out.println("Duración: " + duracion);
        System.out.println("Superficie: " + superficie);
        System.out.println("Arbitraje: " + arbitraje);

        // Nivel 3
        System.out.println("Liga: " + nombreLiga);
        System.out.println("Equipos: " + equipos);
        System.out.println("Región: " + region);

        // Nivel 4
        System.out.println("Nombre: " + nombreArbitro);
        System.out.println("Edad: " + edad);
        System.out.println("Nivel: " + nivel);

        System.out.println("-------------------------");
    }
}