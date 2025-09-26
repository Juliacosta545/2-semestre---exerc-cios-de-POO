package ExerciciosDePOO;

public class ObjetoComputador {
public static void main(String[] args) {
		
		Computador gabinete = new Computador();
		Computador monitor = new Computador();
		Computador teclado = new Computador();
		Computador mouse = new Computador();
		
		gabinete.setMarca("IronCase");
		gabinete.setModelo("Gamer Pro GX500");
		gabinete.setAno("2021");
		gabinete.setCor("Preto");
		
		monitor.setMarca("VisionTech");
		monitor.setModelo("UltraView VX270");
		monitor.setAno("2023");
		monitor.setCor("Preto");
		
		teclado.setMarca("HyperKey");
		teclado.setModelo("Mechanical X200");
		teclado.setAno("2022");
		teclado.setCor("Preto");
		
		mouse.setMarca("SwiftClick");
		mouse.setModelo("Precision M55");
		mouse.setAno("2024");
		mouse.setCor("Preto");
		
		monitor.exibirComputador();
		System.out.println();
		gabinete.exibirComputador();
		System.out.println();
		teclado.exibirComputador();
		System.out.println();
		mouse.exibirComputador();
		
		System.out.println();
		monitor.ligar();
		monitor.desligar();
		monitor.reiniciar();
		monitor.bateria();
		
	}

}


