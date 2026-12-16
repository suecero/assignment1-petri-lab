public class Microbe{
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    public Microbe(String name,String species,int energy,double size){
        if(name!=null && !name.isBlank()){
            this.name = name;
        }
        else{
            this.name = "microbe";
        }
        if(species!=null && !species.isBlank()){
            this.species = species;
        }
        else{
            this.species = "unknown";
        }
        if(energy>=0 && energy<=100){
            this.energy = energy;
        }
        else{
            this.energy = 50;
        }
        if(size>=0.5 && size<=10.0){
            this.size = size;
        }
        else {
            this.size = 1.0;
        }
        this.generation = 1;
        this.alive = true;
    }
    public boolean eat(int food){
        if(this.alive == false || food <=0){
            return false;
        }
        if(food > 100-energy){
            this.energy = 100;
        }
        else{
            this.energy = this.energy + food;
        }
        return true;
    }
    public int metabolism(){
        return (int)Math.ceil(this.size * 3);
    }
    public void live(){
        if(this.alive == true){
            this.energy -= metabolism();
            if (energy <= 0){
                this.alive = false;
                this.energy = 0;
            }
        }
    }
    public boolean canDivide(){
        return this.alive && this.energy >= 80;
    }
    public Microbe divide(){
        if (this.canDivide() != true){
            return null;
        }
        Microbe microbeClone = new Microbe(name + "-g" + (generation+1), species, energy/2, size);
        microbeClone.generation = generation + 1;
        this.energy = energy/2;
        return microbeClone;
    }
    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }
    public String getName() {
        return this.name;
    }
    public String getSpecies() {
        return this.species;
    }
    public double getSize() {
        return this.size;
    }
    public int getEnergy() {
        return this.energy;
    }
    public int getGeneration() {
        return this.generation;
    }
    public boolean isAlive() {
        return this.alive;
    }
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }
        this.name = name;
        return true;
    }
    public boolean setSize(double size) {
        if (size < 0.5 || size > 10.0 || Double.isNaN(size)){
            return false;
        }
        this.size = size;
        return true;
    }
    public String toString() {
        return name + " | " + species + " | gen " + generation + " | energy " + energy + " | size " +
                size + " | " + (alive?"alive":"dead");
    }
}