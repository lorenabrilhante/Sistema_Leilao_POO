import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;  
import java.time.LocalTime;
import java.util.ArrayList;

public class Lance { // atributos
    private int idLance;
    private Participante participante; //relacionamento entre classes
    private ItemLeilao itemLeilao; // relacionamento entre classes
    private Double valorLance;
    private LocalDate dataLance;
    private LocalTime horaLance;

    public Lance(int idLance, Participante participante, ItemLeilao itemLeilao, Double valorLance, 
                LocalDate dataLance, LocalTime horaLance){ // construtor
        this.idLance = idLance;
        this.participante = participante; 
        this.itemLeilao = itemLeilao;
        this.valorLance = valorLance;
        this.dataLance = dataLance;
        this.horaLance = horaLance;
    }

    // getters e setters
    public int getIdLance(){
        return idLance;
    }

    public void setIdLance(int idLance){
        this.idLance = idLance;
    }

    public Participante getParticipante(){
        return participante;
    }

    public void setParticipante(Participante participante){
        this.participante = participante;
    }

    public ItemLeilao getItemLeilao(){
        return itemLeilao;
    }

    public void setItemLeilao(ItemLeilao itemLeilao){
        this.itemLeilao = itemLeilao;
    }

    public Double getValorLance(){
        return valorLance;
    }

    public void setValorLance(Double valorLance){
        this.valorLance = valorLance;
    }

    public LocalDate getDataLance(){
        return dataLance;
    }

    public void setDataLance(LocalDate dataLance){
        this.dataLance = dataLance;
    }
// fim dos getters e setters

    public Boolean registrarLance() {
    try {
        FileWriter fw = new FileWriter("lances.txt", true);

        fw.write(
            this.idLance + ";" +
            this.getParticipante().getIdParticipante() + ";" +
            this.getItemLeilao().getIdItem() + ";" +
            this.valorLance + ";" +
            this.dataLance + ";" +
            this.horaLance + "\n"
        );

        fw.close();
        return true;

    } catch (IOException e) {
        return false;
    }
}

    public ArrayList<Lance> listarLances() {
    ArrayList<Lance> lista = new ArrayList<>();

    try {
        FileReader fr = new FileReader("lances.txt");
        BufferedReader br = new BufferedReader(fr);
        String linha;

        Participante auxP = new Participante(0, null, null, null, null, null, null);
        ItemLeilao auxItem = new ItemLeilao(0, null, null, 0.0, false, null);

        while ((linha = br.readLine()) != null) {

            String[] dados = linha.split(";");

            int idLance = Integer.parseInt(dados[0].trim());
            int idParticipante = Integer.parseInt(dados[1].trim());
            int idItem = Integer.parseInt(dados[2].trim());
            double valor = Double.parseDouble(dados[3].trim());
            LocalDate data = LocalDate.parse(dados[4].trim());
            LocalTime hora = LocalTime.parse(dados[5].trim()); 

            // participante
            Participante participanteObj = null;
            for (Participante p : auxP.listarParticipantes()) {
                if (p.getIdParticipante() == idParticipante) {
                    participanteObj = p;
                    break;
                }
            }

            // item
            ItemLeilao itemObj = null;
            for (ItemLeilao it : auxItem.listarItens()) {
                if (it.getIdItem() == idItem) {
                    itemObj = it;
                    break;
                }
            }

            Lance l = new Lance(idLance, participanteObj, itemObj, valor, data, hora);
            lista.add(l);
        }

        br.close();
        fr.close();

    } catch (IOException e) {
        System.out.println("Não foi possível ler o arquivo de lances.");
    }

    return lista;
}

     public Lance consultarLance(int idBusca) {
        ArrayList<Lance> lista = listarLances();

        for (Lance l : lista) {
            if (l.getIdLance() == idBusca) {
                return l;
            }
        }

        return null;
    }

    public void mostrarDadosLance(){
        System.out.println("ID do Lance: " + idLance);
        System.out.println("Participante: " + participante.getNomeParticipante());
        System.out.println("Item do Leilão: " + itemLeilao.getDescricaoItem());
        System.out.println("Valor do Lance: " + valorLance);
        System.out.println("Data do Lance: " + dataLance);
        System.out.println("Hora do Lance: " + horaLance);
    }
}