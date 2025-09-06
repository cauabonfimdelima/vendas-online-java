package entities;

public class ItemPedido {
	private int quantidade;
	private Produto produto;
	
	public ItemPedido() {
		
	}
	public ItemPedido(int quantidade, Produto produto) {
		this.quantidade = quantidade;
		this.produto = produto;
	}
	public double subTotal() {
		return this.quantidade * produto.getPreco();
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	public void adicionarQuantidade(int quantidade) {
		this.quantidade += quantidade;
	}
	public double getPreco() {
		return produto.getPreco();
	}
	public String getNome() {
		return produto.getNomeProduto();
	}
}
