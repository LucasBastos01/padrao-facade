package banco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClienteTest {

    @Test
    void deveRetornarClienteNegativadoAbrirConta() {
        Cliente cliente = new Cliente();
        AbrirConta.getInstancia().adicionarClienteNegativado(cliente);
        assertEquals(false, cliente.podeAbrirConta());
    }

    @Test
    void deveRetornarClienteComEmprestimoAbrirConta() {
        Cliente cliente = new Cliente();
        AbrirConta.getInstancia().adicionarClienteComEmprestimo(cliente);
        assertEquals(false, cliente.podeAbrirConta());
    }

    @Test
    void deveRetornarClientePodeAbrirConta() {
        Cliente cliente = new Cliente();
        assertEquals(true, cliente.podeAbrirConta());
    }

    @Test
    void deveRetornarClienteNegativadoSolicitarEmprestimo() {
        Cliente cliente = new Cliente();
        SolicitarEmprestimo.getInstancia().adicionarClienteNegativado(cliente);
        assertEquals(false, cliente.podeSolicitarEmprestimo());
    }

    @Test
    void deveRetornarClienteComEmprestimoSolicitarEmprestimo() {
        Cliente cliente = new Cliente();
        SolicitarEmprestimo.getInstancia().adicionarClienteComEmprestimo(cliente);
        assertEquals(false, cliente.podeSolicitarEmprestimo());
    }

    @Test
    void deveRetornarClientePodeSolicitarEmprestimo() {
        Cliente cliente = new Cliente();
        assertEquals(true, cliente.podeSolicitarEmprestimo());
    }

    @Test
    void deveRetornarClienteNegativadoEmitirCartao() {
        Cliente cliente = new Cliente();
        EmitirCartao.getInstancia().adicionarClienteNegativado(cliente);
        assertEquals(false, cliente.podeEmitirCartao());
    }

    @Test
    void deveRetornarClientePodeEmitirCartao() {
        Cliente cliente = new Cliente();
        assertEquals(true, cliente.podeEmitirCartao());
    }
}