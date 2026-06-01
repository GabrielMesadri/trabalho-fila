package model;

public class Chamado {

    private final int id;
    private final String descricao;
    private final int prioridade;

    public Chamado(int id, String descricao, int prioridade) {
        this.id = id;
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPrioridade() {
        return prioridade;
    }

    @Override
    public String toString() {
        return "Chamado{" +
                "id=" + id +
                ", descricao='" + descricao + '\'' +
                ", prioridade=" + prioridade +
                '}';
    }
}