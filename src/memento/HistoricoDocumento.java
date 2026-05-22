package memento;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistoricoDocumento {
    private final Deque<MementoDocumento> pilha = new ArrayDeque<>();

    public void salvar(MementoDocumento memento) {
        pilha.push(memento);
    }

    public MementoDocumento desfazer() {
        if (pilha.isEmpty()) {
            System.out.println("  [HISTÓRICO] Nenhuma versão anterior disponível.");
            return null;
        }
        MementoDocumento memento = pilha.pop();
        System.out.println("  [HISTÓRICO] Restaurando " + memento + "...");
        return memento;
    }

    public int totalVersoesSalvas() {
        return pilha.size();
    }

    public void listarHistorico() {
        if (pilha.isEmpty()) {
            System.out.println("  [HISTÓRICO] Nenhuma versão salva.");
            return;
        }
        System.out.println("  [HISTÓRICO] Versões salvas (" + pilha.size() + "):");
        int i = 1;
        for (MementoDocumento m : pilha) {
            System.out.println("    " + i + ". " + m);
            i++;
        }
    }
}
