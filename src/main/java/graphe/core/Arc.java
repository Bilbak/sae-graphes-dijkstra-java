package main.java.graphe.core;

public class Arc{
    private String source;
    private String destination;
    private int valuation;

    public Arc(String source, String destination, int valuation){
        this.source = source;
        this.destination = destination;
        this.valuation = valuation;
    }

    public String getSource(){
        return this.source;
    }

    public String getDestination(){
        return this.destination;
    }

    public int getValuation(){
        return this.valuation;
    }

    public String toString(){
        if (this.destination.equals("")){
            return this.source + ":";
        }
        return this.source + "-" + this.destination + "(" + this.valuation + ")";
    }

    public boolean equals(Arc a){ // Regarde si les valeurs, les sources et les destinations sont egales
        return this.destination.equals(a.getDestination()) && this.source.equals(a.getSource());
    }
}