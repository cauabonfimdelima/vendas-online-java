package application;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import entities.Cliente;
import entities.ItemPedido;
import entities.Pedido;
import entities.Produto;
import entities.StatusPedido;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		Cliente cliente = new Cliente();
		Produto produto = new Produto();
		//ItemPedido item = new ItemPedido();
		List<ItemPedido> itensPedidos = new ArrayList<>();
		int opc = -1;
		System.out.println("---CADASTRO DE CLIENTES---");
		
		System.out.print("Nome Completo: ");
		String nome = sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Data de Nascimento (dd/MM/yyy): ");
		String textoData = sc.nextLine();
		try {
			LocalDate dataNascimento = LocalDate.parse(textoData, formatoData);
			cliente = new Cliente(nome, email, dataNascimento);
			System.out.println(cliente);
		}catch(DateTimeParseException e) {
			System.out.println("Erro: Formato inválido. Utilize dd/MM/yyy");
			System.exit(1);
		}
		
		StatusPedido status = StatusPedido.PROCESSANDO;
		Pedido pedido = new Pedido(cliente, status);
		
		System.out.println("Seja bem vindo(a) " + cliente.nome);
		do {
		System.out.println("\n");
		System.out.println("---ESTOQUE---");
		System.out.println("Digite 1, 2 ou 3 para comprar:");
		System.out.println("Digite 4 para concluir");
		System.out.println("1 - Mouse - R$ 10,00");
		System.out.println("2 - Teclado - R$ 20,00");
		System.out.println("3 - MousePad - 15,00$");
		System.out.print("Digite: ");
		opc = sc.nextInt();
		sc.nextLine();
			if(opc == 1) {
				produto = new Produto("Mouse", 10.00);
			}else if(opc == 2) {
				produto = new Produto("Teclado", 20.00);
			}else if(opc == 3) {
				produto = new Produto("MousePad", 15.00);
			}else{
				System.out.println("Opção inválida!");
			}
			ItemPedido item = new ItemPedido(1, produto);
			pedido.adicionarItem(item);
			status = StatusPedido.ENVIADO;
			System.out.println("Produto adicionado com sucesso!");
		}while (opc != 4);
		System.out.println("\n");
		System.out.println("---RESUMO DO PEDIDO---");
		System.out.println(pedido);
		
		sc.close();
	}

}
