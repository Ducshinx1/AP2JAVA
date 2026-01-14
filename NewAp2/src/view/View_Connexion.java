package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.mainMVC;

public class View_Connexion {

    private JFrame frame;

    public View_Connexion() {
        initialize();
        frame.setVisible(true);
    }

    private void initialize() {
        frame = new JFrame();
        frame.setTitle("Connexion");
        frame.setBounds(100, 100, 400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JLabel lblTitre = new JLabel("CONNEXION");
        lblTitre.setBounds(120, 20, 200, 30);
        lblTitre.setHorizontalAlignment(SwingConstants.CENTER);
        frame.getContentPane().add(lblTitre);

        JLabel lblNumAdherent = new JLabel("Numéro adhérent :");
        lblNumAdherent.setBounds(50, 60, 200, 25);
        frame.getContentPane().add(lblNumAdherent);

        JTextField txtNumAdherent = new JTextField();
        txtNumAdherent.setBounds(50, 85, 200, 25);
        frame.getContentPane().add(txtNumAdherent);

        JLabel lblExemple = new JLabel("Exemples : A001, A002, A003...");
        lblExemple.setBounds(50, 110, 300, 20);
        frame.getContentPane().add(lblExemple);

        JButton btnConnexion = new JButton("Se connecter");
        btnConnexion.setBounds(50, 140, 120, 30);
        frame.getContentPane().add(btnConnexion);

        JButton btnQuitter = new JButton("Quitter");
        btnQuitter.setBounds(180, 140, 100, 30);
        frame.getContentPane().add(btnQuitter);

        btnConnexion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String numAdherent = txtNumAdherent.getText();
                
                if (numAdherent.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez entrer votre numéro");
                    return;
                }
                
                model.ADHERENT adherent = mainMVC.getM().findAdherent(numAdherent);
                
                if (adherent != null) {
                    mainMVC.getM().setAdherentConnecte(adherent);
                    JOptionPane.showMessageDialog(frame, "Connexion réussie");
                    frame.dispose();
                    try {
                        new View_Accueil();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                } else {
                    JOptionPane.showMessageDialog(frame, "Adhérent non trouvé");
                }
            }
        });

        btnQuitter.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }
}