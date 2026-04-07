import java.util.List;

public class RelatorioVendas extends Relatorio {

    public RelatorioVendas(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void gerar(boolean detalhado) {
        String titulo = "Relatório de Vendas";

        List<ItemRelatorio> listaFiltrada = filtrarItensDetalhados(detalhado);
        double total = calcularTotal(listaFiltrada);

        exportador.exportar(titulo, listaFiltrada, total);
    }
}