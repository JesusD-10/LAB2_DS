class EstadioPro extends ClubProfesional {
    String nombreEstadio;
    int capacidad;
    String ubicacion;

    public EstadioPro(String nombre, int jugadores, String tipo,
                      int duracion, String balon, String reglas,
                      String nombreClub, String ciudad, int fundacion,
                      String nombreEstadio, int capacidad, String ubicacion) {

        super(nombre, jugadores, tipo, duracion, balon, reglas,
                nombreClub, ciudad, fundacion);

        this.nombreEstadio = nombreEstadio;
        this.capacidad = capacidad;
        this.ubicacion = ubicacion;
    }

    public void mostrar() {
        System.out.println("=== DATOS DEL ESTADIO ===");

        // Nivel 1
        System.out.println("Deporte: " + nombre);
        System.out.println("Jugadores: " + jugadores);
        System.out.println("Tipo: " + tipo);

        // Nivel 2
        System.out.println("Duración: " + duracion);
        System.out.println("Balón: " + balon);
        System.out.println("Reglas: " + reglas);

        // Nivel 3
        System.out.println("Club: " + nombreClub);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Fundación: " + fundacion);

        // Nivel 4
        System.out.println("Estadio: " + nombreEstadio);
        System.out.println("Capacidad: " + capacidad);
        System.out.println("Ubicación: " + ubicacion);

        System.out.println("-------------------------");
    }
}