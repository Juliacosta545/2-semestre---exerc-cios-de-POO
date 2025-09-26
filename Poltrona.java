package ExerciciosDePOO;

public class Poltrona {
	String cor;
	String tecido;
	String modelo;
	String tamanho;
	
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getTecido() {
		return tecido;
	}
	public void setTecido(String tecido) {
		this.tecido = tecido;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getTamanho() {
		return tamanho;
	}
	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}
	
	public void exibirPoltrona() {
		System.out.println("Cor: " + cor);
		System.out.println("Tecido: " + tecido);
		System.out.println("Modelo: " + modelo);
		System.out.println("Tamanho: " + tamanho);
			
	}
	public void subir() {
		System.out.println("A cadeira está subindo");
	}
	public void girar() {
		System.out.println("A cadeira está girando");
	}
	public void descer() {
		System.out.println("A cadeira está descendo");
	}
	public void deitar() {
		System.out.println("A cadeira está deitando");
	}
}


