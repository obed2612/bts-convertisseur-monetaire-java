import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
 
public class Convertisseur extends JFrame implements ActionListener 
{
	private JLabel lbTitre = new JLabel("Mon Convertisseur Obed MBOMA");
	private JButton btEuros = new JButton("Euros");
	private JButton btDevise = new JButton("Dollars");
	private JButton btTaux = new JButton("Taux");
	private JButton btAC = new JButton("AC");
	private JButton btApropos = new JButton("Apropos");
	private JButton btQuitter = new JButton("Quitter");
	private JTextField txtMontant = new JTextField(); 
	private float taux = (float) 0.82; 
	private String devise = "Dollars";
	private JMenuBar uneBarre = new JMenuBar(); 
	private JMenu mnFichier = new JMenu("Fichier");
	private JMenu mnOperations = new JMenu("Operations"); 
	private JMenu mnAide = new JMenu("Aide"); 
	private JMenuItem itemAc = new JMenuItem("AC"); 
	private JMenuItem itemQuitter = new JMenuItem("Quitter"); 
	private JMenuItem itemEuros = new JMenuItem("Euros"); 
	private JMenuItem itemDevise= new JMenuItem("Devise"); 
	private JMenuItem itemTaux = new JMenuItem("Taux"); 
	private JMenuItem itemApropos = new JMenuItem("A propos"); 

	public Convertisseur() {
		//changer de titre de la fenetre 
		this.setTitle("Mon convertisseur 2026");
		//définir les dimensions de la fenetre 
		this.setBounds(200, 100, 500, 300);
		//désactiver le redimentionnement 
		this.setResizable(false);
		//arret de l'application sur clic de la croix rouge
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		//changer de couleur de fonds 
		this.getContentPane().setBackground(new Color(227, 181, 172));
		//annuler le quadrillage par defaut : layout 
		this.setLayout(null);
		//placement des objets graphiques 
		Font unePolice = new Font("Arial", Font.BOLD, 16);
		this.lbTitre.setBounds(80, 30, 350, 20);
		this.lbTitre.setFont(unePolice);
		this.add(this.lbTitre); 
		this.btEuros.setBounds(60, 80, 100, 40);
		this.btEuros.setFont(unePolice);
		this.add(this.btEuros); 
		this.txtMontant.setBounds(180, 80, 100, 40);
		this.txtMontant.setFont(unePolice);
		this.add(this.txtMontant); 
		this.btDevise.setBounds(300, 80, 100, 40);
		this.btDevise.setFont(unePolice);
		this.add(this.btDevise); 
		this.btTaux.setBounds(60, 140, 100, 40);
		this.btTaux.setFont(unePolice);
		this.add(this.btTaux); 
		this.btAC.setBounds(180, 140, 100, 40);
		this.btAC.setFont(unePolice);
		this.add(this.btAC); 
		this.btApropos.setBounds(300, 140, 100, 40);
		this.btApropos.setFont(unePolice);
		this.add(this.btApropos); 
		this.btQuitter.setBounds(60, 200, 340, 40);
		this.btQuitter.setFont(unePolice);
		this.add(this.btQuitter); 
		//rendre les boutons ecoutables 
		this.btAC.addActionListener(this);
		this.btQuitter.addActionListener(this);
		this.btEuros.addActionListener(this);
		this.btTaux.addActionListener(this);
		this.btDevise.addActionListener(this);
		this.btApropos.addActionListener(this);

		//installation des menus 
		this.mnFichier.add(this.itemQuitter); 
		this.mnOperations.add(this.itemAc); 
		this.mnOperations.add(this.itemEuros); 
		this.mnOperations.add(this.itemDevise); 
		this.mnOperations.add(this.itemTaux);
		this.mnAide.add(this.itemApropos); 
		this.uneBarre.add(this.mnFichier); 
		this.uneBarre.add(this.mnOperations); 
		this.uneBarre.add(this.mnAide); 
		this.setJMenuBar(this.uneBarre);
		//rendre les items ecoutables 
		this.itemAc.addActionListener(this);
		this.itemEuros.addActionListener(this);
		this.itemDevise.addActionListener(this);
		this.itemTaux.addActionListener(this);
		this.itemQuitter.addActionListener(this);
		this.itemApropos.addActionListener(this);
		//rendre la fenetre visible 
		this.setVisible(true);
	}

	public static void main (String args[]) {
		Convertisseur unConvertisseur= new Convertisseur(); 
	}
 
 
	@Override
	public void actionPerformed(ActionEvent e) {
		 if (e.getSource() == this.btAC || e.getSource() == this.itemAc) {
			 this.txtMontant.setText("");
		 }
		 else if (e.getSource() == this.btQuitter  || e.getSource() == this.itemQuitter) {
			int retour = JOptionPane.showConfirmDialog(this, 
					"Voulez-Vous quitter l'application ?", "Quitter l'application", 
					JOptionPane.YES_NO_OPTION);
			if (retour == 0) {
						this.dispose();
			}
		 }
		 else if (e.getSource() == this.btApropos || e.getSource() == this.itemApropos) {
			 JOptionPane.showMessageDialog(this, 
					 "\n Application Convertisseur 2026 \n"
					 + " Realisée en 2026 Classe Slam 2A \n"
				   	 + " Tous droits réservés à IRIS.", "A Propos", JOptionPane.OK_OPTION);
		 }
		 else if (e.getSource() == this.btEuros  || e.getSource() == this.itemEuros) {
			 float mt = 0; 
			 try {
				 mt = Float.parseFloat(this.txtMontant.getText()); 
				 mt = mt / this.taux; 
				 this.txtMontant.setText(mt + "");
			 }
			 catch(NumberFormatException exp) {
				 JOptionPane.showMessageDialog(this, "Erreur de saisie.");
				 this.txtMontant.setText("");
			 }
		 }
		 else if (e.getSource() == this.btDevise  || e.getSource() == this.itemDevise) {
			 float mt = 0; 
			 try {
				 mt = Float.parseFloat(this.txtMontant.getText()); 
				 mt = mt * this.taux; 
				 this.txtMontant.setText(mt + "");
			 }
			 catch(NumberFormatException exp) {
				 JOptionPane.showMessageDialog(this, "Erreur de saisie.");
				 this.txtMontant.setText("");
			 }
		 }
		 else if (e.getSource() == this.btTaux  || e.getSource() == this.itemTaux) {
			 try {
				 this.devise = JOptionPane.showInputDialog("Donner la nouvelle devise :");
				 this.taux = Float.parseFloat(JOptionPane.showInputDialog("Donner le taux de conversion :"));
				 this.btDevise.setText(this.devise);
			 }
			 catch(NumberFormatException exp) {
				 this.taux = (float)0.82; 
				 this.devise = "Dollars"; 
				 this.btDevise.setText(this.devise);
			 }
		 }
	}
 
 
	 
}
