package entities;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
	public LocalDateTime momento;
	private StatusPedido status;
	public Cliente cliente;
	public ItemPedido item;
	List<ItemPedido> itens = new ArrayList<>();
	
	public Pedido(Cliente cliente, StatusPedido status) {
		this.momento = LocalDateTime.now();
		this.status = status;
		this.cliente = cliente;
	}
	
	public void adicionarItem(ItemPedido item) {
		itens.add(item);
	}
	public void removerItem(ItemPedido item) {
		itens.remove(item);
	}
	public double valorTotal() {
		double total = 0.0;
		for(ItemPedido item: itens) {
			total += item.subTotal();
		}
		return total;
	}
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("DADOS DO CLIENTE:\n");
        sb.append("NOME: ").append(cliente.getNome()).append("\n");
        sb.append("EMAIL: ").append(cliente.getEmail()).append("\n");
        sb.append("STATUS DO PEDIDO: ").append(status.getStatus()).append("\n");
        sb.append("ITENS:\n");
				
        for(ItemPedido item : itens) {
					  sb.append("- ")
		              .append(item.getNome())
		              .append(", Quantidade: ")
		              .append(item.getQuantidade())
		              .append(", Preço: R$")
		              .append(item.getPreco())
		              .append(", Subtotal: R$")	
		              .append(item.subTotal())
		              .append("\n");
				}
		sb.append("TOTAL DO PEDIDO: R$").append(valorTotal());
		return sb.toString();
	}
}
