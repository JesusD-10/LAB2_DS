class EntrenadorAmateur extends ClubAmateur {
    String nombreEntrenador;
    int edad;
    String experiencia;

    public EntrenadorAmateur(String nombre, int jugadores, String tipo,
                             int duracion, String superficie, String arbitraje,
                             String nombreClub, String barrio, int antiguedad,
                             String nombreEntrenador, int edad, String experiencia) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje,
                nombreClub, barrio, antiguedad);

        this.nombreEntrenador = nombreEntrenador;
        this.edad = edad;
        this.experiencia = experiencia;
    }

    public void mostrar() {
        System.out.println("Entrenador Amateur: " + nombreEntrenador);
    }
}