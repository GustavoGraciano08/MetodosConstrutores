package atividades;

public class ConstrutorAnimal {
	public static void main(String[] args) {
		
		Animal animal1 = new Animal(18, "Marrom");
		Animal animal2 = new Animal(6, "Preto");
		Animal animal3 = new Animal(2, "Malhado");
		
		System.out.println(animal1.getCor());
		System.out.println(animal2.getTamanho());
		System.out.println(animal3.getCor());
		
	}

}
