import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ItemLeilao { // Atributos
    private int idItem;
    private Leilao leilao;
    private String descricaoItem;
    private Double lanceMinimoItem;
    private Boolean itemArrematado;
    private Integer idLanceArrematante;

    public ItemLeilao(int idItem, Leilao leilao, String descricaoItem, Double lanceMinimoItem, Boolean itemArrematado,
                      Integer idLanceArrematante) { // Construtor
        this.idItem = idItem;
        this.leilao = leilao;
        this.descricaoItem = descricaoItem;
        this.lanceMinimoItem = lanceMinimoItem;
        this.itemArrematado = itemArrematado;
        this.idLanceArrematante = idLanceArrematante;
    }

    // getters e setters
    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public Leilao getLeilao() {
        return leilao;
    }

    public void setLeilao(Leilao leilao) {
        this.leilao = leilao;
    }

    public String getDescricaoItem() {
        return descricaoItem;
    }

    public void setDescricaoItem(String descricaoItem) {
        this.descricaoItem = descricaoItem;
    }

    public Double lanceMinimoItem() {
        return lanceMinimoItem;
    }

    public void setLanceMinimoItem(Double lanceMinimoItem) {
        this.lanceMinimoItem = lanceMinimoItem;
    }

    public Boolean getItemArrematado() {
        return itemArrematado;
    }

    public void setItemArrematado(Boolean itemArrematado) {
        this.itemArrematado = itemArrematado;
    }

    public Integer getIdLanceArrematante() {
        return idLanceArrematante;
    }

    public void setIdLanceArrematante(Integer idLanceArrematante) {
        this.idLanceArrematante = idLanceArrematante;
    }
    // fim dos getters e setters

    public Boolean registrarItem() {
        try {
            FileWriter fw = new FileWriter("itens.txt", true);

            fw.write(
                this.idItem + ";" +
                this.descricaoItem + ";" +
                (this.leilao != null ? this.leilao.getIdLeilao() : "0") + ";" +
                this.lanceMinimoItem + ";" +
                this.itemArrematado + ";" +
                (this.idLanceArrematante != null ? this.idLanceArrematante : 0) +
                "\n"
            );

            fw.close();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public ArrayList<ItemLeilao> listarItens() {
        ArrayList<ItemLeilao> listaItens = new ArrayList<>();

        try {
            FileReader fr = new FileReader("itens.txt");
            BufferedReader br = new BufferedReader(fr);

            String linha;

            Leilao auxLeilao = new Leilao(0, null, null, null, null, null);

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");

                int idItem = Integer.parseInt(dados[0]);
                String descricao = dados[1];

                int idLeilao = Integer.parseInt(dados[2]);
                double lanceMinimo = Double.parseDouble(dados[3]);

                boolean arrematado = Boolean.parseBoolean(dados[4]);

                String campo = dados[5].trim();
                int idLance = 0;

                if (!campo.equals("null") && !campo.equals("") && !campo.equals("Sem lance.")) {
                    idLance = Integer.parseInt(campo);
                }

                Leilao leilaoObj = auxLeilao.consultarLeilao(idLeilao);

                ItemLeilao item = new ItemLeilao(
                    idItem,
                    leilaoObj,
                    descricao,
                    lanceMinimo,
                    arrematado,
                    idLance
                );

                listaItens.add(item);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Não foi possível ler o arquivo de itens do leilão.");
        }

        return listaItens;
    }

    public ItemLeilao consultarItem(int idBusca) {
        for (ItemLeilao it : listarItens()) {
            if (it.getIdItem() == idBusca) {
                return it;
            }
        }
        return null;
    }

    public Boolean arrematarItem(Lance vencedor) {
        this.itemArrematado = true;
        this.idLanceArrematante = vencedor.getIdLance();
        return atualizarArquivo();
    }

    private Boolean atualizarArquivo() {
        try {
            ArrayList<ItemLeilao> lista = listarItens();
            FileWriter fw = new FileWriter("itens.txt");

            for (ItemLeilao it : lista) {

                if (it.getIdItem() == this.idItem) {
                    fw.write(
                        this.idItem + ";" +
                        this.descricaoItem + ";" +
                        this.leilao.getIdLeilao() + ";" +
                        this.lanceMinimoItem + ";" +
                        this.itemArrematado + ";" +
                        this.idLanceArrematante + "\n"
                    );
                } else {
                    fw.write(
                        it.getIdItem() + ";" +
                        it.getDescricaoItem() + ";" +
                        it.getLeilao().getIdLeilao() + ";" +
                        it.lanceMinimoItem() + ";" +
                        it.getItemArrematado() + ";" +
                        it.getIdLanceArrematante() + "\n"
                    );
                }
            }

            fw.close();
            return true;

        } catch (IOException e) {
            return false;
        }
    }

    public void mostrarItensLeilao() {
        System.out.println("ID do Item: " + idItem);
        System.out.println("Descrição do Item: " + descricaoItem);
        System.out.println("Lance Mínimo do Item: " + lanceMinimoItem);
        System.out.println("Item Arrematado: " + itemArrematado);
        System.out.println("Lance Arrematante: " + idLanceArrematante);
    }
}