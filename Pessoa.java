package ExerciciosDePOO;

public class Pessoa {
	String nome;
	int idade;
	String profissao;
	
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
	public String getProfissao() {
		return profissao;
	}
	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}
	
	public void exibirPessoa() {
		System.out.println();
		System.out.println("O nome da pessoa é: " + nome);
		System.out.println("A pessoa tem: " + idade + " anos");
		System.out.println("A pessoa é: " + profissao);
	}
}


