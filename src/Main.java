public class Main {
    public static void main(String[] args) {

        ItemRelatorio item1 = new ItemRelatorio("Produto A", 50);
        ItemRelatorio item2 = new ItemRelatorio("Produto B", 200);
        ItemRelatorio item3 = new ItemRelatorio("Produto C", 150);

        // CENÁRIO 1
        Relatorio rel1 = new RelatorioFinanceiro(new ExportadorPDF());
        rel1.adicionarItem(item1);
        rel1.adicionarItem(item2);
        rel1.adicionarItem(item3);
        rel1.gerar(false);

        // CENÁRIO 2
        Relatorio rel2 = new RelatorioFinanceiro(new ExportadorExcel());
        rel2.adicionarItem(item1);
        rel2.adicionarItem(item2);
        rel2.adicionarItem(item3);
        rel2.gerar(true);

        // CENÁRIO 3
        Relatorio rel3 = new RelatorioVendas(new ExportadorPDF());
        rel3.adicionarItem(item1);
        rel3.adicionarItem(item2);
        rel3.adicionarItem(item3);
        rel3.gerar(true);

        // CENÁRIO 4
        Relatorio rel4 = new RelatorioVendas(new ExportadorExcel());
        rel4.adicionarItem(item1);
        rel4.adicionarItem(item2);
        rel4.adicionarItem(item3);
        rel4.gerar(false);
    }
}