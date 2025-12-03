import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

public class Participante { // atributos
    private int idParticipante;
    private String nomeParticipante;
    private String loginParticipante;
    private String senhaParticipante;
    private String emailParticipante;
    private String enderecoParticipante;
    private String telefoneParticipante;

    public Participante(int idParticipante, String nomeParticipante, String loginParticipante,
            String senhaParticipante, String emailParticipante,
            String enderecoParticipante, String telefoneParticipante) { // construtor
        this.idParticipante = idParticipante;
        this.nomeParticipante = nomeParticipante;
        this.loginParticipante = loginParticipante;
        this.senhaParticipante = senhaParticipante;
        this.emailParticipante = emailParticipante;
        this.enderecoParticipante = enderecoParticipante;
        this.telefoneParticipante = telefoneParticipante;
    }

    // getters e setters
    public int getIdParticipante() { 
        return idParticipante;
    }

    public void setIdParticipante(int idParticipante) {
        this.idParticipante = idParticipante;
    }

    public String getNomeParticipante() {
        return nomeParticipante;
    }

    public void setNomeParticipante(String nomeParticipante) {
        this.nomeParticipante = nomeParticipante;
    }

    public String getLoginParticipante() {
        return loginParticipante;
    }

    public void setLoginParticipante(String loginParticipante) {
        this.loginParticipante = loginParticipante;
    }

    public String getSenhaParticipante() {
        return senhaParticipante;
    }

    public void setSenhaParticipante(String senhaParticipante) {
        this.senhaParticipante = senhaParticipante;
    }

    public String getEmailParticipante() {
        return emailParticipante;
    }

    public void setEmailParticipante(String emailParticipante) {
        this.emailParticipante = emailParticipante;
    }

    public String getEnderecoParticipante() {
        return enderecoParticipante;
    }

    public void setEnderecoParticipante(String enderecoParticipante) {
        this.enderecoParticipante = enderecoParticipante;
    }

    public String getTelefoneParticipante() {
        return telefoneParticipante;
    }

    public void setTelefoneParticipante(String telefoneParticipante) {
        this.telefoneParticipante = telefoneParticipante;
    }
    // fim dos getters e setters

    public Participante loginParticipante(String loginDigitado, String senhaDigitada) {
        try {
            FileReader fr = new FileReader("participantes.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha = "";

            while ((linha = br.readLine()) != null) { // percorrer a prox linha do arquivo
                String[] dados = linha.split(";");

                String login = dados[2];
                String senha = dados[3];

                if (login.equals(loginDigitado) && senha.equals(senhaDigitada)) { // verificar login e senha

                    int id = Integer.parseInt(dados[0]);
                    String nome = dados[1];
                    String email = dados[4];
                    String endereco = dados[5];
                    String telefone = dados[6];

                    br.close(); 
                    fr.close(); 
                    
                    return new Participante(id, nome, login, senha, email, endereco, telefone);
                }
            }

            br.close(); 
            fr.close(); 

        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo de participantes.");
        }
            return null; // caso login n for encontrado
    }

    public Boolean registrarParticipante() { // 
        try { // tentativa de execução do código
            FileWriter fw = new FileWriter("participantes.txt", true);

            fw.write(
                    this.idParticipante + ";" +
                    this.nomeParticipante + ";" +
                    this.loginParticipante + ";" +
                    this.senhaParticipante + ";" +
                    this.emailParticipante + ";" +
                    this.enderecoParticipante + ";" +
                    this.telefoneParticipante + "\n");

            fw.close();
            return true;

        } catch (IOException e) { // caso dê erros relacionados ao arquivo
            return false;
        }
    }

    public ArrayList<Participante> listarParticipantes() {
        ArrayList<Participante> lista = new ArrayList<>();

        try {
            FileReader fr = new FileReader("participantes.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha = "";

            while((linha = br.readLine()) != null) { // percorrer a prox linha do arquivo
                String[] dados = linha.split(";");

                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String login = dados[2];
                String senha = dados[3];
                String email = dados[4];
                String endereco = dados[5];
                String telefone = dados[6];

                Participante p = new Participante(id, nome, login, senha, email, endereco, telefone);
                lista.add(p);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo de participantes.");
        }

        return lista;
    }

    public void mostrarDadosParticipante() {
        System.out.println("ID: " + idParticipante);
        System.out.println("Nome: " + nomeParticipante);
        System.out.println("Login: " + loginParticipante);
        System.out.println("Email: " + emailParticipante);
        System.out.println("Endereço: " + enderecoParticipante);
        System.out.println("Telefone: " + telefoneParticipante);
    }
}