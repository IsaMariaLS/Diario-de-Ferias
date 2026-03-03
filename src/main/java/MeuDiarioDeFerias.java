import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class MeuDiarioDeFerias {
    private ArrayList<AtividadeDeFerias> atividades;

    public MeuDiarioDeFerias(){
        this.atividades = new ArrayList<AtividadeDeFerias>();
    }

    public void adicionarAtividades(AtividadeDeFerias atividade){
        atividades.add(atividade);
    }
    public void pesquisarPorTag(String tagBuscada){

        if (atividades.isEmpty()){
            System.out.println("Erro: Diário vazio! Cadastre algo primeiro. ");
            return;
        }
        boolean encontrou = false;

        for (AtividadeDeFerias a : atividades){
            if (a.getTag().equalsIgnoreCase(tagBuscada)){
                System.out.println(a);
                encontrou = true;
            }
        }
        if (!encontrou){
            System.out.println("Nenhuma atividade encontrada com a tag: " + tagBuscada);
        }
    }
    public void listarOrdenadoPorNota(){
        if (atividades.isEmpty()){
            System.out.println("O diário está vazio!");
            return;
        }
        Collections.sort(atividades);

        for (AtividadeDeFerias a : atividades){
            System.out.println(a);
        }
    }
    public void listarTodasAtividas(){
        if (atividades.isEmpty()) {
            System.out.println("O diário está vazio!");
            return;
        }
        else {
            for (AtividadeDeFerias a : atividades)
                System.out.println(a);
        }
    }
}

