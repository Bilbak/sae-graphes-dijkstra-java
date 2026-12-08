package main.java.graphe.implems;

import main.java.graphe.core.IGraphe;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class GrapheHHAdj implements IGraphe {
    private Map<String, Map<String, Integer>> hhadj;

    public GrapheHHAdj(){
        this.hhadj = new HashMap<String, Map<String, Integer>>();
    }

    public GrapheHHAdj(String graphe){
        this();
        this.peupler(graphe);
    }

    // Methodes const

    public List<String> getSommets(){
        return new ArrayList<String>(this.hhadj.keySet());
    }

	public List<String> getSucc(String sommet){
        if (this.contientSommet(sommet)){
            return new ArrayList<String>(this.hhadj.get(sommet).keySet());
        }
        return new ArrayList<String>();
    }

	public int getValuation(String src, String dest){
        if (this.contientArc(src, dest)){
            return this.hhadj.get(src).get(dest);
        }
        return -1;
    }

	public boolean contientSommet(String sommet){
        return this.hhadj.containsKey(sommet);
    }

	public boolean contientArc(String src, String dest){
        return this.contientSommet(src) && this.hhadj.get(src).containsKey(dest);
    }

    // Methodes pas const

    public void ajouterSommet(String noeud){
        if (!this.contientSommet(noeud)){
            this.hhadj.put(noeud, new HashMap<String, Integer>());
        }
    }

	public void ajouterArc(String source, String destination, Integer valeur) throws IllegalArgumentException{
        if (this.contientArc(source, destination) || valeur < 0){
            throw new IllegalArgumentException();
        }
        else{
            this.ajouterSommet(source);
            this.ajouterSommet(destination);
            this.hhadj.get(source).put(destination, valeur);
        }
    }

	public void oterSommet(String noeud){
        if (this.contientSommet(noeud)){
            this.hhadj.remove(noeud);
            for (String src : this.getSommets()){
                if (this.contientArc(src, noeud)){
                    this.hhadj.get(src).remove(noeud);
                }
            }
        }
    }

	public void oterArc(String source, String destination) throws IllegalArgumentException{
        if (this.contientArc(source, destination)){
            this.hhadj.get(source).remove(destination);
        }
        else{
            throw new IllegalArgumentException();
        }
    }

    public String toString(){
        return this.toAString();
    }
}