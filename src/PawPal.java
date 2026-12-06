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
        //IZGLED NASLOVA
        pawPal_naziv.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 50));
        pawPal_naziv.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        //RAZMAK IZMEDJU BUTTONA I ISTA VELICINA BUTTONA
        panelzabatn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton[] dugmad = {unesiPsaButton, azurirajButton, udomiPsaButton, obrisiButton, eksportButton};
        for (JButton d : dugmad) {
            d.setPreferredSize(new java.awt.Dimension(130, 40));
            d.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        }
        for (JButton d : dugmad) {
            d.setBackground(new java.awt.Color(41, 98, 168));
            d.setForeground(java.awt.Color.WHITE);
            d.setFocusPainted(false);
            d.setOpaque(true);
            d.setBorderPainted(false);
        }

    //DEFINJSANJE MODELA
        model=new DefaultTableModel(
                new String[]{"ID","Ime","Dob","Pasmina","Velicina","Status"},0);
        tabela.setModel(model);
    //UREDJIVANJE TABELE
        tabela.setRowHeight(28);
        tabela.setFont(new java.awt.Font("Segoe UI",java.awt.Font.PLAIN,14));
        tabela.getTableHeader().setFont(new java.awt.Font("Segoe UI",java.awt.Font.BOLD,14));

        tabela.getColumnModel().getColumn(0).setMaxWidth(60);

        tabela.setShowGrid(false);
        tabela.setIntercellSpacing(new java.awt.Dimension(0,0));

        tabela.setDefaultEditor(Object.class,null);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        DefaultTableCellRenderer centar = new DefaultTableCellRenderer();
        centar.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tabela.getColumnCount() - 1; i++) {
            tabela.getColumnModel().getColumn(i).setCellRenderer(centar);
        }

        tabela.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(JTable t, Object v,
                                                                    boolean sel, boolean foc, int red, int kol) {
                java.awt.Component c = super.getTableCellRendererComponent(t, v, sel, foc, red, kol);
                setHorizontalAlignment(SwingConstants.CENTER);
                if (!sel) {
                    String s = String.valueOf(v);
                    if (s.equals("Udomljen")) c.setForeground(new java.awt.Color(0, 140, 60));
                    else if (s.startsWith("Na lij")) c.setForeground(new java.awt.Color(210, 120, 0));
                    else c.setForeground(java.awt.Color.BLACK);
                }
                return c;
            }
        });
        tabela.getTableHeader().setBackground(new java.awt.Color(24, 38, 66));
        tabela.getTableHeader().setForeground(java.awt.Color.WHITE);
        tabela.setSelectionBackground(new java.awt.Color(41, 98, 168));
        tabela.setSelectionForeground(java.awt.Color.WHITE);
    //SIDE PANEL IZGLED
        java.awt.Color tamnoPlava = new java.awt.Color(24, 38, 66);   // #182642

        meni.setBackground(tamnoPlava);
        meni.setOpaque(true);

        pawPal_naziv.setForeground(java.awt.Color.WHITE);
    //DONJI PANEL IZLGED
        panelzabatn.setBackground(new java.awt.Color(236, 240, 247));   // svijetlo plavo-siva
        sadrzaj.setBackground(new java.awt.Color(236, 240, 247));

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
        //MAUS LISNER ZA TABELU
        tabela.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) azurirajButton.doClick();
            }
        });
    }
}