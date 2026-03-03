import java.util.Objects;

public class AtividadeDeFerias implements Comparable<AtividadeDeFerias> {

    private String descricao;
    private double nota;
    private String tag;

    public AtividadeDeFerias(String tag, String descricao, double nota) {
        this.tag = tag;
        this.descricao = descricao;
        this.nota = nota;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    @Override
    public String toString() {
        return "AtividadeDeFerias{" +
                "descricao='" + descricao + '\'' +
                ", nota=" + nota +
                ", tag='" + tag + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        AtividadeDeFerias that = (AtividadeDeFerias) o;
        return Double.compare(nota, that.nota) == 0 && Objects.equals(descricao, that.descricao) && Objects.equals(tag, that.tag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(descricao, nota, tag);
    }

    @Override
    public int compareTo(AtividadeDeFerias o) {
        return Double.compare(o.getNota(), getNota());
    }
}

