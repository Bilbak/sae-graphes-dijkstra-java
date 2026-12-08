package main.java.graphe.implems;

import main.java.graphe.core.IGraphe;
import main.java.graphe.core.Arc;

import java.util.List;
import java.util.ArrayList;

public class GrapheLArcs implements IGraphe{
    private List<Arc> arcs;

    public GrapheLArcs(){
        this.arcs = new ArrayList<Arc>();
    }

    public GrapheLArcs(String graphe){
        this();
        peupler(graphe);
    }

    // Methodes Const

    public List<String> getSommets(){
        List<String> sommets = new ArrayList<String>();
        for (Arc a : this.arcs){
            if (!sommets.contains(a.getSource())){
                sommets.add(a.getSource());
            }
            if (!a.getDestination().equals("") && !sommets.contains(a.getDestination())){
                sommets.add(a.getDestination());
            }
        }
        return sommets;
    }

	public List<String> getSucc(String sommet){
        List<String> successeurs = new ArrayList<String>();
        for (Arc a : this.arcs){
            if (a.getSource().equals(sommet) && !a.getDestination().equals("")){
                successeurs.add(a.getDestination());
            }
        }
        return successeurs;
    }

	public int getValuation(String src, String dest){
        if (!dest.equals("")){
            for (Arc a : this.arcs){
                if (a.getSource().equals(src) && a.getDestination().equals(dest)){
                    return a.getValuation();
                }
            }
        }
        return -1;
    }

    public boolean contientSommet(String sommet){
        for (Arc a : this.arcs){
            if (a.getSource().equals(sommet) || a.getDestination().equals(sommet)){
                return true;
            }
        }
        return false;
    }

	public boolean contientArc(String src, String dest){
        for (Arc a : this.arcs){
            if (a.getSource().equals(src) && a.getDestination().equals(dest)){
                return true;
            }
        }
        return false;
    }

    // Methodes pas const

    public void ajouterSommet(String noeud){
        try{
            this.ajouterArc(noeud, "", 0);
        }
        catch (IllegalArgumentException e){};
    }

    public void ajouterArc(String source, String destination, Integer valeur) throws IllegalArgumentException{
        if (valeur < 0){
            throw new IllegalArgumentException();
        }
        if (!destination.equals("")){
            this.ajouterSommet(destination);
        }
        int i = 0;
        for(;i<this.arcs.size();++i){
            if (!destination.equals("") && this.arcs.get(i).getSource().equals(source) && this.arcs.get(i).getDestination().equals("")){
                this.arcs.remove(i);
                --i;
            }
            else if (this.arcs.get(i).getSource().equals(source)){
                if (destination.equals("")){
                    return;
                }
                else if (this.arcs.get(i).getDestination().equals(destination)){
                    throw new IllegalArgumentException();
                }
                else if (this.arcs.get(i).getDestination().compareTo(destination)>0){
                    break;
                }
            }
            else if(this.arcs.get(i).getSource().compareTo(source) > 0){
                break;
            }
        }
        this.arcs.add(i, new Arc(source, destination, valeur));
    }

	public void oterSommet(String noeud){
        for (int i = 0;i<this.arcs.size();++i){
            Arc a = this.arcs.get(i);
            if (a.getSource().equals(noeud) || a.getDestination().equals(noeud)){
                this.arcs.remove(i);
                --i;
                if (!a.getSource().equals(noeud)){
                    this.ajouterSommet(a.getSource());
                }
            }
        }
    }

    public void oterArc(String source, String destination) throws IllegalArgumentException{
        for (Arc a : this.arcs){
            if (a.getSource().equals(source) && a.getDestination().equals(destination)){
                this.arcs.remove(a);
                this.ajouterSommet(a.getSource());
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public String toString(){
        boolean first = true;
        StringBuilder s = new StringBuilder();
        for (Arc a : this.arcs){
            if (!first){
                s.append(", ");
            }
            s.append(a.toString());
            first = false;
        }
        return s.toString();
    }
}