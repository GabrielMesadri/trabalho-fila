import model.Chamado;
import queue.FilaChamados;

public class Main {

    public static void main(String[] args) {

        FilaChamados fila = new FilaChamados();

        fila.adicionarChamado(
                new Chamado(1,
                        "Erro no servidor",
                        1));

        fila.adicionarChamado(
                new Chamado(2,
                        "Troca de senha",
                        3));

        fila.adicionarChamado(
                new Chamado(3,
                        "Instalação de software",
                        2));

        fila.adicionarChamado(
                new Chamado(4,
                        "Problema na rede",
                        1));

        System.out.println("Atendendo chamados:\n");

        while (!fila.estaVazia()) {
            System.out.println(fila.atenderChamado());
        }
    }
}