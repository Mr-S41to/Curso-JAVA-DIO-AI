package com.sintaxe;

import java.util.*;
//cassse
//Uma classe sempre começa com letra maiuscula.
public class Main {
		
	//Contantes SEEMPRE MAiusculas separadas por _
	private final static String WELCOME_MESSAGE = "Obrigado";
	
	//metodos trm nome minusculo, nmecomposto começa
	//o segundo com maiusculas.
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Olá, informe seu nome:");
		String name = scanner.next();
		System.out.println("Olá, informe sua idade:");
		int age = scanner.nextInt();
		

		System.out.println(name + " sua idade é: " + age);
		System.out.printf("%s sua idade é: %s \n", name, age);
		System.out.println(WELCOME_MESSAGE);
		
		//Java é case sensityve, diferencia maiusculas e minusculas.
		/*
		 * RESUMO DO ECLIPSE & TIPOS NO JAVA
		 *
		 * 1. CORREÇÃO NO ECLIPSE:
		 *    - O erro "Type name is empty" acontece porque o nome da classe está vazio.
		 *    - Correção: Clicar no campo "Name:" (no meio da janela) e digitar o nome 
		 *      da classe começando com Letra Maiúscula. O topo da tela não é editável.
		 * 
		 * 2. TIPOS PRIMITIVOS (letra minúscula):
		 *    - Guardam valores diretos e simples na memória.
		 *    - Inteiros: byte, short, int, long.
		 *    - Decimais: float, double.
		 *    - Outros: char ('A') e boolean (true/false).
		 * 
		 * 3. TIPOS DE REFERÊNCIA (letra maiúscula):
		 *    - Apontam para objetos na memória e possuem métodos (funções).
		 *    - Exemplos: String ("Texto"), Arrays, Wrappers (Integer) e suas Classes.
		 */
	}

}
