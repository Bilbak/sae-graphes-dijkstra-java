package main.java.graphe.algos;

import main.java.graphe.core.IGrapheConst;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.HashSet;

class Node implements Comparator<Node>{
	public String nom;
	public int valeur;
	
	public Node() {}
	
	public Node(String nom, int valeur) {
		this.nom = nom;
		this.valeur = valeur;
	}
	
	@Override
	public int compare(Node n1, Node n2) {
		return n1.valeur - n2.valeur;
	}
}

public class Dijkstra {

	public static void dijkstrav2(IGrapheConst graphe, String source, Map<String, Integer> dist, Map<String, String> pred) throws IllegalArgumentException{
		// PREMIER ALGORITHME, EN RETIRANT LES SOMMETS AU FUR ET A MESURE
		if (graphe.contientSommet(source)){
			// Initialisation des Map
			List<String> sommets = graphe.getSommets();
			for (String s : sommets) {
				pred.put(s, null);
				dist.put(s, Integer.MAX_VALUE);
			}
			dist.replace(source, 0);
			
			String min = source;
			sommets.remove(min);
			
			// ALGO
			while (!sommets.isEmpty() && !dist.get(min).equals(Integer.MAX_VALUE)){
				//System.out.println(sommets.size());
				String newMin = sommets.get(0);
				for (String s : sommets) {
					if (graphe.contientArc(min, s)) {
						int newVal = dist.get(min) + graphe.getValuation(min, s);
						if (newVal < dist.get(s)){
							dist.replace(s, newVal);
							pred.replace(s, min);
						}
					}
					if (dist.get(s) < dist.get(newMin)) {
						newMin = s;
					}
				}				
				sommets.remove(min);
				min = newMin;
			}
			
			// REMPLACEMENT DES VALEURS POUR CORRESPONDRE AUX TESTS
			
			for (String s : dist.keySet()) {
				if (dist.get(s) == Integer.MAX_VALUE) {
					dist.replace(s, -1);
				}
			}
		}
		else{
			throw new IllegalArgumentException();
		}
	}
	
	public static void dijkstra(IGrapheConst graphe, String source, Map<String, Integer> dist, Map<String, String> pred) throws IllegalArgumentException{
		// DEUXIEME ALGORITHME EN LISTANT LES SOMMETS EN UTLISANT LES PRIORITYQUEUE
		if (graphe.contientSommet(source)){
			// INITIALISATION
			Set<String> sommets = new HashSet<String>();
			List<String> smts = graphe.getSommets();
			int nbSommets = smts.size();
			PriorityQueue<Node> pq = new PriorityQueue<Node>(nbSommets, new Node());
			for (String s : smts) {
				pred.put(s, null);
				dist.put(s, Integer.MAX_VALUE);
			}
			dist.replace(source, 0);
			pq.add(new Node(source, 0));
			
			// ALGO

			while (!pq.isEmpty() && sommets.size() != nbSommets){
				Node n = pq.poll();
				if (!sommets.contains(n.nom)) {
					for (String s : graphe.getSucc(n.nom)) {
						if (!sommets.contains(s)) {
							int newVal = n.valeur + graphe.getValuation(n.nom, s);
							if (newVal < dist.get(s)){
								dist.replace(s, newVal);
								pred.replace(s, n.nom);
								pq.add(new Node(s, newVal));
							}
						}
					}
					sommets.add(n.nom);
				}
			}
			
			// REMPLACEMENT DES VALEURS POUR CORRESPONDRE AUX TESTS
			
			for (String s : dist.keySet()) {
				if (dist.get(s) == Integer.MAX_VALUE) {
					dist.replace(s, -1);
				}
			}
		}
		else{
			throw new IllegalArgumentException();
		}
	}
	
	
}
