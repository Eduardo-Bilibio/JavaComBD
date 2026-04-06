package JavaComBancoDeDados;

public class Pessoa {
	private int id;
	private String nome;
	private int idade;
	
	// Contrutor para gerar o ID pelo BD
	public Pessoa(String nome, int idade) {
		this.nome = nome;
		this.idade = idade;
	}

	// Contrutor para a leitura do banco (já existe)
	public Pessoa(int id, String nome, int idade) {
		super();
		this.id = id;
		this.nome = nome;
		this.idade = idade;
	}
	
	// Get and Setters...
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}
	
	@Override
	public String toString() {
		return "Pessoa id=" + id +"\nNome= " + nome + "\nIdade=" + idade;
	}
	
}
