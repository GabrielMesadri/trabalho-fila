package queue;

import model.Chamado;

import java.util.LinkedList;
import java.util.Queue;

public class FilaChamados {

    private final Queue<Chamado> altaPrioridade;
    private final Queue<Chamado> mediaPrioridade;
    private final Queue<Chamado> baixaPrioridade;

    public FilaChamados() {
        altaPrioridade = new LinkedList<>();
        mediaPrioridade = new LinkedList<>();
        baixaPrioridade = new LinkedList<>();
    }

    public void adicionarChamado(Chamado chamado) {

        switch (chamado.getPrioridade()) {
            case 1:
                altaPrioridade.add(chamado);
                break;

            case 2:
                mediaPrioridade.add(chamado);
                break;

            case 3:
                baixaPrioridade.add(chamado);
                break;

            default:
                throw new IllegalArgumentException("Prioridade inválida.");
        }
    }

    public Chamado atenderChamado() {

        if (!altaPrioridade.isEmpty()) {
            return altaPrioridade.poll();
        }

        if (!mediaPrioridade.isEmpty()) {
            return mediaPrioridade.poll();
        }

        if (!baixaPrioridade.isEmpty()) {
            return baixaPrioridade.poll();
        }

        return null;
    }

    public boolean estaVazia() {
        return altaPrioridade.isEmpty()
                && mediaPrioridade.isEmpty()
                && baixaPrioridade.isEmpty();
    }
}