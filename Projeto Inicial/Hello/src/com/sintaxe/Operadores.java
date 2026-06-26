package com.sintaxe;
import java.util.*;

public class Operadores {
	
	public static void main(String[] args) {
		var scanner = new Scanner(System.in);
		System.out.println("Quanto é 2 + 2?");
		var result = scanner.nextInt();
		var isRighth = result == 4; // operador de igualdade
		var isWrong = result != 4; // operador de negação
		System.out.printf("Você errou? (%s)\n", isWrong);
		System.out.printf("O Resultado correto é 4 você acertou? (%s)", isRighth);
	
		System.out.printf("\nQuantos amos voce tem?");
		var age = scanner.nextInt();
		// var isAdult = age > 17; //oerador de maior 
		System.out.println("\nVoce é emancipado?");
		var isEmancipated = scanner.nextBoolean();

		var isAdult = age >= 18 || (isEmancipated && age >= 16); // operador de comparação maior igual
		// e operador ou || e opeador e &&.
		// pareteses prioriza uma operação.
		System.out.printf("Você é adulto (%s)\n", isAdult);
	}
}
