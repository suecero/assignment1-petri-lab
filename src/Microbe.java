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
}