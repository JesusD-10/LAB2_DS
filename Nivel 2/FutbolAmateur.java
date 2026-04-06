class FutbolAmateur extends Deporte {
    int duracion;
    String superficie;
    String arbitraje;

    public FutbolAmateur(String nombre, int jugadores, String tipo,
                         int duracion, String superficie, String arbitraje) {
        super(nombre, jugadores, tipo);
        this.duracion = duracion;
        this.superficie = superficie;
        this.arbitraje = arbitraje;
    }
}