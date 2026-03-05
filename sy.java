import javax.swing.JOptionPane;

public class sy {
    public static void main(String[] args) {
        // Captura o sexo
        String Sexo = JOptionPane.showInputDialog(null, "Sexo (f - feminino / M - masculino):");
        
        float Altura = Float.parseFloat(JOptionPane.showInputDialog("Informe sua altura! "));

        float PesoIdeal = 0.0f;

        Sexo = Sexo.toUpperCase();

        if (Sexo.charAt(0) == 'F') {
            PesoIdeal = (62.1f * Altura) - 44.7f;
            JOptionPane.showMessageDialog(null, "Seu peso ideal é: " + PesoIdeal + " kg");
        } else if (Sexo.charAt(0) == 'M') {
            PesoIdeal = (72.7f * Altura) - 58.0f;
            JOptionPane.showMessageDialog(null, "Seu peso ideal é: " + PesoIdeal + " kg");
        } else {
            JOptionPane.showMessageDialog(null, "Sexo inválido!");
        }
    }
}