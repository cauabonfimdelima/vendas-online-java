package entities;

public enum StatusPedido {
	AGUARDANDO_PAGAMENTO("Aguardando Pagamento"),
	PROCESSANDO("Processando"),
	ENVIADO("Enviado"),
	ENTREGUE("Entregue");
	
	private String status;
	
	private StatusPedido(String status) {
		this.status = status;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
	