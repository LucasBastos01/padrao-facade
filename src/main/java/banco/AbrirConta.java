package banco;

public class AbrirConta extends OperacaoBanco{
    private static AbrirConta abrirConta = new AbrirConta();

    private AbrirConta() {};

    public static AbrirConta getInstancia() {
        return abrirConta;
    }
}
