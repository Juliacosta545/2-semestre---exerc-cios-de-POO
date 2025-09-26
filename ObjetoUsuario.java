package ExerciciosDePOO;

public class ObjetoUsuario {
public static void main(String[] args) {
		
		Usuario usuario1 = new Usuario();
		
		usuario1.setId(456);
		usuario1.setNome("José Marcio");
		usuario1.setPassword(585420);
		usuario1.setPermissao("Usuário");
		usuario1.setUsuario("marcio.serafim");
		
		usuario1.exibirUsuario();
		
		System.out.println();
		usuario1.login();
		usuario1.mostrarPermissao();
		usuario1.alterarSenha();
		usuario1.logout();
		
		
		
	}
	

}
