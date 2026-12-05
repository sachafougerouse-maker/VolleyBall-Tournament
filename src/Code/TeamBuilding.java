package Code;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.Arrays;


public class TeamBuilding {
	
	public int nbrEquip=4;  // 4,8,16
	public List<Equipe> tournoi = new ArrayList<>();

	
	public static List<String> prenoms = new ArrayList<>(Arrays.asList(
	        "Adam", "Adèle", "Adrien", "Agathe", "Alain", "Albert", "Alexandre", "Alexis", "Alice", "Aline",
	        "Amandine", "Ambre", "Amélie", "André", "Anaïs", "Antoine", "Arthur", "Audrey", "Aurélie", "Axel","Jeyson","Sacha","Brian",
	        "Barbara", "Baptiste", "Bastien", "Béatrice", "Benjamin", "Benoît", "Bernard", "Bertrand", "Brigitte", "Bruno",
	        "Camille", "Candice", "Capucine", "Carine", "Caroline", "Cécile", "Cédric", "Céline", "Charles", "Charlotte",
	        "Chloé", "Christian", "Christophe", "Claire", "Clara", "Claude", "Clément", "Colette", "Corentin", "Cyril",
	        "Damien", "Daniel", "David", "Delphine", "Denis", "Diane", "Dominique", "Dylan", "Édouard", "Éléonore",
	        "Élise", "Élodie", "Émile", "Emma", "Emmanuel", "Enzo", "Éric", "Estelle", "Étienne", "Eugénie",
	        "Fabien", "Fabrice", "Fanny", "Félix", "Florence", "Florian", "Francis", "François", "Frédéric", "Gabriel",
	        "Gabrielle", "Gaëlle", "Gaspard", "Gérard", "Géraldine", "Gilbert", "Gilles", "Grégoire", "Guillaume", "Gustave",
	        "Hélène", "Henri", "Hugo", "Hugues", "Inès", "Irène", "Isabelle", "Jacques", "Jade", "Jean",
	        "Jérémie", "Jérôme", "Joël", "Jonathan", "Joseph", "Joséphine", "Jules", "Julie", "Julien", "Juliette",
	        "Justine", "Karine", "Kévin", "Laura", "Laurent", "Léa", "Léo", "Léon", "Léonie", "Lisa",
	        "Loïc", "Lola", "Louis", "Louise", "Luc", "Lucas", "Lucie", "Lucien", "Ludovic", "Lydie",
	        "Maël", "Maëlle", "Magali", "Manon", "Marc", "Marcel", "Margaux", "Marie", "Marion", "Martin",
	        "Mathilde", "Mathis", "Matthieu", "Maxime", "Mélanie", "Mélissa", "Michel", "Morgane", "Nadia", "Nathalie",
	        "Nathan", "Nicolas", "Noé", "Noémie", "Océane", "Odile", "Olivier", "Oscar", "Pascal", "Patrice",
	        "Patrick", "Paul", "Pauline", "Philippe", "Pierre", "Quentin", "Rachel", "Raphaël", "Raymond", "Rémi",
	        "Renaud", "René", "Richard", "Robert", "Roger", "Romain", "Rose", "Sabrina", "Samuel", "Sandrine",
	        "Sarah", "Sébastien", "Serge", "Simon", "Sophie", "Stéphane", "Stéphanie", "Suzanne", "Sylvain", "Sylvie",
	        "Théo", "Thibault", "Thierry", "Thomas", "Tristan", "Valentin", "Valérie", "Vincent", "Virginie", "Yannick"
	    ));
	public static List<String> noms = new ArrayList<>(Arrays.asList(
	        "Table", "GPT", "Jackson", "Chaise", "Frigo", "Tornade", "Baguette", "Fromage", "Cactus", "Pastèque",
	        "Marteau", "Tracteur", "Camembert", "Moustache", "Pyjama", "Cornichon", "Brosse", "Saucisson", "Trottinette", "Parapluie",
	        "Ordinateur", "Wifi", "Pixel", "Bitcoin", "Clavier", "Souris", "Java", "Eclipse", "Python", "Linux",
	        "Tesla", "Einstein", "Newton", "Mozart", "Picasso", "Napoléon", "Cléopâtre", "Dracula", "Tarzan", "Robinson",
	        "Banane", "Tomate", "Patate", "Carotte", "Navet", "Poireau", "Radis", "Citrouille", "Courgette", "Aubergine",
	        "Lampadaire", "Canapé", "Tapis", "Rideau", "Oreiller", "Matelas", "Balai", "Aspirateur", "Grille-pain", "Micro-ondes",
	        "Kangourou", "Pingouin", "Hippopotame", "Escargot", "Hérisson", "Ornithorynque", "Panda", "Lama", "Crevette", "Moustique",
	        "Turbo", "Boomerang", "Tsunami", "Volcan", "Météore", "Tonnerre", "Brouillard", "Blizzard", "Cyclone", "Avalanche",
	        "Casserole", "Spatule", "Fourchette", "Cuillère", "Louche", "Entonnoir", "Passoire", "Théière", "Bouilloire", "Cocotte",
	        "Pantoufle", "Chaussette", "Bretelle", "Cravate", "Béret", "Écharpe", "Mouchoir", "Ceinture", "Bermuda", "Salopette",
	        "Karaoké", "Disco", "Rocknroll", "Banjo", "Tuba", "Trombone", "Ukulélé", "Harmonica", "Maracas", "Triangle",
	        "Zéro", "Million", "Infini", "Virgule", "Pourcent", "Fraction", "Algorithme", "Bug", "Pointeur", "Boucle",
	        "Sushi", "Raclette", "Fondue", "Croissant", "Churros", "Kebab", "Burrito", "Pizza", "Ravioli", "Tiramisu",
	        "Dupont", "Durand", "Smith", "Bidochon", "Machin", "Truc", "Bidule", "Chose", "Trucmuche", "Machinchouette",
	        "Gadget", "Boulon", "Écrou", "Tournevis", "Perceuse", "Rabot", "Scie", "Pince", "Clou", "Vis",
	        "Fantôme", "Sorcier", "Zombie", "Vampire", "Momie", "Gnome", "Troll", "Dragon", "Licorne", "Yéti",
	        "Pompier", "Facteur", "Boulanger", "Plombier", "Sénateur", "Capitaine", "Amiral", "Sergent", "Baron", "Duc",
	        "Moka", "Espresso", "Cappuccino", "Thé", "Tisane", "Limonade", "Grenadine", "Sirop", "Mojito", "Brioche",
	        "Fusée", "Satellite", "Galaxie", "Comète", "Planète", "Astéroïde", "Nébuleuse", "Orbite", "Cosmos", "Météo",
	        "Ping", "Pong", "Boum", "Splash", "Crac", "Poum", "Zip", "Bip", "Clic", "Tic","Remy","Boglyas","Fougerouse","Coupeaux","Phimphrachanh","LeHEn","Gaucher"
	    ));
	
	public void createAll()
	{
		int nombre_equipe=1;
		for(int i=0;i<nbrEquip;i++)
		{
			Equipe eq=new Equipe();
			eq.nom="Equipe n*"+ String.valueOf(nombre_equipe);
			for(int j=0;j<6;j++)
			{
				String joueurnom="";
				joueurnom=prenoms.get(ThreadLocalRandom.current().nextInt(0, prenoms.size()))+" "+noms.get(ThreadLocalRandom.current().nextInt(0, noms.size()));
				eq.joueurs.add(joueurnom);
			}
			nombre_equipe+=1;
			tournoi.add(eq);
		}
	}
	
	
	
	

}
