package formas;

public class MainFormas {
    public static void main(String[] args) {
        Circulo circulo = new Circulo("Vermelho", 5.0);
        Retangulo retangulo = new Retangulo("Azul", 4.0, 6.0);
        
        circulo.desenhar();
        retangulo.desenhar();
        
        System.out.println("\nCores:");
        System.out.println("Círculo: " + circulo.getCor());
        System.out.println("Retângulo: " + retangulo.getCor());
    }
}