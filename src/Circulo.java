/**
 * Plantilla de subclase concreta Circulo.
 */
public class Circulo extends Figura {
    private double radio;

    public Circulo(String color, double radio) {
        super("Círculo", color);
        // TODO 1: Validar que radio > 0 (si no, lanzar IllegalArgumentException)
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser mayor que 0.");
        }
        this.radio = radio;
    }

    public double getRadio() {
        return radio;
    }

    @Override
    public double calcularArea() {
        // TODO 2: Retornar el área del círculo (Math.PI * radio * radio)
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        // TODO 3: Retornar el perímetro del círculo (2 * Math.PI * radio)
        return 2 * Math.PI * radio;
    }
}