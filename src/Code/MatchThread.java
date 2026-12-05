package Code;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class MatchThread implements Runnable {

    private Equipe equipe11;
    private Equipe equipe22;
    private int gridX;
    private int gridY;
    private JButton button;
    private JPanel pane;
    java.awt.GridBagConstraints gbc;
    public List<Equipe> list;
    public List<Equipe> list2;
    public List<Equipe> list3;
    boolean test;


    public MatchThread(Equipe equipe1, Equipe equipe2,
                       int X, int Y, JButton bouton,JPanel panelMatchsAvancee,java.awt.GridBagConstraints gbc1,List<Equipe> DemiFinal,List<Equipe> DemiFinal_gauche,List<Equipe> Finale,boolean droite) {
        equipe11 = equipe1;
        equipe22 = equipe2;
        gridX = X;
        gridY = Y;
        button = bouton;
        pane=panelMatchsAvancee;
        gbc=gbc1;
        list=DemiFinal;
        list2=DemiFinal_gauche;
        list3=Finale;
        test=droite;

    }
    

    @Override
    public void run() {
    	
        Match match = new Match();
        FinalMatch window=new FinalMatch();
        SwingUtilities.invokeLater(() -> window.setVisible(true));

        List<String> log = match.Play(equipe11, equipe22);
        
        	try {
        		for (int i=0;i<log.size();i++) {
        			if (i<7)
        			{
        				window.changerLogs(log.subList(0, i+1),log.get(i).substring(log.get(i).length() - 7));
        			}
        			else
        			{
        				window.changerLogs(log.subList(i-7, i+1),log.get(i).substring(log.get(i).length() - 7));
        			}
        			
        			
        			int randtemps=ThreadLocalRandom.current().nextInt(500, 3000);
        			///Thread.sleep(randtemps);
        			Thread.sleep(50);
        		}

			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        	if (match.scoreEq1>match.scoreEq2)
        	{
        		gbc.gridx = gridX;
    			gbc.gridy = gridY;
    			pane.add(new JLabel(match.nomEq1), gbc);
    			equipe11.victoires+=3;
    			if (list.size()==2 && list2.size()==2)
    			{
    				list3.add(match.eq1);
    			}
    			else if(test)
    			{
    				list2.add(match.eq1);
    			}
    			else
    			{
    				list.add(match.eq1);
    			}
        	}
        	else
        	{
        		gbc.gridx = gridX;
    			gbc.gridy = gridY;
    			pane.add(new JLabel(match.nomEq2), gbc);
    			equipe22.victoires+=3;
    			if (list.size()==2 && list2.size()==2)
    			{
    				list3.add(match.eq2);
    			}
    			else if(test)
    			{
    				list2.add(match.eq2);
    			}
    			else
    			{
    				list.add(match.eq2);
    			}
    	
        	}
        	equipe11.points+=match.scoreEq1;
        	equipe22.points+=match.scoreEq2;
        	button.setText(match.scoreEq1 + " - " + match.scoreEq2);
        	SwingUtilities.invokeLater(() -> button.setEnabled(false));
        	
        

       
    }
}