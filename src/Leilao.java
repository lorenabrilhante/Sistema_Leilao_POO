import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Leilao { // atributos
    private int idLeilao;
    private String dataInicioLeilao;
    private String horaInicioLeilao;
    private String dataFimLeilao;
    private String horaFimLeilao;
    private String statusLeilao;

    public Leilao(int idLeilao, String dataInicioLeilao, String horaInicioLeilao,
            String dataFimLeilao, String horaFimLeilao, String statusLeilao) { // construtor
        this.idLeilao = idLeilao;
        this.dataInicioLeilao = dataInicioLeilao;
        this.horaInicioLeilao = horaInicioLeilao;
        this.dataFimLeilao = dataFimLeilao;
        this.horaFimLeilao = horaFimLeilao;
        this.statusLeilao = statusLeilao;
    }

    // getters e setters
    public int getIdLeilao() {
        return idLeilao;
    }

    public void setIdLeilao(int idLeilao) {
        this.idLeilao = idLeilao;
    }

    public String getDataInicioLeilao() {
        return dataInicioLeilao;
    }

    public void setDataInicioLeilao(String dataInicioLeilao) {
        this.dataInicioLeilao = dataInicioLeilao;
    }

    public String getHoraInicioLeilao() {
        return horaInicioLeilao;
    }

    public void setHoraInicioLeilao(String horaInicioLeilao) {
        this.horaInicioLeilao = horaInicioLeilao;
    }

    public String getDataFimLeilao() {
        return dataFimLeilao;
    }

    public void setDataFimLeilao(String dataFimLeilao) {
        this.dataFimLeilao = dataFimLeilao;
    }

    public String getHoraFimLeilao() {
        return horaFimLeilao;
    }

    public void setHoraFimLeilao(String horaFimLeilao) {
        this.horaFimLeilao = horaFimLeilao;
    }

    public String getStatusLeilao() {
        return statusLeilao;
    }

    public void setStatusLeilao(String statusLeilao) {
        this.statusLeilao = statusLeilao;
    }
    // fim dos getters e setters

    public Boolean registrarLeilao() { // salvar no arquivo leiloes.txt
        try { // exceção verificada para tratar erro de escrita em arquivo
            FileWriter fw = new FileWriter("leiloes.txt", true);

            fw.write(
                    this.idLeilao + ";" +
                    this.dataInicioLeilao + ";" +
                    this.horaInicioLeilao + ";" +
                    this.dataFimLeilao + ";" +
                    this.horaFimLeilao + ";" +
                    this.statusLeilao + "\n");

            fw.close();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public ArrayList<Leilao> listarLeiloes() { // abrir leiloes.txt, ler linha por linha, criar objetos leilao e
                                               // adicionar na arraylist, retornar
        ArrayList<Leilao> lista = new ArrayList<>();

        try {
            FileReader fr = new FileReader("leiloes.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha = "";

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");

                int id = Integer.parseInt(dados[0]);
                String dataInicio = dados[1];
                String horaInicio = dados[2];
                String dataFim = dados[3];
                String horaFim = dados[4];
                String status = dados[5];

                Leilao l = new Leilao(id, dataInicio, horaInicio, dataFim, horaFim, status);
                lista.add(l);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo de leilões.");
        }

        return lista;
    }

    public Leilao consultarLeilao(int idBusca) { 
        ArrayList<Leilao> lista = listarLeiloes();

        for (Leilao l : lista) {
            if (l.getIdLeilao() == idBusca) {
                return l;
            }
        }

        return null;
    }

    public Boolean iniciarLeilao() {
        DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        this.dataInicioLeilao = LocalDate.now().toString();
        this.horaInicioLeilao = LocalTime.now().format(fmtHora);
        this.statusLeilao = "Agendado";

        return atualizarArquivo();
    }

    public Boolean finalizarLeilao() {
        DateTimeFormatter fmtHora = DateTimeFormatter.ofPattern("HH:mm:ss");

        this.dataFimLeilao = LocalDate.now().toString();
        this.horaFimLeilao = LocalTime.now().format(fmtHora);
        this.statusLeilao = "Finalizado";
        return atualizarArquivo();
    }

    private Boolean atualizarArquivo() {

        try {
            ArrayList<Leilao> lista = listarLeiloes();
            FileWriter fw = new FileWriter("leiloes.txt");

            for (Leilao l : lista) { // percorrer a lista
                if (l.getIdLeilao() == this.idLeilao) { // grava o leilão com os dados atualizados
                    fw.write(
                            this.idLeilao + ";" +
                                    this.dataInicioLeilao + ";" +
                                    this.horaInicioLeilao + ";" +
                                    this.dataFimLeilao + ";" +
                                    this.horaFimLeilao + ";" +
                                    this.statusLeilao + "\n");
                } else {
                    fw.write( // leilao normal
                            l.getIdLeilao() + ";" +
                                    l.getDataInicioLeilao() + ";" +
                                    l.getHoraInicioLeilao() + ";" +
                                    l.getDataFimLeilao() + ";" +
                                    l.getHoraFimLeilao() + ";" +
                                    l.getStatusLeilao() + "\n");
                }
            }

            fw.close();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public void mostrarDadosLeilao() {
        System.out.println("ID do Leilão: " + idLeilao);
        System.out.println("Data de Início do Leilão: " + dataInicioLeilao);
        System.out.println("Hora de Início do Leilão: " + horaInicioLeilao);
        System.out.println("Data de Fim do Leilão: " + dataFimLeilao);
        System.out.println("Hora de Fim do Leilão: " + horaFimLeilao);
        System.out.println("Status do Leilão: " + statusLeilao);
    }
}