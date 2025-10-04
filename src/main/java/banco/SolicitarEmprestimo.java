package banco;

public class SolicitarEmprestimo extends OperacaoBanco {
    private static SolicitarEmprestimo solicitarEmprestimo = new SolicitarEmprestimo();

    private SolicitarEmprestimo() {};

    public static SolicitarEmprestimo getInstancia() {
        return solicitarEmprestimo;
    }
}
