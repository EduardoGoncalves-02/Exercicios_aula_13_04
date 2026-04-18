/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio_fatorial;

import javax.swing.JOptionPane;

/**
 *
 * @author Adri
 */
public class Exercicio_Fatorial {

    public static void main(String[] args) {
        int fator = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para fatorarmos: "));
        int fatorial = 1;

        for (int i = 1; i <= fator; i++) {
            fatorial = fatorial * i;
        }
        JOptionPane.showMessageDialog(null, fatorial);
    }
}
