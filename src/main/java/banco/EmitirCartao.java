package banco;

public class EmitirCartao extends OperacaoBanco{
    private static EmitirCartao emitirCartao = new EmitirCartao();

    private EmitirCartao() {};

    public static EmitirCartao getInstancia() {
        return emitirCartao;
    }
}
