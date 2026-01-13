package com.ferragnez.party;

import java.util.Scanner;

public class CheckGuest {

    public static void main(String[] args) {

        String[] invitati = {
                "Dua Lipa", "Paris Hilton", "Manuel Agnelli", "J-Ax",
                "Francesco Totti", "Ilary Blasi", "Bebe Vio", "Luis",
                "Pardis Zarei", "Martina Maccherone", "Rachel Zeilic"
        };

        Scanner scanner = new Scanner(System.in);
        System.out.print("Come ti chiami? ");
        String nomeUtente = scanner.nextLine();

        String nomePulito = nomeUtente.trim()
                                    .replaceAll("\\s+", " ")
                                    .toLowerCase()
                                    .replace(" ", "");

        boolean trovato = false;

        for (int i = 0; i < invitati.length; i++) {
            String invitatoPulito = invitati[i].trim()
                                    .replaceAll("\\s+", " ")
                                    .toLowerCase()
                                    .replace(" ", "");

            if (nomePulito.equals(invitatoPulito)) {
                trovato = true;
                break;
            }
        }

        /* int i = 0;
        while (i < invitati.length && !trovato) {
            String invitatoPulito = invitati[i].trim()
                                    .replaceAll("\\s+", " ")
                                    .toLowerCase()
                                    .replace(" ", "");
            if (nomePulito.equals(invitatoPulito)) {
                trovato = true;
            }

            i++;
        }
 */
        if (trovato) {
            System.out.println("Benvenuto alla festa!");
        } else {
            System.out.println("Mi dispiace, non sei in lista. Torna pure da dove sei venuto!");
        }

        scanner.close();
    }
}