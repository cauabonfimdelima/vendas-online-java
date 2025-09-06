package entities;
import java.time.LocalDate;

public class Cliente {
	public String nome;
	private String email;
	private LocalDate dataNascimento;
	
	public Cliente() {
		
	}
	
	public Cliente(String nome, String email, LocalDate dataNascimento) {
		this.nome = nome;
		this.email = email;
		this.dataNascimento = dataNascimento;
	}
	
	public String getNome(){
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public LocalDate getDataNascimento() {
		return dataNascimento;
	}
	
	public String toString(){
		return "NOME: " + getNome()
				+
				"\n"
				+
				"EMAIL: " + getEmail()
				+
				"\n"
				+
				"DATA NASCIMENTO: " + getDataNascimento();
	}
}
