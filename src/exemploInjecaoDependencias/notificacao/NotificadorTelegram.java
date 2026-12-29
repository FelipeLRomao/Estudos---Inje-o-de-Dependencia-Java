package exemploInjecaoDependencias.notificacao;

import exemploInjecaoDependencias.modelo.Cliente;

public class NotificadorTelegram implements Notificador {
    
	@Override
	public void notificar(Cliente cliente, String mensagem) {
		System.out.printf("Notificando %s por TELEGRAM através do número %s: %s\n",
				cliente.getNome(), cliente.getTelefone(), mensagem);
		
	}
}
