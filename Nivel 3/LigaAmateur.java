class LigaAmateur extends FutbolAmateur {
    String nombreLiga;
    int equipos;
    String region;

    public LigaAmateur(String nombre, int jugadores, String tipo,
                       int duracion, String superficie, String arbitraje,
                       String nombreLiga, int equipos, String region) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje);
        this.nombreLiga = nombreLiga;
        this.equipos = equipos;
        this.region = region;
    }
}