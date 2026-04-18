/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio_primo;

import javax.swing.JOptionPane;

/**
 *
 * @author Adri
 */
public class Exercicio_primo {

    public static void main(String[] args) {
        int vezesDividido = 0;
        int numero = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        if (numero < 1) {
            JOptionPane.showMessageDialog(null, "Por gentileza, forneça um número positivo");
        } else {
            if (numero == 1) {
                JOptionPane.showMessageDialog(null, numero + " é primo.");
            } else {
                if (numero == 2) {
                    JOptionPane.showMessageDialog(null, numero + " é o único par primo!");
                } else {
                    for (int divisor = 1; divisor <= numero; divisor++) {
                        if (numero % divisor == 0) {
                            vezesDividido++;
                        }

                    }
                    if (vezesDividido == 2) {
                        JOptionPane.showMessageDialog(null, numero + " é primo.");
                    } else {
                        JOptionPane.showMessageDialog(null, numero + " não é primo.");
                    }

                }
            }
        }
    }
}
