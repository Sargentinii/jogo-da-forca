package com.mycompany.jogodaforca;

import java.util.Scanner;

public class JogoDaForca {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Jogo da Forca ---");
        System.out.print("Digite a palavra secreta: ");
        String palavraSecreta = sc.nextLine().toUpperCase().trim();

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }

        int vidas = 6;
        char espacos[] = new char[palavraSecreta.length()];
        
        for (int i = 0; i < espacos.length; i++) {
            espacos[i] = '_';
        }

        boolean jogoAtivo = true;

        while (jogoAtivo) {
            System.out.println("\nPalavra atual: ");
            for (int i = 0; i < espacos.length; i++) {
                System.out.print(espacos[i] + " ");
            }
            System.out.println("\nVidas restantes: " + vidas);
            
            System.out.print("Digite uma letra: ");
            char letra = sc.next().toUpperCase().charAt(0);

            boolean acertou = false;
            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    espacos[i] = letra;
                    acertou = true;
                }
            }

            if (acertou == false) {
                vidas = vidas - 1;
            }
            
            if (vidas == 0) {
                System.out.println("\nVoce perdeu! A palavra era: " + palavraSecreta);
                jogoAtivo = false;
            } 
            
            else {
                boolean temEspacoVazio = false;
                for (int i = 0; i < espacos.length; i++) {
                    if (espacos[i] == '_') {
                        temEspacoVazio = true;
                    }
                }
                
                if (temEspacoVazio == false) {
                    System.out.println("\nParabens, voce venceu!");
                    jogoAtivo = false;
                }
            }
        }

        sc.close();
    }
}