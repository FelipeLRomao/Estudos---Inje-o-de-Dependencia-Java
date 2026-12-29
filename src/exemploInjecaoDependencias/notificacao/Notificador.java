package exemploInjecaoDependencias.notificacao;

import exemploInjecaoDependencias.modelo.Cliente;

public interface Notificador {
	
	void notificar(Cliente cliente, String mensagem);

}
