import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import javax.swing.table.DefaultTableCellRenderer;
import java.io.IOException;

public class PawPal {
    private JPanel glavni;
    private JPanel meni;
    private JLabel pawPal_naziv;
    private JPanel sadrzaj;
    private JTable tabela;
    private JPanel forma;
    private JButton unesiPsaButton;
    private JScrollPane skrol;
    private JPanel panelzabatn;
    private JButton azurirajButton;
    private JButton obrisiButton;
    private JButton udomiPsaButton;
    private JButton eksportButton;

    private Baza baza;
    private DefaultTableModel model;

    public JPanel getGlavni(){
        return glavni;
    }


    //METODE
    //OSVJEZAVANJE TABELE
    public void refresh(){
        model.setRowCount(0);
        for (Pas pas:baza.sviPsi()){
            model.addRow(new Object[]{
                    pas.getId(), pas.getIme(),pas.getDob(),pas.getPasmina(),pas.getVelicina(),pas.getStatus()
            });
        }
    }
    //DODAVANJE PSA
    public void dodajPsa(Pas pas){
        try{
            baza.dodaj(pas);
            Dnevnik.upisi("UPIS: dodan pas "+pas.getIme()+" (ID "+pas.getId()+")");
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Greska pri spremanju: "+ex.getMessage());
        }
    }
    //IZMJENA
    public void azurirajPsa(Pas pas){
        try {
            baza.edit(pas);
            Dnevnik.upisi("AZURIRANJE: izmjenjen pas "+pas.getIme()+" (ID "+pas.getId()+")");
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Greska pri azuriranju: "+ex.getMessage());
        }
    }
    //ODABRANI PAS
    public Pas selekted(){
        int red=tabela.getSelectedRow();
        if (red==-1){
            JOptionPane.showMessageDialog(glavni,"Prvo odaberi psa u tabeli.");
            return null;
        }
        int id=(int) model.getValueAt(red,0);
        for(Pas p:baza.sviPsi()){
            if (p.getId()==id) return p;
        }
        return null;
    }
    //BRISANJE
    public void obisiPsa(Pas pas){
        try {
            baza.obrisi(pas.getId());
            Dnevnik.upisi("BRISANJE: izbrisan pas "+pas.getIme()+" (ID "+pas.getId()+")");
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Greska pri brisanju: "+ex.getMessage());
        }
    }
    //UDOMI
    public void udomiPsa(Pas pas){
        try {
            baza.udomi(pas.getId());
            Dnevnik.upisi("UDOMI: udomljen pas "+pas.getIme()+" (ID "+pas.getId()+")");
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Greska pri udomljavanju: "+ex.getMessage());
        }
    }
    //EKSPORT
    public void eksport(){
        try (FileWriter fajl=new FileWriter("izvjestaj.txt")){
            fajl.write("Ukupno pasa: "+baza.ukupno()+"\n");
            fajl.write("U sklonistu: "+baza.brojStatus("U sklonistu")+"\n");
            fajl.write("Udomljeni: "+baza.brojStatus("Udomljen")+"\n");
            fajl.write("Na lijecenju: "+baza.brojStatus("Na lijecenju")+"\n");
            fajl.write("\nPo velicini:\n");
            fajl.write("Mali: "+baza.brojVelicina("Mali")+"\n");
            fajl.write("Srednji: "+baza.brojVelicina("Srednji")+"\n");
            fajl.write("Veliki: "+baza.brojVelicina("Veliki")+"\n");
            JOptionPane.showMessageDialog(glavni,"Izvjestaj uspjesno spremljen!");
        } catch (IOException ex){
            JOptionPane.showMessageDialog(glavni,"Greska pri eksportu: "+ex.getMessage());
        }
    }


    //KLASA
    public PawPal() {
    //DEFINJSANJE MODELA
        model=new DefaultTableModel(
                new String[]{"ID","Ime","Dob","Pasmina","Velicina","Status"},0);
        tabela.setModel(model);

        tabela.setRowHeight(28);
        tabela.setFont(new java.awt.Font("Segoe UI",java.awt.Font.PLAIN,14));
        tabela.getTableHeader().setFont(new java.awt.Font("Segoe UI",java.awt.Font.BOLD,14));

        tabela.getColumnModel().getColumn(0).setMaxWidth(60);

        tabela.setShowGrid(false);
        tabela.setIntercellSpacing(new java.awt.Dimension(0,0));

        tabela.setDefaultEditor(Object.class,null);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centar=new DefaultTableCellRenderer();
        centar.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i=0;i<tabela.getColumnCount();i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(centar);
        }

    //SPAJANJE I PUNJENJE BAZE

        try {
            baza=new Baza();
            Pas.setSljedeciID(baza.sljedeciID());
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Ne mogu se spojiti sa bazom: "+ex.getMessage());
        }

    //PROZOR SE NOVI OTVORI KLIKOM NA UNESI PSA
        unesiPsaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                unosForma unos = new unosForma();
                unos.setSejv(pas -> dodajPsa(pas));
                JDialog dijalog = new JDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(unesiPsaButton),"Unos psa",true);
                dijalog.setContentPane(unos.getUnosPanel());
                dijalog.setSize(600,450);
                dijalog.setLocationRelativeTo(unesiPsaButton);
                dijalog.setVisible(true);
            }
        });
        //AZURIRAJ BUTTON
        azurirajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Pas cuko=selekted();
                if (cuko==null) return;

                unosForma unos=new unosForma();
                unos.ucitaj(cuko);
                unos.setSejv(pas -> azurirajPsa(pas));

                JDialog dijalog=new JDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(azurirajButton),"Azuriraj psa",true);
                dijalog.setContentPane(unos.getUnosPanel());
                dijalog.setSize(600,450);
                dijalog.setLocationRelativeTo(azurirajButton);
                dijalog.setVisible(true);
            }
        });
        //OBRISI BUTTON
        obrisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Pas cuko = selekted();
                if (cuko==null) return;

                int odg=JOptionPane.showConfirmDialog(
                        glavni,"Jeste li sigurni da zelite izbrisati ovaj karton?","Potvrda brisanja",
                        JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);

                if (odg==JOptionPane.YES_OPTION){
                    obisiPsa(cuko);
                }
            }
        });
        //UDOMI PSA BUTTON
        udomiPsaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Pas cuko=selekted();
                if (cuko==null) return;

                int odg=JOptionPane.showConfirmDialog(
                        glavni,"Jeste li sigurni da zelite udomiti ovog psa?","Potvrda",
                        JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);

                if (cuko.getStatus().equals("Udomljen")){
                    JOptionPane.showMessageDialog(glavni,"Pas je vec udomljen!");
                    return;
                }

                if (odg==JOptionPane.YES_OPTION){
                    udomiPsa(cuko);
                }

            }
        });
        //EKSPORT BUTTON
        eksportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eksport();
            }
        });
    }
}