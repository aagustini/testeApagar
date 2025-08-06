public class Circulo {

    // nao guardo mais as coordenadas do centro
    //private double centroX;
    //private double centroY;

    private Ponto centro;
    private double raio;

    final double valor;

    public Circulo(double umX, double umY, double umRaio) {
        //this.centroX = umX;
        //this.centroY = umY;

        centro = new Ponto(umX, umY);
        this.raio = umRaio ;
        valor = 5;
    }

    public Circulo() {
        centro = new Ponto(0, 0);
        this.raio = 1;
        valor = 7;
    }

    public void mover(double novoX, double novoY) {
        // centro = new Ponto(novoX, novoY);
        centro.mover(novoX, novoY);
    }

    public void zoom(double fator) {
        final double teste;
        teste = 7;
   
        raio = raio * fator;
    }

    public double area() {
        return Math.PI * raio * raio; // Math.pow(raio, 2)
    }

    public String toString() {
        return String.format("%s raio: %.2f", 
                                centro.toString(), raio);
    }
}