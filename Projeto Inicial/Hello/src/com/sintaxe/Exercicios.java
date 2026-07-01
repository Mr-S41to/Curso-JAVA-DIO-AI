package com.sintaxe;

import java.util.*;

public class Exercicios {

    public static void main(String[] args) {
        System.out.println("Hello, Humano!");

        Scanner scanner = new Scanner(System.in);
        // 1
        System.out.println("Qual é a sua idade:");
        int age = scanner.nextInt();
        System.out.println("Você tem " + age + " anos, certo?");

        // 2
        System.out.println("Informe um lado X do quadrado:");
        int x = scanner.nextInt();
        System.out.println("O lado X do quadrado é: " + x);

        System.out.println("Informe um lado Y do quadrado:");
        int y = scanner.nextInt();
        System.out.println("O lado Y do quadrado é: " + y);

        // 3
        int area = x * y;
        System.out.println("A área do quadrado é: " + area + " m²");

        // 4
        System.out.println("Qual é o seu nome?");
        String name = scanner.next();
        System.out.println("Qual o nome da pessoa ao seu lado?");
        String neighborName = scanner.next();
        System.out.println("Olá, " + name + "! O nome da pessoa ao seu lado é " + neighborName + ".");

        System.out.println("Qual é a sua idade:");
        int yourAge = scanner.nextInt();
        System.out.println("Qual é a idade da pessoa ao seu lado?");
        int neighborAge = scanner.nextInt();
        System.out.println("Você tem " + yourAge + " anos, certo? A pessoa ao seu lado tem " + neighborAge + " anos.");
        System.out.println("A diferença das idades é: " + Math.abs(yourAge - neighborAge) + " anos.");
        // Math.abs() retorna o valor absoluto de um número, ou seja,
        // remove o sinal negativo caso exista.
    }
}
