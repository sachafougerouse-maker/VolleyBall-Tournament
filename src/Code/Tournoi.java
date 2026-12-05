package Code;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.EventQueue;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Tournoi extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panelPrincipal;
	List<Equipe> tournoiTeams = new ArrayList<>();
	public int nbrEquipe=4;
	List<List<Equipe>> poules = new ArrayList<>();
	public int nbrMatchjoue=0;
	
	List<Equipe> listequalif = new ArrayList<>();
	List<Equipe> Final = new ArrayList<>();
	List<Equipe> DemiFinal = new ArrayList<>();
	List<Equipe> DemiFinal_gauche= new ArrayList<>();
	JPanel panelMatchsAvancee;
	

	
	
	
	
	
	
    
    
    
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tournoi frame = new Tournoi();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	

	
	private void creerPoules() {

	    poules.clear();
	  

	    for (int i = 0; i < tournoiTeams.size()/4; i ++) {

	        List<Equipe> poule = new ArrayList<>();

	        for (int j =0+4*i;j<4+4*i;j++) {
	            poule.add(tournoiTeams.get(j));
	        }

	        poules.add(poule);
	    }
	}
	
	public List<Equipe> tri(List<Equipe> Eq)
	{
		List<Equipe> EqTRi = new ArrayList<>();
		List<Equipe> Eq2 = new ArrayList<>(Eq);
		int taille=Eq.size();
		for (int i=0;i<taille;i++)
		{
			EqTRi.add(null);
		}
		for (int i=0;i<taille;i++)
		{
			int indice=Max(Eq2);
			EqTRi.add(i,Eq2.get(indice) );
			Eq2.remove(indice);
		}
		
		
		return EqTRi;
	}
	
	
	public int Max(List<Equipe> eqip)
	{
		Equipe max_E = eqip.get(0); 
		int taille=eqip.size();
		int indice=0;
		for (int i=1;i<taille;i++)
		{
			if ((eqip.get(i).victoires > max_E.victoires) || (eqip.get(i).victoires == max_E.victoires && eqip.get(i).points > max_E.points))
			{
				max_E=eqip.get(i);
				indice=i;
			}
			
		}
		return indice;
	}
	
	private void afficherMatchs() {

	    JPanel panelMatchs = new JPanel();
	    panelMatchs.setAlignmentX(Component.CENTER_ALIGNMENT);

	    // Une colonne par poule
	    panelMatchs.setLayout(
	        new java.awt.GridLayout(1, poules.size(), 10, 10)
	    );

	    for (int i = 0; i < poules.size(); i++) {

	        List<Equipe> poule = poules.get(i);

	        JPanel panelPoule = new JPanel();

	        panelPoule.setBorder(
	            javax.swing.BorderFactory.createTitledBorder(
	                "POULE " + (i + 1)
	            )
	        );

	        // 6 matchs pour une poule de 4 équipes
	        panelPoule.setLayout(
	            new java.awt.GridLayout(6, 1, 5, 5)
	        );

	        // Création de tous les matchs possibles
	        for (int j = 0; j < poule.size(); j++) {

	            for (int k = j + 1; k < poule.size(); k++) {

					
					Equipe equipe1 = poule.get(j);
					Equipe equipe2 = poule.get(k);
					
					JButton boutonMatch = new JButton(
					    equipe1.nom + " VS " + equipe2.nom
					);
					
					// Label qui affichera le résultat à droite
					JLabel resultatMatch = new JLabel("À jouer");
					
					// Panel contenant le bouton et le résultat
					JPanel ligneMatch = new JPanel(
					    new java.awt.BorderLayout(10, 0)
					);
					
					ligneMatch.add(boutonMatch, java.awt.BorderLayout.CENTER);
					ligneMatch.add(resultatMatch, java.awt.BorderLayout.EAST);
					
					// Action au clic
					boutonMatch.addActionListener(e -> {
					
					    Match match = new Match();
					
					    // Simulation du match
					    List<String> log = match.Play(equipe1, equipe2);
					    
					    if (match.scoreEq1 > match.scoreEq2) {
					        equipe1.victoires++;
					       
					    } else {
					        equipe2.victoires++;
					    }
					    equipe1.points+=match.scoreEq1;
				        equipe2.points+=match.scoreEq2;
					
					    resultatMatch.setText(
					        match.scoreEq1 + " - " + match.scoreEq2
					    );
					    nbrMatchjoue+=1;
					    /*
					
					    
					    String details = String.join("\n", log);
					
					    JOptionPane.showMessageDialog(
					        this,
					        details,
					        "Déroulement du match",
					        JOptionPane.INFORMATION_MESSAGE
					    );
					     */
					    // Désactivation après le match
					    boutonMatch.setEnabled(false);
					});
					
					panelPoule.add(ligneMatch);

	            }
	        }

	        panelMatchs.add(panelPoule);
	    }

	    panelPrincipal.add(panelMatchs);
		
		panelMatchs.setAlignmentX(Component.CENTER_ALIGNMENT);
		panelMatchs.setMaximumSize(panelMatchs.getPreferredSize());
		
		panelPrincipal.revalidate();
		panelPrincipal.repaint();
	}
	
	
	
	private void getPouleQualif()
	{
		for (int i=0;i<poules.size();i++)
		{
			
			poules.get(i).sort((e1, e2) ->Integer.compare(e2.victoires, e1.victoires));
			listequalif.add(poules.get(i).get(0));
			listequalif.add(poules.get(i).get(1));

		}
	}
	
	
	
	
	
	private void début_des_MatchImportants()
	{
		getPouleQualif();
		if(nbrEquipe==4)
		{
			panelMatchsAvancee = new JPanel(new java.awt.GridBagLayout());

			java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
			gbc.insets = new java.awt.Insets(5, 5, 5, 5);

			gbc.gridx = 0;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel(listequalif.get(0).nom), gbc);


			gbc.gridx = 0;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel(listequalif.get(1).nom), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);

			gbc.gridx = 2;
			gbc.gridy = 1;
			JButton boutonFinal = new JButton("Finale");
			boutonFinal.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(0),listequalif.get(1), 4, 1,boutonFinal,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal, gbc);
			
			
			gbc.gridx = 3;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 4;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);

			panelPrincipal.add(panelMatchsAvancee);
			panelPrincipal.revalidate();
			panelPrincipal.repaint();

			contentPane.revalidate();
			contentPane.repaint();

			pack();
		    
		}
		else if(nbrEquipe==8)
		{
			panelMatchsAvancee = new JPanel(new java.awt.GridBagLayout());

			java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
			gbc.insets = new java.awt.Insets(10,10, 5, 5);

			gbc.gridx = 0;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel(listequalif.get(3).nom), gbc);


			gbc.gridx = 0;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel(listequalif.get(1).nom), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 0;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel(listequalif.get(0).nom), gbc);


			gbc.gridx = 0;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel(listequalif.get(2).nom), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 1;
			JButton boutonFinal = new JButton("Demi-Finale");
			boutonFinal.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal.setEnabled(false));
				Thread thread = new Thread(

					    new MatchThread(listequalif.get(3),listequalif.get(1), 4, 1,boutonFinal,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,false)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal, gbc);
			

			gbc.gridx = 2;
			gbc.gridy = 5;
			JButton boutonFinal2 = new JButton("Demi-Finale");
			boutonFinal2.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal2.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(0),listequalif.get(2), 4, 5,boutonFinal2,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,false)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal2, gbc);
			
			
			gbc.gridx = 3;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 4;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 3;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 4;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("        |      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("        |      "), gbc);
			
			
			
			gbc.gridx = 5;
			gbc.gridy = 3;
			JButton boutonFinal3 = new JButton("Finale");
			boutonFinal3.addActionListener(e -> {
				
				if (DemiFinal.size()==2)
				{
					SwingUtilities.invokeLater(() -> boutonFinal3.setEnabled(false));
					Thread thread = new Thread(
						
						new MatchThread(DemiFinal.get(0),DemiFinal.get(1), 6, 3,boutonFinal3,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
						
					);

					thread.start();
				}
				else
	        	{
	        		JOptionPane.showMessageDialog(
	        			    this,
	        			    "Les matchs de demi finale ne sont PAS tous terminés !",
	        			    "Attention",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        	}
				
			});
			panelMatchsAvancee.add(boutonFinal3, gbc);
			
			
			
			

			panelPrincipal.add(panelMatchsAvancee);
			panelPrincipal.revalidate();
			panelPrincipal.repaint();

			contentPane.revalidate();
			contentPane.repaint();

			pack();
		}
		else if(nbrEquipe==16)
		{
			panelMatchsAvancee = new JPanel(new java.awt.GridBagLayout());

			java.awt.GridBagConstraints gbc = new java.awt.GridBagConstraints();
			gbc.insets = new java.awt.Insets(10,13, 5, 5);

			gbc.gridx = 0;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel(listequalif.get(0).nom), gbc);


			gbc.gridx = 0;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel(listequalif.get(4).nom), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 0;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel(listequalif.get(2).nom), gbc);


			gbc.gridx = 0;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel(listequalif.get(6).nom), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 1;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 2;
			gbc.gridy = 1;
			JButton boutonFinal1 = new JButton("Quart-de-Finale");
			boutonFinal1.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal1.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(0),listequalif.get(4), 4, 1,boutonFinal1,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,false)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal1, gbc);
			

			gbc.gridx = 2;
			gbc.gridy = 5;
			JButton boutonFinal2 = new JButton("Quart-de-Finale");
			boutonFinal2.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal2.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(2),listequalif.get(6), 4, 5,boutonFinal2,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,false)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal2, gbc);
			
			
			gbc.gridx = 3;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 4;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 3;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 4;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("--------|      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("        |      "), gbc);
			
			gbc.gridx = 5;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("        |      "), gbc);
			
			
			
			gbc.gridx = 5;
			gbc.gridy = 3;
			JButton boutonFinal5 = new JButton("Demi-Finale");
			boutonFinal5.addActionListener(e -> {
				
				if (DemiFinal.size()==2 && DemiFinal_gauche.size()==2)
				{
					SwingUtilities.invokeLater(() -> boutonFinal5.setEnabled(false));
					Thread thread = new Thread(
						
						new MatchThread(DemiFinal.get(0),DemiFinal.get(1), 7, 3,boutonFinal5,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
						
					);

					thread.start();
				}
				else
	        	{
	        		JOptionPane.showMessageDialog(
	        			    this,
	        			    "Les matchs des Quart de finale ne sont PAS tous terminés !",
	        			    "Attention",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        	}
				
			});
			panelMatchsAvancee.add(boutonFinal5, gbc);
			
			
			//autre cote
			
			gbc.gridx = 15;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel(listequalif.get(1).nom), gbc);


			gbc.gridx = 15;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel(listequalif.get(5).nom), gbc);
			
			gbc.gridx = 14;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 14;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 13;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 13;
			gbc.gridy = 0;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 15;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel(listequalif.get(3).nom), gbc);


			gbc.gridx = 15;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel(listequalif.get(7).nom), gbc);
			
			gbc.gridx = 14;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 14;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("------------------"), gbc);
			
			gbc.gridx = 13;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 13;
			gbc.gridy = 6;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 13;
			gbc.gridy = 1;
			JButton boutonFinal3 = new JButton("Quart-de-Finale");
			boutonFinal3.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal3.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(1),listequalif.get(5), 11, 1,boutonFinal3,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal3, gbc);
			

			gbc.gridx =13;
			gbc.gridy = 5;
			JButton boutonFinal4 = new JButton("Quart-de-Finale");
			boutonFinal4.addActionListener(e -> {
				SwingUtilities.invokeLater(() -> boutonFinal4.setEnabled(false));
				Thread thread = new Thread(
					    new MatchThread(listequalif.get(3),listequalif.get(7), 11, 5,boutonFinal4,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
					);

					thread.start();
				
			});
			panelMatchsAvancee.add(boutonFinal4, gbc);
			
			
			gbc.gridx = 12;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 11;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 12;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("-----------------"), gbc);
			
			gbc.gridx = 11;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("                  "), gbc);
			
			gbc.gridx = 10;
			gbc.gridy = 1;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 10;
			gbc.gridy = 5;
			panelMatchsAvancee.add(new JLabel("      |--------"), gbc);
			
			gbc.gridx = 10;
			gbc.gridy = 2;
			panelMatchsAvancee.add(new JLabel("      |        "), gbc);
			
			gbc.gridx = 10;
			gbc.gridy = 4;
			panelMatchsAvancee.add(new JLabel("      |        "), gbc);
			
			
			
			gbc.gridx = 10;
			gbc.gridy = 3;
			JButton boutonFinal6 = new JButton("Demi-Finale");
			boutonFinal6.addActionListener(e -> {
				
				if (DemiFinal.size()==2 && DemiFinal_gauche.size()==2)
				{
					SwingUtilities.invokeLater(() -> boutonFinal6.setEnabled(false));
					Thread thread = new Thread(
						
						new MatchThread(DemiFinal_gauche.get(0),DemiFinal_gauche.get(1), 9, 3,boutonFinal6,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
						
					);

					thread.start();
				}
				else
	        	{
	        		JOptionPane.showMessageDialog(
	        			    this,
	        			    "Les matchs des Quart de finale ne sont PAS tous terminés !",
	        			    "Attention",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        	}
				
			});
			panelMatchsAvancee.add(boutonFinal6, gbc);
			
			gbc.gridx = 8;
			gbc.gridy = 3;
			JButton boutonFinal7 = new JButton("Final");
			boutonFinal7.addActionListener(e -> {
				
				if (Final.size()==2)
				{
					SwingUtilities.invokeLater(() -> boutonFinal2.setEnabled(false));
					Thread thread = new Thread(
						
						new MatchThread(Final.get(0),Final.get(1), 8, 2,boutonFinal7,panelMatchsAvancee,gbc,DemiFinal,DemiFinal_gauche,Final,true)
						
					);

					thread.start();
				}
				else
	        	{
	        		JOptionPane.showMessageDialog(
	        			    this,
	        			    "Les matchs de Demi finale ne sont PAS tous terminés !",
	        			    "Attention",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        	}
				
			});
			panelMatchsAvancee.add(boutonFinal7, gbc);

			
			
			

			panelPrincipal.add(panelMatchsAvancee);
			panelPrincipal.revalidate();
			panelPrincipal.repaint();

			contentPane.revalidate();
			contentPane.repaint();

			pack();
			
		}
		 
		
		
	}
	

	/**
	 * Create the frame.
	 */
	public Tournoi() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100,1000,500);
		contentPane = new JPanel(new java.awt.BorderLayout(10, 10));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		
		panelPrincipal = new JPanel();
		panelPrincipal.setLayout(new javax.swing.BoxLayout(
		    panelPrincipal,
		    javax.swing.BoxLayout.Y_AXIS
		));

		contentPane.add(panelPrincipal, BorderLayout.CENTER);
		
		String[] choix = {
	            "4",
	            "8",
	            "16"
	        };

	        String resultat = (String) JOptionPane.showInputDialog(
	                null,
	                "Combien d'équipes vont jouer ? :",
	                "Nombre d'équipes",
	                JOptionPane.QUESTION_MESSAGE,
	                null,
	                choix,
	                choix[0]
	        );

	        nbrEquipe= Integer.parseInt(resultat);
	        TeamBuilding Teams= new TeamBuilding();
	        Teams.nbrEquip=nbrEquipe;
	        Teams.createAll();
	        tournoiTeams=Teams.tournoi;
	        creerPoules();
	        afficherMatchs();
	        
	        JButton boutonTornoi = new JButton("Lancer le Tournoi");
	        boutonTornoi.addActionListener(e -> 
	        {
	        	if (nbrMatchjoue==6*poules.size())
	        	{
	        		début_des_MatchImportants();
	        		boutonTornoi.setEnabled(false);
	        	}
	        	else
	        	{
	        		JOptionPane.showMessageDialog(
	        			    this,
	        			    "Les matchs des poules ne sont PAS tous terminés !",
	        			    "Attention",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        	}
	        	
	        	
	        	
	        });
	        
	        JMenuBar menuBar = new JMenuBar();
	        setJMenuBar(menuBar);
	        
	        JMenu mnNewMenu = new JMenu("Classement");
	        menuBar.add(mnNewMenu);
	        
	        JMenuItem mntmNewMenuItem = new JMenuItem("Afficher");
	        mntmNewMenuItem.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		
	        		
	        		List<Equipe> Classement = tri(tournoiTeams);
	        		List<String> classs =new ArrayList<>();
	        		String txt="";
	        		for (int i=0; i< nbrEquipe;i++)
	        		{
	        			txt=String.valueOf(i)+". "+Classement.get(i).nom;
	        			classs.add(txt);
	        		}
	        		
	        		JOptionPane.showMessageDialog(
	        			    null,
	        			    String.join("\n", classs),
	        			    "Classement",
	        			    JOptionPane.INFORMATION_MESSAGE
	        			);
	        		
	        		
	        		
	        		
	        		
	        		
	        	}
	        });
	        mnNewMenu.add(mntmNewMenuItem);
	        JPanel panelBas = new JPanel();


	        panelBas.add(boutonTornoi);

	        contentPane.add(panelBas, BorderLayout.SOUTH);

	        	
	
	 
	        
		
		
		
		
		
		
		setContentPane(contentPane);

	}

}
