package atividades;

import java.util.Scanner;

public class ObjetoContaBancaria {
	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		
		System.out.print("Informe o saldo inicial da conta: R$ ");
		double saldoInicial = ler.nextDouble();
		ContaBancaria conta = new ContaBancaria(saldoInicial);

		System.out.println("Saldo inicial: R$ " + conta.getSaldo());

		System.out.print("Informe o valor do primeiro depósito: R$ ");
		double valorDeposito1 = ler.nextDouble();
		conta.depositar(valorDeposito1);


		System.out.print("Informe o valor do segundo depósito: R$ ");
		double valorDeposito2 = ler.nextDouble();
		conta.depositar(valorDeposito2);

		System.out.println("Saldo após depósitos: R$ " + conta.getSaldo());

		System.out.print("Informe o valor do saque: R$ ");
		double valorSaque = ler.nextDouble();
		conta.sacar(valorSaque);

		System.out.println("Saldo final: R$ " + conta.getSaldo());

		ler.close();
		}
		}
	

