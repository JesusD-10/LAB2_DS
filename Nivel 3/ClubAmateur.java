class ClubAmateur extends FutbolAmateur {
    String nombreClub;
    String barrio;
    int antiguedad;

    public ClubAmateur(String nombre, int jugadores, String tipo,
                       int duracion, String superficie, String arbitraje,
                       String nombreClub, String barrio, int antiguedad) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje);
        this.nombreClub = nombreClub;
        this.barrio = barrio;
        this.antiguedad = antiguedad;
    }
}