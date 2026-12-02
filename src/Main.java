import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Figura> figuras = new ArrayList<>();

        // TODO A: Agregar instancias de las 4 subclases a List<Figura>
        figuras.add(new Circulo("Azul", 4.0));
        figuras.add(new Rectangulo("Verde", 5.0, 3.0));
        figuras.add(new Triangulo("Rojo", 4.0, 3.0, 3.0, 4.0, 5.0));
        figuras.add(new Cuadrado("Amarillo", 6.0));

        // TODO B y TODO C: Recorrer en un único ciclo, sumar área/perímetro y hallar mayor área
        double totalArea = 0.0;
        double totalPerimetro = 0.0;
        Figura mayorAreaFigura = null;

        for (Figura f : figuras) {
            f.mostrarFicha();
            System.out.println();

            double area = f.calcularArea();
            double perimetro = f.calcularPerimetro();

            totalArea += area;
            totalPerimetro += perimetro;

            if (mayorAreaFigura == null || area > mayorAreaFigura.calcularArea()) {
                mayorAreaFigura = f;
            }
        }

        System.out.println("--- Resultados Generales ---");
        System.out.printf("Total de figuras : %d%n", figuras.size());
        System.out.printf("Área total       : %.2f%n", totalArea);
        System.out.printf("Perímetro total  : %.2f%n", totalPerimetro);

        if (mayorAreaFigura != null) {
            System.out.printf("Mayor área       : %s (%s) con %.2f%n",
                    mayorAreaFigura.getNombre(),
                    mayorAreaFigura.getColor(),
                    mayorAreaFigura.calcularArea());
        }
    }
}