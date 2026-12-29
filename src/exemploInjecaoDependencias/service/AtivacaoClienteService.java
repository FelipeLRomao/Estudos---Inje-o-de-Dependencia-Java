package exemploInjecaoDependencias.service;

import exemploInjecaoDependencias.modelo.Cliente;
import exemploInjecaoDependencias.notificacao.Notificador;
import exemploInjecaoDependencias.notificacao.NotificadorSMS;

public class AtivacaoClienteService {
	
	private Notificador notificador;
	
	public AtivacaoClienteService(Notificador notificador) {
		this.notificador = notificador;		
	}
	
	public void ativar(Cliente cliente) {
		cliente.ativar();
		
		this.notificador.notificar(cliente, "Seu cadastro está ativo!");
	}

}
	