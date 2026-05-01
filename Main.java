interface Visitor {
    void visit(RelatorioA relatorioA);
    void visit(RelatorioB relatorioB);
}

interface Relatorio {
    void aceitar(Visitor visitor);
}

class RelatorioA implements Relatorio {

    private String dados;

    public RelatorioA(String dados) {
        this.dados = dados;
    }

    public String getDados() {
        return dados;
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visit(this);
    }
}

class RelatorioB implements Relatorio {

    private String outrosDados;

    public RelatorioB(String outrosDados) {
        this.outrosDados = outrosDados;
    }

    public String getOutrosDados() {
        return outrosDados;
    }

    @Override
    public void aceitar(Visitor visitor) {
        visitor.visit(this);
    }
}

class VisitorPDF implements Visitor {

    @Override
    public void visit(RelatorioA relatorioA) {
        System.out.println("Gerando PDF do Relatorio A");
        System.out.println(relatorioA.getDados());
        System.out.println();
    }

    @Override
    public void visit(RelatorioB relatorioB) {
        System.out.println("Gerando PDF do Relatorio B");
        System.out.println(relatorioB.getOutrosDados());
        System.out.println();
    }
}

class VisitorHTML implements Visitor {

    @Override
    public void visit(RelatorioA relatorioA) {
        System.out.println("Gerando HTML do Relatorio A");
    }

    @Override
    public void visit(RelatorioB relatorioB) {
        System.out.println("Gerando HTML do Relatorio B");
    }
}

class VisitorXML implements Visitor {

    @Override
    public void visit(RelatorioA relatorioA) {
        System.out.println("Gerando XML do Relatorio A");
    }

    @Override
    public void visit(RelatorioB relatorioB) {
        System.out.println("Gerando XML do Relatorio B");
    }
}

class VisitorPlanilha implements Visitor {

    @Override
    public void visit(RelatorioA relatorioA) {
        System.out.println("Gerando Planilha do Relatorio A");
    }

    @Override
    public void visit(RelatorioB relatorioB) {
        System.out.println("Gerando Planilha do Relatorio B");
    }
}

public class Main {

    public static void main(String[] args) {

        RelatorioA relatorioA = new RelatorioA(
                "Dados financeiros do setor A"
        );

        RelatorioB relatorioB = new RelatorioB(
                "Dados estatisticos do setor B"
        );

        Visitor pdf = new VisitorPDF();
        Visitor html = new VisitorHTML();
        Visitor xml = new VisitorXML();
        Visitor planilha = new VisitorPlanilha();

        System.out.println("Exportando o relatório A");
        relatorioA.aceitar(pdf);
        relatorioA.aceitar(html);
        relatorioA.aceitar(xml);
        relatorioA.aceitar(planilha);

        System.out.println();

        System.out.println("Exportando o relatório B");
        relatorioB.aceitar(pdf);
        relatorioB.aceitar(html);
        relatorioB.aceitar(xml);
        relatorioB.aceitar(planilha);
    }
}
