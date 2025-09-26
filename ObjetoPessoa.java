package ExerciciosDePOO;

public class ObjetoPessoa {
public static void main(String[] args) {
		
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		
		pessoa1.setNome("José Marcio");
		pessoa1.setIdade(48);
		pessoa1.setProfissao("Contador");
		
		pessoa2.setNome("Cleide");
		pessoa2.setIdade(46);
		pessoa2.setProfissao("Analista de Qualidade");
		
		pessoa1.exibirPessoa();
		
		pessoa2.exibirPessoa();
	}

}


