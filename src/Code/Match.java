package Code;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Arrays;

public class Match { 
	
	public List<String> equipe1=new ArrayList<>();
	public List<String> equipe2=new ArrayList<>();
	
	public String nomEq1;
	public String nomEq2;
	
	public int scoreEq1=0;
	public int scoreEq2=0;
	public List<String> logMatch=new ArrayList<>();
	public Equipe eq1;
	public Equipe eq2;
	
	//4 poules de 4 equipes
	//
	
	
	public List<String> Play(Equipe EQ1, Equipe EQ2)
	{
		scoreEq1=0;
		scoreEq2=0;
		eq1=EQ1;
		eq2=EQ2;
		nomEq1=EQ1.nom;
		nomEq2=EQ2.nom;
		List<String> T1=new ArrayList<>();
		List<String> T2=new ArrayList<>();
		for (int i=0;i<EQ1.joueurs.size();i++)
		{
			T1.add(EQ1.joueurs.get(i));
			T2.add(EQ2.joueurs.get(i));
		}
		equipe1=T1;
		equipe2=T2;
		
		
		matchIncoming();
		return logMatch;
	}
	
	
	public void matchIncoming(){
		int randpoint=0;
		List<String> type_de_point=new ArrayList<>(Arrays.asList(" à marqué sur Faute de "," à marqué sur Magnifique contre de "," à marqué sur Magnifique smash de "," à marqué grâce à un stricke de "," à marqué sur un corner de "," à marqué sur un retourné accrobatique de "," à marqué sur un service de "," à marqué sur point normal de "));
		String nomMarqueur="";
		int tailleEquipe=equipe1.size();
		while(scoreEq1<25 && scoreEq2<25)
		{
			randpoint=ThreadLocalRandom.current().nextInt(0, 2);
			if (randpoint==1)
			{
				scoreEq1+=1;
				randpoint=ThreadLocalRandom.current().nextInt(0, 8);
				if (randpoint==0)
				{
					nomMarqueur=equipe2.get(ThreadLocalRandom.current().nextInt(0, tailleEquipe));
					logMatch.add("L'équipe "+nomEq1+type_de_point.get(randpoint)+nomMarqueur + "   "+scoreEq1+" - "+scoreEq2);
					
				}
				else
				{
					nomMarqueur=equipe1.get(ThreadLocalRandom.current().nextInt(0, tailleEquipe));
					logMatch.add("L'équipe "+nomEq1+type_de_point.get(randpoint)+nomMarqueur+ "   "+scoreEq1+" - "+scoreEq2);
				}
			}
			else
			{
				scoreEq2+=1;
				randpoint=ThreadLocalRandom.current().nextInt(0, 8);
				if (randpoint==0)
				{
					nomMarqueur=equipe1.get(ThreadLocalRandom.current().nextInt(0, tailleEquipe));
					logMatch.add("L'équipe "+nomEq2+type_de_point.get(randpoint)+nomMarqueur+ "   "+scoreEq1+" - "+scoreEq2);
					
				}
				else
				{
					nomMarqueur=equipe2.get(ThreadLocalRandom.current().nextInt(0, tailleEquipe));
					logMatch.add("L'équipe "+nomEq2+type_de_point.get(randpoint)+nomMarqueur+ "   "+scoreEq1+" - "+scoreEq2);
				}
			}
			
		}
		
		
	}
	
	

	
}
