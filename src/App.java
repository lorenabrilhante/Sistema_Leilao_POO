import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opc = 0; // controlar o fluxo do menu principal

        while (opc != 5) {

            System.out.println("\n✮⋆˙ Bem-vindo(a) ao Sistema de Leilões LB! ✮⋆˙");
            System.out.println("Escolha uma opção do menu para começar:\n");

            System.out.println("1 - Participantes   👥");
            System.out.println("2 - Leilões         🤝");
            System.out.println("3 - Itens de Leilão 📜");
            System.out.println("4 - Lances          🪙");
            System.out.println("5 - Sair            👋");

            System.out.print("Opção: ");
            opc = Integer.parseInt(sc.nextLine());

            switch (opc) { 
                case 1:
                    menuParticipante(sc);
                    break;
                case 2:
                    menuLeilao(sc);
                    break;
                case 3:
                    menuItem(sc);
                    break;
                case 4:
                    menuLance(sc);
                    break;
                case 5:
                    System.out.println("\n✧ Obrigada por participar dos nossos leilões ✧");
                    System.out.println("Que seus dias sejam sempre arrematados com boas surpresas 💗");
                    break;
                default:
                    System.out.println("Opção inválida ❌");
            }
        }

        sc.close();
    }

    /* ୨ৎ･･⋆｡ MENU DE PARTICIPANTES 👥 ｡⋆･･୨ৎ */

    public static void menuParticipante(Scanner sc) {

        int op = 0; // controlar o fluxo do menu secundário

        while (op != 4) {

            System.out.println("\n୨ৎ･･⋆｡ Menu de Participantes 👥 ｡⋆･･୨ৎ");
            System.out.println("Escolha uma ação:\n");

            System.out.println("1 - Registrar Participante ✍️");
            System.out.println("2 - Listar Participantes 📋");
            System.out.println("3 - Login 🔐");
            System.out.println("4 - Voltar ↩️");

            System.out.print("Opção: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    registrarParticipante(sc);
                    break;
                case 2:
                    listarParticipantes();
                    break;
                case 3:
                    loginParticipante(sc);
                    break;
                case 4:
                    System.out.println("Voltando ↩️");
                    break;
                default:
                    System.out.println("Opção inválida ❌");
            }
        }
    }

    public static void registrarParticipante(Scanner sc) {

        System.out.println("\n୨ৎ･･⋆｡ Cadastro de Participante ✍️ ｡⋆･･୨ৎ");

        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Endereço: ");
        String endereco = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        Participante p = new Participante(id, nome, login, senha, email, endereco, telefone);

        if (p.registrarParticipante()) {
            System.out.println("Participante registrado com sucesso ✨");
        } else {
            System.out.println("Erro ao registrar ❌");
        }
    }

    public static void listarParticipantes() {
        System.out.println("\n📋 Lista de Participantes:");
        Participante aux = new Participante(0, null, null, null, null, null, null);

        for (Participante p : aux.listarParticipantes()) {
            System.out.println("-------------------------");
            p.mostrarDadosParticipante();
        }
    }

    public static void loginParticipante(Scanner sc) {

        System.out.println("\n🔐 Login de Participante");

        System.out.print("Login: ");
        String login = sc.nextLine();

        System.out.print("Senha: ");
        String senha = sc.nextLine();

        Participante aux = new Participante(0, null, null, null, null, null, null);
        Participante logado = aux.loginParticipante(login, senha);

        if (logado != null) {
            System.out.println("Login realizado com sucesso ✨");
            logado.mostrarDadosParticipante();
        } else {
            System.out.println("Login ou senha incorretos ❌");
        }
    }

    /* ୨ৎ･･⋆｡ MENU DE LEILÕES 🤝 ｡⋆･･୨ৎ */

    public static void menuLeilao(Scanner sc) {

        int op = 0; // controlar o fluxo do menu secundário

        while (op != 6) {

            System.out.println("\n୨ৎ･･⋆｡ Menu de Leilões 🤝 ｡⋆･･୨ৎ");
            System.out.println("Escolha uma ação:\n");

            System.out.println("1 - Registrar Leilão 📝");
            System.out.println("2 - Listar Leilões 📋");
            System.out.println("3 - Consultar Leilão 🔍");
            System.out.println("4 - Iniciar Leilão ✨");
            System.out.println("5 - Finalizar Leilão 🏁");
            System.out.println("6 - Voltar ↩️");

            System.out.print("Opção: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    registrarLeilao(sc);
                    break;
                case 2:
                    listarLeiloes();
                    break;
                case 3:
                    consultarLeilao(sc);
                    break;
                case 4:
                    iniciarLeilaoMenu(sc);
                    break;
                case 5:
                    finalizarLeilaoMenu(sc);
                    break;
                case 6:
                    System.out.println("Voltando ↩️");
                    break;
                default:
                    System.out.println("Opção inválida ❌");
            }
        }
    }

    public static void registrarLeilao(Scanner sc) {

        System.out.println("\n📝 Cadastro de Leilão");

        System.out.print("ID do Leilão: ");
        int id = Integer.parseInt(sc.nextLine());

        Leilao l = new Leilao(id, null, null, null, null, "Registrado");

        if (l.registrarLeilao()) {
            System.out.println("Leilão registrado com sucesso ✨");
        } else {
            System.out.println("Erro ao registrar ❌");
        }
    }

    public static void listarLeiloes() {

        System.out.println("\n📋 Lista de Leilões:");

        Leilao aux = new Leilao(0, null, null, null, null, null);

        for (Leilao l : aux.listarLeiloes()) {
            System.out.println("-------------------------");
            l.mostrarDadosLeilao();
        }
    }

    public static void consultarLeilao(Scanner sc) {

        System.out.print("\n🔍 ID do Leilão: ");
        int id = Integer.parseInt(sc.nextLine());

        Leilao aux = new Leilao(0, null, null, null, null, null);
        Leilao l = aux.consultarLeilao(id);

        if (l != null) {
            l.mostrarDadosLeilao();
        } else {
            System.out.println("Leilão não encontrado ❌");
        }
    }

    public static void iniciarLeilaoMenu(Scanner sc) {

        System.out.print("\n✨ ID do Leilão para iniciar: ");
        int id = Integer.parseInt(sc.nextLine());

        Leilao aux = new Leilao(0, null, null, null, null, null);
        Leilao l = aux.consultarLeilao(id);

        if (l != null) {
            if (l.iniciarLeilao()) {
                System.out.println("Leilão iniciado com sucesso ✨");
            } else {
                System.out.println("Erro ao iniciar ❌");
            }
        } else {
            System.out.println("Leilão não encontrado ❌");
        }
    }

    public static void finalizarLeilaoMenu(Scanner sc) {

        System.out.print("\n🏁 ID do Leilão para finalizar: ");
        int id = Integer.parseInt(sc.nextLine());

        Leilao aux = new Leilao(0, null, null, null, null, null);
        Leilao l = aux.consultarLeilao(id);

        if (l != null) {
            if (l.finalizarLeilao()) {
                System.out.println("Leilão finalizado com sucesso ✨");
            } else {
                System.out.println("Erro ao finalizar ❌");
            }
        } else {
            System.out.println("Leilão não encontrado ❌");
        }
    }

    /* ୨ৎ･･⋆｡ MENU DE ITENS DE LEILÃO 📜 ｡⋆･･୨ৎ */

    public static void menuItem(Scanner sc) {

        int op = 0; // controlar o fluxo do menu secundário

        while (op != 4) {

            System.out.println("\n୨ৎ･･⋆｡ Menu de Itens de Leilão 📜 ｡⋆･･୨ৎ");
            System.out.println("Escolha uma ação:\n");

            System.out.println("1 - Registrar Item 📝");
            System.out.println("2 - Listar Itens 📋");
            System.out.println("3 - Consultar Item 🔍");
            System.out.println("4 - Voltar ↩️");

            System.out.print("Opção: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    registrarItem(sc);
                    break;
                case 2:
                    listarItens();
                    break;
                case 3:
                    consultarItem(sc);
                    break;
                case 4:
                    System.out.println("Voltando ↩️");
                    break;
                default:
                    System.out.println("Opção inválida ❌");
            }
        }
    }

    public static void registrarItem(Scanner sc) {

        System.out.println("\n📝 Cadastro de Item");

        System.out.print("ID do Item: ");
        int idItem = Integer.parseInt(sc.nextLine());

        System.out.print("Descrição: ");
        String desc = sc.nextLine();

        System.out.print("ID do Leilão: ");
        int idLeilao = Integer.parseInt(sc.nextLine());

        System.out.print("Lance mínimo do item: ");
        Double lanceMinimo = Double.parseDouble(sc.nextLine());

        Leilao aux = new Leilao(0, null, null, null, null, null);
        Leilao leilaoObj = aux.consultarLeilao(idLeilao);

        ItemLeilao item = new ItemLeilao(idItem, leilaoObj, desc, lanceMinimo, false, null);

        if (item.registrarItem()) {
            System.out.println("Item registrado com sucesso ✨");
        } else {
            System.out.println("Erro ao registrar ❌");
        }
    }

    public static void listarItens() {

        System.out.println("\n📋 Lista de Itens:");

        ItemLeilao aux = new ItemLeilao(0, null, null, 0.0, false, null);

        for (ItemLeilao item : aux.listarItens()) {
            System.out.println("-------------------------");
            item.mostrarItensLeilao();
        }
    }

    public static void consultarItem(Scanner sc) {

        System.out.print("\n🔍 ID do Item: ");
        int id = Integer.parseInt(sc.nextLine());

        ItemLeilao aux = new ItemLeilao(0, null, null, 0.0, false, null);
        ItemLeilao item = aux.consultarItem(id);

        if (item != null) {
            item.mostrarItensLeilao();
        } else {
            System.out.println("Item não encontrado ❌");
        }
    }

    /* ୨ৎ･･⋆｡ MENU DE LANCES 🪙 ｡⋆･･୨ৎ */

    public static void menuLance(Scanner sc) {

        int op = 0; // controlar o fluxo do menu secundário

        while (op != 5) {

            System.out.println("\n୨ৎ･･⋆｡ Menu de Lances 🪙 ｡⋆･･୨ৎ");
            System.out.println("Escolha uma ação:\n");

            System.out.println("1 - Registrar Lance 📝");
            System.out.println("2 - Listar Lances 📋");
            System.out.println("3 - Consultar Lance 🔍");
            System.out.println("4 - Arrematar Item 🏆");
            System.out.println("5 - Voltar ↩️");

            System.out.print("Opção: ");
            op = Integer.parseInt(sc.nextLine());

            switch (op) {
                case 1:
                    registrarLance(sc);
                    break;
                case 2:
                    listarLances();
                    break;
                case 3:
                    consultarLance(sc);
                    break;
                case 4:
                    arrematarItemMenu(sc);
                    break;
                case 5:
                    System.out.println("Voltar ↩️");
                    break;
                default:
                    System.out.println("Opção inválida ❌");
            }
        }
    }

    public static void registrarLance(Scanner sc) {

        System.out.println("\n📝 Cadastro de Lance");

        System.out.print("ID do Lance: ");
        int idL = Integer.parseInt(sc.nextLine());

        System.out.print("ID do Participante: ");
        int idP = Integer.parseInt(sc.nextLine());

        System.out.print("ID do Item: ");
        int idI = Integer.parseInt(sc.nextLine());

        Participante auxP = new Participante(0, null, null, null, null, null, null);
        Participante p = null;
        for (Participante part : auxP.listarParticipantes()) {
            if (part.getIdParticipante() == idP) {
                p = part;
                break;
            }
        }

        ItemLeilao auxItem = new ItemLeilao(0, null, null, 0.0, false, null);
        ItemLeilao item = null;
        for (ItemLeilao it : auxItem.listarItens()) {
            if (it.getIdItem() == idI) {
                item = it;
                break;
            }
        }

        System.out.print("Valor do Lance: ");
        double valor = Double.parseDouble(sc.nextLine());

        Lance l = new Lance(idL, p, item, valor, LocalDate.now(), LocalTime.now().withNano(0));

        if (l.registrarLance()) {
            System.out.println("Lance registrado com sucesso ✨");
        } else {
            System.out.println("Erro ao registrar ❌");
        }
    }

    public static void listarLances() {

        System.out.println("\n📋 Lista de Lances:");

        Lance aux = new Lance(0, null, null, 0.0, null, null);

        for (Lance l : aux.listarLances()) {
            System.out.println("-------------------------");
            l.mostrarDadosLance();
        }
    }

    public static void consultarLance(Scanner sc) {

        System.out.print("\n🔍 ID do Lance: ");
        int id = Integer.parseInt(sc.nextLine());

        Lance aux = new Lance(0, null, null, 0.0, null, null);
        Lance l = aux.consultarLance(id);

        if (l != null) {
            l.mostrarDadosLance();
        } else {
            System.out.println("Lance não encontrado ❌");
        }
    }

    public static void arrematarItemMenu(Scanner sc) {

        System.out.print("\n🏆 ID do Item: ");
        int idItem = Integer.parseInt(sc.nextLine());

        System.out.print("ID do Lance vencedor: ");
        int idLance = Integer.parseInt(sc.nextLine());

        ItemLeilao auxItem = new ItemLeilao(0, null, null, 0.0, false, null);
        ItemLeilao item = auxItem.consultarItem(idItem);

        Lance auxL = new Lance(0, null, null, 0.0, null, null);
        Lance vencedor = auxL.consultarLance(idLance);

        if (item == null) {
            System.out.println("Item não encontrado ❌");
            return;
        }

        if (vencedor == null) {
            System.out.println("Lance não encontrado ❌");
            return;
        }

        if (item.arrematarItem(vencedor)) {
            System.out.println("Item arrematado com sucesso 🏆✨");
        } else {
            System.out.println("Erro ao arrematar item ❌");
        }
    }
}