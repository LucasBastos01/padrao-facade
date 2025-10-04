package banco;

public class ClienteFacade {

    public static boolean podeAbrirConta(Cliente cliente) {
        if (AbrirConta.getInstancia().verificarClienteNegativado(cliente)) {
            return false;
        }

        if (AbrirConta.getInstancia().verificarClienteComEmprestimo(cliente)) {
            return false;
        }

        return true;
    }

    public static boolean podeEmitirCartao(Cliente cliente) {
        if (EmitirCartao.getInstancia().verificarClienteNegativado(cliente)) {
            return false;
        }

        return true;
    }

    public static boolean podeSolicitarEmprestimo(Cliente cliente) {
        if (SolicitarEmprestimo.getInstancia().verificarClienteNegativado(cliente)) {
            return false;
        }

        if (SolicitarEmprestimo.getInstancia().verificarClienteComEmprestimo(cliente)) {
            return false;
        }

        return true;
    }
}

