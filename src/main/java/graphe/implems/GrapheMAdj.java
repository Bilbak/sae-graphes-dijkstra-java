package main.java.graphe.implems;

import main.java.graphe.core.IGraphe;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class GrapheMAdj implements IGraphe{
    private int[][] matrice;
    private Map<String, Integer> indices;

    public GrapheMAdj(){
    	this.indices = new HashMap<String, Integer>();
    	this.matrice = new int[0][0];
    }

    public GrapheMAdj(String graphe){
        this.indices = new HashMap<String, Integer>();
        int indice = 0;
        String[] arcs = graphe.split(",\\s*");
        for (String arc : arcs) {
            String[] elements = arc.trim().split("-");
            String src = elements[0].replaceAll(":", "");
            if (!this.indices.containsKey(src)){
                this.indices.put(src, indice++);
            }
            if (elements.length == 1)
                continue;
            String target = elements[1];
            if (!target.isEmpty()) {
                    String dest = target.substring(0, target.indexOf('('));
                    if (!this.indices.containsKey(dest)){
                        this.indices.put(dest, indice++);
                    }
            }
        }
        this.matrice = new int[indice+1][indice+1];
        for (int i = 0;i<indice+1;++i){
            for (int j = 0;j<indice+1;++j){
                this.matrice[i][j] = -1;
            }
        }
        for (String arc : arcs){
            String[] elements = arc.trim().split("-");
            String src = elements[0].replaceAll(":", "");
            if (elements.length == 2 && !elements[1].isEmpty()){
                String dest = elements[1].substring(0, elements[1].indexOf('('));
                this.matrice[this.indices.get(src)][this.indices.get(dest)] = Integer.parseInt(elements[1].substring(elements[1].indexOf('(') + 1, elements[1].indexOf(')')));
            }
        }
    }

    // Methodes const

    public List<String> getSommets(){
        return new ArrayList<String>(this.indices.keySet());
    }

	public List<String> getSucc(String sommet){
        List<String> successeurs = new ArrayList<String>();
        int indice = this.indices.get(sommet);
        for (String s : this.indices.keySet()){
            if (this.matrice[indice][this.indices.get(s)] > 0){
                successeurs.add(s);
            }
        }
        return successeurs;
    }

	public int getValuation(String src, String dest){
        if (this.contientArc(src, dest)){
            return this.matrice[this.indices.get(src)][this.indices.get(dest)];
        }
        return -1;
    }

	public boolean contientSommet(String sommet){
        return this.indices.containsKey(sommet);
    }

	public boolean contientArc(String src, String dest){
        if (this.contientSommet(src) && this.contientSommet(dest)){
            return this.matrice[this.indices.get(src)][this.indices.get(dest)] > -1;
        }
        return false;
    }

    // Methodes pas const

    public void ajouterSommet(String noeud){
        if (!noeud.equals("") && !this.contientSommet(noeud)){
            int taille = this.indices.size();
            this.indices.put(noeud, taille);
            if (taille-1 < this.matrice.length){
                int[][] matrice = this.matrice.clone();
                this.matrice = new int[taille+1][taille+1];
                for (int i = 0;i<taille+1;++i){
                    for (int j = 0;j<taille+1;++j){
                        if (i == taille || j == taille){
                            this.matrice[i][j] = -1;
                        }
                        else{
                            this.matrice[i][j] = matrice[i][j];
                        }
                    }
                }
            }
            for (int i = 0;i<taille+1;++i){
                matrice[i][taille] = -1;
                matrice[taille][i] = -1;
            }
        }
    }

	public void ajouterArc(String source, String destination, Integer valeur) throws IllegalArgumentException{
        if (this.contientArc(source, destination) || valeur < 0){
            throw new IllegalArgumentException();
        }
        else{
            this.ajouterSommet(source);
            this.ajouterSommet(destination);
            this.matrice[this.indices.get(source)][this.indices.get(destination)] = valeur;
        }
    }

	public void oterSommet(String noeud){
        if (this.contientSommet(noeud)){
            int indice = this.indices.remove(noeud);
            for (String s : this.indices.keySet()){
                if (this.indices.get(s) > indice){
                    int ind = this.indices.get(s);
                    for (int i = 0;i<ind;++i){
                        this.matrice[i][ind-1] = this.matrice[i][ind];
                        this.matrice[ind-1][i] = this.matrice[ind][i];
                    }
                    this.matrice[ind-1][ind-1] = this.matrice[ind][ind];
                    this.indices.replace(s, ind-1);
                }
            }
        }
    }

	public void oterArc(String source, String destination) throws IllegalArgumentException{
        if (this.contientArc(source, destination)){
            this.matrice[this.indices.get(source)][this.indices.get(destination)] = -1;
        }
        else{
            throw new IllegalArgumentException();
        }
    }

    public String toString(){
        return this.toAString();
    }
}