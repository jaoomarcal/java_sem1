// import java.util.Scanner;

// public class TesteIdade {
//     public static void main(String args[]){
//         Scanner entrada = new Scanner(System.in);
//         System.out.println("Informe sua idade: ");
//         int idade = entrada.nextInt();

//         if(idade >=21){
//             System.out.println("Você é emancipado");
//         }else{
//             System.out.println("Você não é emancipado");
//         }
//     }
// }

////////////////////////////// 
/// OUTRO JEITO DE FAZER

import javax.swing.JOptionPane;

public class TesteIdade{
    public static void main(String args[]){
        
        int idade = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite sua idade"));
        
        if(idade>=21){
            JOptionPane.showMessageDialog(null, "Você é emancipado");
        } 
        else{
            JOptionPane.showMessageDialog(null, "Você não é emancipado");
        }
    }
}