public class Main {
        public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        Pessoa p2 = new Pessoa();

        p1.nome = "Borges";
        p1.idade = 18;    
        p2.nome = "João";
        p2.idade = 15; 

        System.out.println("O nome da pessoa 1 é : " + p1.nome + ", e a sua idade é de " + p1.idade + " anos");
        System.out.println("O nome da pessoa 2 é : " + p2.nome + ", e sua idade é de " + p2.idade + " anos.");
        
    }
    
}
