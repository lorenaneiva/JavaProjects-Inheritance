public class Main {
    public static void main(String[] args) {
        
        Pessoa p1 = new Pessoa("João Silva", "Rua das Flores, 123", "91 98877-6655");
        System.out.println("Pessoa:");
        System.out.println("Nome: " + p1.getName());
        System.out.println("Endereço: " + p1.getAddress());
        System.out.println("Telefone: " + p1.getTel());
        System.out.println("-----------------------------");

        Pessoa p2 = new Pessoa();
        p2.setName("Maria Oliveira");
        p2.setAddress("Av. Independência, 456");
        p2.setTel("91 97766-5544");
        System.out.println("Pessoa 2:");
        System.out.println("Nome: " + p2.getName());
        System.out.println("Endereço: " + p2.getAddress());
        System.out.println("Telefone: " + p2.getTel());
        System.out.println("-----------------------------");

        Fornecedor f1 = new Fornecedor("Carlos Souza", "Trav. 14 de Março, 789", "91 96655-4433", 5000.0, 1200.0);
        System.out.println("Fornecedor:");
        System.out.println("Nome: " + f1.getName());
        System.out.println("Endereço: " + f1.getAddress());
        System.out.println("Telefone: " + f1.getTel());
        System.out.println("Crédito: " + f1.getCredit());
        System.out.println("Dívida: " + f1.getDebt());
        System.out.println("Saldo: " + f1.getBalance());
        System.out.println("-----------------------------");

        f1.setCredit(7000.0);
        f1.setDebt(2500.0);
        System.out.println("Fornecedor (após alteração):");
        System.out.println("Crédito: " + f1.getCredit());
        System.out.println("Dívida: " + f1.getDebt());
        System.out.println("Saldo: " + f1.getBalance());
    }
}
