/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exercicio_soma;

import javax.swing.JOptionPane;

/**
 *
 * @author Adri
 */
public class Exercicio_soma {

    public static void main(String[] args) {
        int soma = 0;
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro, ou -1 para sair."));
        
        while(n > 0){
            soma = soma + n;
            
            n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro, ou -1 para sair."));
        }
        JOptionPane.showMessageDialog(null, "Resultado da soma de todos os números: " + soma);
    }
}
