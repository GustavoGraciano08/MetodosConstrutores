package atividades;

public class ConstrutorConsulta {
	public static void main(String[] args) {
		
		Consulta consulta1 = new Consulta("4 de outubro", "Augusto", "Andreia");
		Consulta consulta2 = new Consulta("26 de agosto", "Gabriela", "Fátima");
		Consulta consulta3 = new Consulta("30 de fevereiro", "Guilherme", "Anderson");
		
		System.out.println(consulta1.getData());
		System.out.println(consulta2.getData() + " - " + consulta2.getNomePcnte());
		System.out.println(consulta3.getNomeDents());		
		
	}

}
