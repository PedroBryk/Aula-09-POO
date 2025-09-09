package exercicio002;

public class Main {
    public static void main(String[] args) {
        Autenticavel usuario = new Usuario("Pedro", "1234");
        Autenticavel admin = new Administrador("admin", "admin123");

        System.out.println("Usuário autenticado? " + usuario.autenticar("1234"));       // true
        System.out.println("Administrador autenticado? " + admin.autenticar("errado")); // false
    }
}

