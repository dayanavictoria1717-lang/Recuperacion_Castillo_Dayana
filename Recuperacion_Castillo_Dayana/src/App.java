import bibliotecas.Matematicas;

public class App {
    public static void main(String[] args) {
        System.out.println("Suma: " + Matematicas.sumar(4, 5));
        System.out.println("Resta: " + Matematicas.restar(9, 5));
        System.out.println("Multiplicación: " + Matematicas.multiplicar(10, 5));
        System.out.println("División: " + Matematicas.dividir(10, 5));
        System.out.println("Potencia: " + Matematicas.potencia(2, 3));
        System.out.println("Raíz: " + Matematicas.raiz(25));
    }
}