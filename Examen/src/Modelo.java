import java.text.DecimalFormat;
abstract class Vehiculo {
    protected String nombre;
    protected String modelo;
    protected String color;
    protected String marca;
    protected int capacidad;
    protected double velocidadMax;
    protected int anio;
    protected double precio;

    public Vehiculo(String nombre, String modelo, String color, String marca,
                    int capacidad, double velocidadMax, int anio, double precio) {
        this.nombre = nombre;
        this.modelo = modelo;
        this.color = color;
        this.marca = marca;
        this.capacidad = capacidad;
        this.velocidadMax = velocidadMax;
        this.anio = anio;
        this.precio = precio;
    }

    public abstract String getTipo();
    public abstract String getUnidadVelocidad();

    public String getDescripcion() {
        DecimalFormat df = new DecimalFormat("#,##0.00");
        return "Vehículo: " + nombre + " (" + getTipo() + ")\n" +
                "Marca: " + marca + "\n" +
                "Modelo: " + modelo + " (" + anio + ")\n" +
                "Color: " + color + "\n" +
                "Capacidad: " + capacidad + " personas\n" +
                "Velocidad máxima: " + velocidadMax + " " + getUnidadVelocidad() + "\n" +
                "Precio: $" + df.format(precio) + " USD";
    }

    public String getNombre() { return nombre; }
}

// Clases concretas
class Avion extends Vehiculo {
    private double alturaMax; // metros

    public Avion(String nombre, String modelo, String color, String marca,
                 int capacidad, double velocidadMax, int anio, double precio) {
        super(nombre, modelo, color, marca, capacidad, velocidadMax, anio, precio);
        this.alturaMax = 10000 + (Math.random() * 5000); // Entre 10000-15000m
    }

    @Override public String getTipo() { return "Avión"; }
    @Override public String getUnidadVelocidad() { return "km/h"; }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() +
                "\nAltura máxima de vuelo: " + String.format("%.0f", alturaMax) + " metros";
    }
}

class Barco extends Vehiculo {
    private double eslora; // metros

    public Barco(String nombre, String modelo, String color, String marca,
                 int capacidad, double velocidadMax, int anio, double precio) {
        super(nombre, modelo, color, marca, capacidad, velocidadMax, anio, precio);
        this.eslora = 10 + (Math.random() * 40); // Entre 10-50m
    }

    @Override public String getTipo() { return "Barco"; }
    @Override public String getUnidadVelocidad() { return "nudos"; }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() +
                "\nEslora: " + String.format("%.1f", eslora) + " metros";
    }
}

class Carro extends Vehiculo {
    private String tipoCombustible;

    public Carro(String nombre, String modelo, String color, String marca,
                 int capacidad, double velocidadMax, int anio, double precio) {
        super(nombre, modelo, color, marca, capacidad, velocidadMax, anio, precio);
        String[] combustibles = {"Gasolina", "Diésel", "Eléctrico", "Híbrido"};
        this.tipoCombustible = combustibles[(int) (Math.random() * combustibles.length)];
    }

    @Override
    public String getTipo() {
        return "Carro";
    }

    @Override
    public String getUnidadVelocidad() {
        return "km/h";
    }

}