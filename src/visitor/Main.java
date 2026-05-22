package visitor;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Setor> setores = new ArrayList<>();

        Armazem armazem = new Armazem(
                "Carlos Mendes",
                15,
                30,
                "ALTO",
                true
        );

        Administrativo administrativo = new Administrativo(
                "Fernanda Costa",
                8,
                true,
                "REGULAR",
                7
        );

        Frota frota = new Frota(
                "Roberto Alves",
                12,
                5,
                true,
                "MEDIO"
        );

        Producao producao = new Producao(
                "Marcos Lima",
                40,
                18,
                "ALTO",
                true,
                true
        );

        setores.add(armazem);
        setores.add(administrativo);
        setores.add(frota);
        setores.add(producao);

        VisitanteSetor inspecaoSeguranca = new InspecaoSeguranca();
        VisitanteSetor avaliacaoLimpeza = new Avaliacaolimpeza();

        System.out.println("############################################");
        System.out.println("#         INSPEÇÃO DE SEGURANÇA            #");
        System.out.println("############################################");
        System.out.println();

        for (Setor setor : setores) {
            setor.aceitar(inspecaoSeguranca);
        }

        System.out.println("############################################");
        System.out.println("#          AVALIAÇÃO DE LIMPEZA            #");
        System.out.println("############################################");
        System.out.println();

        for (Setor setor : setores) {
            setor.aceitar(avaliacaoLimpeza);
        }
    }
}
