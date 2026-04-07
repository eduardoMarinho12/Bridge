import java.util.List;

public class RelatorioFinanceiro extends Relatorio {

    public RelatorioFinanceiro(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void gerar(boolean detalhado) {
        String titulo = "Relatório Financeiro";

        List<ItemRelatorio> listaFiltrada = filtrarItensDetalhados(detalhado);
        double total = calcularTotal(listaFiltrada);

        exportador.exportar(titulo, listaFiltrada, total);
    }
}