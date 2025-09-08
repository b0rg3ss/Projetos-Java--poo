public class Main {
    public static void main(String[] args){
        ContaBancaria cb = new ContaBancaria(4178671, 359.80);

        cb.depositar(1000.99);
        cb.sacar(100.50);
        System.out.println("Saldo da conta: R$ " + cb.getSaldo());

    }
}
