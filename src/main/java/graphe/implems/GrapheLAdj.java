package main.java.graphe.implems;

import main.java.graphe.core.IGraphe;
import main.java.graphe.core.Arc;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class GrapheLAdj implements IGraphe{
    private Map<String, List<Arc>> ladj;

    public GrapheLAdj(){
        this.ladj = new HashMap<String, List<Arc>>();
    }

    public GrapheLAdj(String graphe){
        this();
        this.peupler(graphe);
    }

    public List<String> getSommets(){
        return new ArrayList<String>(this.ladj.keySet());
    }

	public List<String> getSucc(String sommet){
        List<String> successeurs = new ArrayList<String>();
        for (Arc a : this.ladj.get(sommet)){
            successeurs.add(a.getDestination());
        }
        return successeurs;
    }

	public int getValuation(String src, String dest){
        for (Arc a : this.ladj.get(src)){
            if (a.getDestination().equals(dest)){
                return a.getValuation();
            }
        }
        return -1;
    }

	public boolean contientSommet(String sommet){
        return this.ladj.containsKey(sommet);
    }

	public boolean contientArc(String src, String dest){
        if (this.contientSommet(src) && this.contientSommet(dest)){
            for (Arc a : this.ladj.get(src)){
                if (a.getDestination().equals(dest)){
                    return true;
                }
            }
        }
        return false;
    }

    public void ajouterSommet(String noeud){
        if (!this.contientSommet(noeud)){
            this.ladj.put(noeud, new ArrayList<Arc>());
        }
    }

	public void ajouterArc(String source, String destination, Integer valeur) throws IllegalArgumentException{
        if (this.contientArc(source, destination) || valeur < 0){
            throw new IllegalArgumentException();
        }
        else{
            this.ajouterSommet(source);
            this.ajouterSommet(destination);
            if (!this.ladj.get(source).isEmpty() && this.ladj.get(source).get(0).getDestination().equals("")){
                this.ladj.get(source).remove(0);
            }
            int i = 0;
            for (;i<this.ladj.get(source).size() && destination.compareTo(this.ladj.get(source).get(i).getDestination()) > 0;++i){}
            this.ladj.get(source).add(i, new Arc(source, destination, valeur));
        }
    }

	public void oterSommet(String noeud){
        if (this.contientSommet(noeud)){
            this.ladj.remove(noeud);
            for (String src : this.getSommets()){
                for (Arc a : this.ladj.get(src)){
                    if (a.getDestination().equals(noeud)){
                        this.ladj.get(src).remove(a);
                        if (this.ladj.get(src).isEmpty()){
                            this.ladj.get(src).add(new Arc(src, "", 0));
                        }
                    }
                }
            }
        }
    }

	public void oterArc(String source, String destination) throws IllegalArgumentException{
        if (this.ladj.containsKey(source)){
            for (Arc a : this.ladj.get(source)){
                if (a.getDestination().equals(destination)){
                    this.ladj.get(source).remove(a);
                    if (this.ladj.get(source).isEmpty()){
                        this.ladj.get(source).add(new Arc(source, "", 0));
                    }
                    return;
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public String toString(){
        return this.toAString();
    }
}