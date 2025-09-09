class Circulo implements FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        double pi = 3.14; // valor aproximado
        return pi * raio * raio;
    }
}