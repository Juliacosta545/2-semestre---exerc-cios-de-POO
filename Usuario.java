package ExerciciosDePOO;

public class Usuario {
	int id;
	String nome;
	int password;
	String permissao;
	String usuario;
	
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
	public int getPassword() {
		return password;
	}
	public void setPassword(int password) {
		this.password = password;
	}
	public String getPermissao() {
		return permissao;
	}
	public void setPermissao(String permissao) {
		this.permissao = permissao;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	public void exibirUsuario() {
		System.out.println("ID: " + id);
		System.out.println("Nome: " + nome);
		System.out.println("Password: " + password);
		System.out.println("Permissão: " + permissao);
		System.out.println("Usuário: " + usuario);
	}
	
	public void login() {
        System.out.println(nome + " está logando no sistema.");
    }

    public void logout() {
        System.out.println(nome + " se deslogou do sistema.");
    }

    public void alterarSenha() {
        System.out.println(nome + " alterou a senha com sucesso.");
    }

    public void mostrarPermissao() {
        System.out.println("Permissão do usuário " + usuario + ": " + permissao);
    }
}


