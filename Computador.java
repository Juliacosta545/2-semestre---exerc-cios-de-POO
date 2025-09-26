package ExerciciosDePOO;

public class Computador {
	String marca;
	String cor;
	String modelo;
	String ano;
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getAno() {
		return ano;
	}
	public void setAno(String ano) {
		this.ano = ano;
	}
	
	public void exibirComputador() {
		System.out.println("Modelo: " + modelo);
		System.out.println("Marca: " + marca);
		System.out.println("Ano: " + ano);
		System.out.println("Cor: " + cor);
	}
	
	public void desligar() {
		System.out.println("O computador está desligando");
	}
	public void ligar() {
		System.out.println("O computador está ligando");
	}
	public void reiniciar() {
		System.out.println("O computador está reiniciando");
	}
	public void bateria() {
		System.out.println("O computador está acabando a bateria");
	}

}


