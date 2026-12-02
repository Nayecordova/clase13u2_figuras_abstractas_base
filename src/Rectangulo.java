/**
 * Plantilla de subclase concreta Rectangulo.
 */
public class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(String color, double base, double altura) {
        super("Rectángulo", color);
        // TODO 1: Validar que base > 0 y altura > 0
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("La base y la altura deben ser mayores que 0.");
        }
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        // TODO 2: Retornar base * altura
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        // TODO 3: Retornar 2 * (base + altura)
        return 2 * (base + altura);
    }
}
