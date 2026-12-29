package exemploInjecaoDependencias.service;

import exemploInjecaoDependencias.modelo.Cliente;
import exemploInjecaoDependencias.modelo.Produto;
import exemploInjecaoDependencias.notificacao.Notificador;

public class EmissaoNotaFiscalService {
	
	private Notificador notificador;
	
	public EmissaoNotaFiscalService(Notificador notificador) {
		this.notificador = notificador;
	}
	
	
	public void emitir(Cliente cliente, Produto produto) {
		//TODO emitir a nota fiscal aqui...
		
		this.notificador.notificar(cliente, "Nota fiscal do produto"
				+ produto.getNome() + "foi emitida!");
	}

}
