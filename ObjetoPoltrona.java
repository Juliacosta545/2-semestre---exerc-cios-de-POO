package ExerciciosDePOO;

public class ObjetoPoltrona {
public static void main(String[] args) {
		
		Poltrona poltrona = new Poltrona();
		
		poltrona.setCor("Preto");
		poltrona.setTecido("Couro");
		poltrona.setModelo("Escritório");
		poltrona.setTamanho("Grande");
		
		poltrona.exibirPoltrona();
		
		System.out.println();
		
		poltrona.subir();
		poltrona.descer();
		poltrona.girar();
		poltrona.deitar();
		
	}

}


