package exercicio003;

public class Main {
    public static void main(String[] args) {
        Imprimivel relatorio = new Relatorio("Vendas de Agosto", "Total de vendas: 150 unidades");
        Imprimivel recibo = new Recibo("Pedro Bryk", 250.75);

        relatorio.imprimir();
        System.out.println();
        recibo.imprimir();
    }
}
