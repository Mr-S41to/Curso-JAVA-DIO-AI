package com.sintaxe;

public class TiposPrimitivos {

    public static void main(String[] args) {
        
        //1. Números Inteiros
        byte ex1 = (byte) 1;
        short ex2 = (short) 1;
        int ex3 = 1;
        long ex4 = 1L; // É boa prática usar o 'L' maiúsculo para não confundir com o número 1
        
        //2. Números de Ponto Flutuante (Decimais)
        float ex5 = 5.50f;
        double ex6 = 10.20; // O 'd' no final é opcional no double
        
        //3. Caracteres
        char ex7 = 194; // O Java entende números no char referenciando a tabela Unicode (194 = Â)
        char ex8 = 'a';
        
        // IMPRIMINDO OS VALORES NO CONSOLE
        
        System.out.println("NÚMEROS INTEIROS");
        System.out.println("Valor do byte: " + ex1);
        System.out.println("Valor do short: " + ex2);
        System.out.println("Valor do int: " + ex3);
        System.out.println("Valor do long: " + ex4);
        
        System.out.println("\nPONTO FLUTUANTE");
        System.out.println("Valor do float: " + ex5);
        System.out.println("Valor do double: " + ex6);
        
        System.out.println("\nCARACTERE");
        System.out.println("Valor do char (código 194): " + ex7);
        System.out.println("Valor do char (letra): " + ex8);
    }
}