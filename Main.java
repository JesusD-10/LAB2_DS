public class Main {
    public static void main(String[] args) {

        System.out.println("===== JUGADORES PROFESIONALES =====");
        JugadorPro[] jugadoresPro = new JugadorPro[2];

        jugadoresPro[0] = new JugadorPro(
                "Futbol", 11, "Equipo",
                90, "Adidas", "FIFA",
                "Barcelona", "España", 1899,
                "Messi", 36, "Delantero"
        );

        jugadoresPro[1] = new JugadorPro(
                "Futbol", 11, "Equipo",
                90, "Nike", "FIFA",
                "Real Madrid", "España", 1902,
                "Vinicius", 23, "Extremo"
        );

        for (JugadorPro j : jugadoresPro) {
            j.mostrar();
        }

        // --------------------------------------------------

        System.out.println("\n===== ESTADIOS PROFESIONALES =====");
        EstadioPro[] estadios = new EstadioPro[1];

        estadios[0] = new EstadioPro(
                "Futbol", 11, "Equipo",
                90, "Adidas", "FIFA",
                "Barcelona", "España", 1899,
                "Camp Nou", 99000, "Barcelona"
        );

        for (EstadioPro e : estadios) {
            e.mostrar();
        }

        // --------------------------------------------------

        System.out.println("\n===== JUGADORES AMATEUR =====");
        JugadorAmateur[] jugadoresAmateur = new JugadorAmateur[1];

        jugadoresAmateur[0] = new JugadorAmateur(
                "Futbol", 11, "Barrio",
                80, "Césped", "Básico",
                "Los Tigres", "Surco", 10,
                "Carlos", 20, "Mediocampista"
        );

        for (JugadorAmateur j : jugadoresAmateur) {
            j.mostrar();
        }

        // --------------------------------------------------

        System.out.println("\n===== ARBITROS AMATEUR =====");
        ArbitroAmateur[] arbitros = new ArbitroAmateur[1];

        arbitros[0] = new ArbitroAmateur(
                "Futbol", 11, "Barrio",
                80, "Tierra", "Manual",
                "Liga Sur", 8, "Lima",
                "Pedro", 35, "Intermedio"
        );

        for (ArbitroAmateur a : arbitros) {
            a.mostrar();
        }
    }
}