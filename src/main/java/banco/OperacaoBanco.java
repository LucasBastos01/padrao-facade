package banco;

import java.util.ArrayList;
import java.util.List;

public abstract class OperacaoBanco {
    private List<Cliente> clientesNegativados = new ArrayList<>();
    private List<Cliente> clientesComEmprestimos = new ArrayList<>();

    public void adicionarClienteNegativado(Cliente cliente) {
        this.clientesNegativados.add(cliente);
    }

    public void adicionarClienteComEmprestimo(Cliente cliente) {
        this.clientesComEmprestimos.add(cliente);
    }

    public boolean verificarClienteNegativado(Cliente cliente) {
        return this.clientesNegativados.contains(cliente);
    }

    public boolean verificarClienteComEmprestimo(Cliente cliente) {
        return this.clientesComEmprestimos.contains(cliente);
    }
}
