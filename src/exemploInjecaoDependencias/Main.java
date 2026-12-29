package exemploInjecaoDependencias;

import exemploInjecaoDependencias.modelo.Cliente;
import exemploInjecaoDependencias.notificacao.Notificador;
import exemploInjecaoDependencias.notificacao.NotificadorTelegram;
import exemploInjecaoDependencias.service.AtivacaoClienteService;

public class Main {

	
	public static void main(String[] args) {
		Cliente joao = new Cliente("João", "joao123@email.com", "1133228899");
		Cliente maria = new Cliente("Maria", "maria123@email.com", "11994433121");
		Cliente guto = new Cliente("Guto", "guto1234@email.com", "11944031910");
		
		
		Notificador notificador = new NotificadorTelegram();
		
		AtivacaoClienteService ativacaoCliente = new AtivacaoClienteService(notificador);
		ativacaoCliente.ativar(joao);
		ativacaoCliente.ativar(maria);
		ativacaoCliente.ativar(guto);
		
	}
}
