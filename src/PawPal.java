import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableCellRenderer;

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

    private Baza baza;
    private DefaultTableModel model;

    public JPanel getGlavni(){
        return glavni;
    }


    //METODE
    public void refresh(){
        model.setRowCount(0);
        for (Pas pas:baza.sviPsi()){
            model.addRow(new Object[]{
                    pas.getId(), pas.getIme(),pas.getDob(),pas.getPasmina(),pas.getVelicina(),pas.getStatus()
            });
        }
    }

    public void dodajPsa(Pas pas){
        try{
            baza.dodaj(pas);
            refresh();
        } catch (Exception ex){
            JOptionPane.showMessageDialog(glavni, "Greska pri spremanju: "+ex.getMessage());
        }
    }



    //KLASA
    public PawPal() {
        unosForma unos=new unosForma();
        unos.setSejv(pas -> dodajPsa(pas));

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
                unosForma forma = new unosForma();
                unos.setSejv(pas -> dodajPsa(pas));
                JDialog dijalog = new JDialog(
                        (JFrame) SwingUtilities.getWindowAncestor(unesiPsaButton),"Unos psa",true);
                dijalog.setContentPane(unos.getUnosPanel());
                dijalog.setSize(600,450);
                dijalog.setLocationRelativeTo(unesiPsaButton);
                dijalog.setVisible(true);
            }
        });


    }
}
