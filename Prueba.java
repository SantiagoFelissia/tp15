package formas;

public class Prueba {
    public static void main(String[] args) {

        Figura[] figuras = new Figura[] {
            new Circulo(5),
            new Rectangulo(4, 6),
            new TrianguloEquilatero(3)
        };

        for (Figura f : figuras) {
            f.mostrarInformacion();
        }
    }
}
