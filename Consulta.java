package atividades;

public class Consulta {
	private String data;
	private String nomePcnte;
	private String nomeDents;
	
	public Consulta(String data, String nomePcnte, String nomeDents) {
		this.data = data;
		this.nomePcnte = nomePcnte;
		this.nomeDents = nomeDents;
		

}
    public String getData() {
		return data;
	}

	public String getNomePcnte() {
		return nomePcnte;
	}

	public String getNomeDents() {
		return nomeDents;
	}

}
