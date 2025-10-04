package banco;

public class Cliente {
    public boolean podeAbrirConta() {
        return ClienteFacade.podeAbrirConta(this);
    }

    public boolean podeSolicitarEmprestimo() {
        return ClienteFacade.podeSolicitarEmprestimo(this);
    }

    public boolean podeEmitirCartao() {
        return ClienteFacade.podeEmitirCartao(this);
    }
}
