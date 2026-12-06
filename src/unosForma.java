import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.Consumer;

public class unosForma {
    private JPanel unosPanel;
    private JLabel imeLabel;
    private JLabel dobLabel;
    private JLabel pasminaLabel;
    private JLabel velicinaLabel;
    private JLabel statusLabel;
    private JTextField unosIme;
    private JTextField unosDob;
    private JTextField unosPasmina;
    private JComboBox unosVelicina;
    private JComboBox unosStatus;
    private JButton sacuvajButton;
    private JButton odbaciButton;

    //KONSUMER DA PRIMA VRIJEDNOST I SALJE JU DALJE A NE VRACA NISTA
    private Consumer<Pas> sejv;

    public void setSejv(Consumer<Pas> sejv){
        this.sejv=sejv;
    }

    public JPanel getUnosPanel(){
        return unosPanel;
    }

    public unosForma() {
        java.awt.Color tamnoPlava = new java.awt.Color(24, 38, 66);
        java.awt.Color srednjaPlava = new java.awt.Color(41, 98, 168);
        java.awt.Color svijetla = new java.awt.Color(236, 240, 247);
        java.awt.Font font = new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15);

        //BEKGRAUND
        unosPanel.setBackground(svijetla);
        unosPanel.setOpaque(true);
        unosPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        //TEKST
        JLabel[] labele = {imeLabel, dobLabel, pasminaLabel, velicinaLabel, statusLabel};
        for (JLabel l : labele) {
            l.setForeground(tamnoPlava);
            l.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15));
            l.setHorizontalAlignment(SwingConstants.RIGHT);   // uz polje za unos
        }

        //UNOS POLJA
        JTextField[] polja = {unosIme, unosDob, unosPasmina};
        for (JTextField p : polja) {
            p.setFont(font);
            p.setBackground(java.awt.Color.WHITE);
            p.setForeground(tamnoPlava);
            p.setCaretColor(tamnoPlava);
            p.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new java.awt.Color(180, 190, 210)),
                    BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        }
        //COMBO BOKSOVI
        JComboBox[] comboi = {unosVelicina, unosStatus};
        for (JComboBox c : comboi) {
            c.setFont(font);
            c.setBackground(java.awt.Color.WHITE);
            c.setForeground(tamnoPlava);
        }

        //BUTTONI
        sacuvajButton.setBackground(srednjaPlava);
        sacuvajButton.setForeground(java.awt.Color.WHITE);
        odbaciButton.setBackground(tamnoPlava);
        odbaciButton.setForeground(java.awt.Color.WHITE);
        for (JButton d : new JButton[]{sacuvajButton, odbaciButton}) {
            d.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
            d.setFocusPainted(false);
            d.setOpaque(true);
            d.setBorderPainted(false);
        }
        //LISTENER ZA CUAVNJE UNOSA
        sacuvajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int dob;
                //FAILSAFE AKO SE UNESE SLOVO U DOB
                try {
                    dob=Integer.parseInt(unosDob.getText().trim());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(unosPanel, "Dob mora biti broj!");
                    return;
                }
                //FAILSAFE AKO SE NE UNESE IME
                if (unosIme.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(unosPanel, "Unesi ime psa.");
                    return;
                }
                //SAMI UNOS PSA
                //AKO SE KREIRA NOVI
                Pas pas;
                if (uredi==null){
                    pas=new Pas(
                            unosIme.getText().trim(),dob,unosPasmina.getText().trim(),
                            (String) unosStatus.getSelectedItem(),
                            (String) unosVelicina.getSelectedItem()
                    );
                }
                //AKO SE IZMJENJUJE
                else {
                    pas=new Pas(
                            uredi.getId(),
                            unosIme.getText().trim(),dob,unosPasmina.getText().trim(),
                            (String) unosStatus.getSelectedItem(),
                            (String) unosVelicina.getSelectedItem()
                    );
                }
                //AKO JE SVE ISPRAVO SEJVA PSA
                if (sejv!=null){
                    sejv.accept(pas);
                }
                SwingUtilities.getWindowAncestor(unosPanel).dispose();
            }
        });
    //LISTNER ZA IZLAZ IZ UNOSA
        odbaciButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                SwingUtilities.getWindowAncestor(unosPanel).dispose();
            }
        });

        comboOpcije();
    }

    //METODA ZA DODAVANJE OPCIJA U KOMBO BOKS
    private void comboOpcije(){
        unosVelicina.removeAllItems();
        unosVelicina.addItem("Mali");
        unosVelicina.addItem("Srednji");
        unosVelicina.addItem("Veliki");

        unosStatus.removeAllItems();
        unosStatus.addItem("U sklonistu");
        unosStatus.addItem("Udomljen");
        unosStatus.addItem("Na lijecenju");
    }
    private Pas uredi;

    public void ucitaj(Pas pas){
        uredi=pas;
        unosIme.setText(pas.getIme());
        unosDob.setText(String.valueOf(pas.getDob()));
        unosPasmina.setText(pas.getPasmina());
        unosVelicina.setSelectedItem(pas.getVelicina());
        unosStatus.setSelectedItem(pas.getStatus());
    }

}
