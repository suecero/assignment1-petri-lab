public class Microbe{
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name,String species,int energy,double size){
        if (name != null && species != null && energy>=0)
        this.name = name;
        this.species = species;
        this.energy = energy;
        this.size = size;
        this.generation = 1;
        this.alive = true;

    }
}