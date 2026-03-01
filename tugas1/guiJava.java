import javax.swing.JOptionPane;

public class guiJava {
    public static void main(String[] args) {
        // 1. Menampilkan dialog input
        String pelajaran = JOptionPane.showInputDialog(null, 
                "Anda sedang belajar apa?", 
                "Input", 
                JOptionPane.QUESTION_MESSAGE);

        // 2. Mengecek apakah user mengisi input atau menekan cancel
        if (pelajaran != null && !pelajaran.isEmpty()) {
            // 3. Menampilkan dialog pesan dengan input dari user
            JOptionPane.showMessageDialog(null, 
                    "Belajar " + pelajaran + " sangat mudah", 
                    "Message", 
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
