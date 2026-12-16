public class Main {
    public static void main(String[] args){
        PetriDish dish =new PetriDish("Dish A",15);
        dish.add(new Microbe("Dinmukhamet", "Bacilli",85,1.0));
        dish.add(new Microbe("Charlie", "Bacilli",70,1.5));
        dish.add(new Microbe("Bob", "Cocci",60, 6.0));
        dish.add(new Microbe("Timmy","Cocci",52, 0.5));
        dish.add(new Microbe("MisterBeast","Bacilli",25,10.0));
        Microbe invalid =new Microbe("  ","MutantoBacterious",1337,-67);
        System.out.println("Invalid input-> "+invalid);
        dish.add(invalid);
        dish.printReport();
        for (int i =1;i<=10;i++){
            if (i<=3){
                dish.feedAll(15);}
            dish.tick();
            dish.printReport();
            int removed= dish.removeDead();
            if (removed>0){
                System.out.println("Removed dead: "+removed);
            }
        }
        System.out.println(dish);
        System.out.println("Strongest: "+dish.strongest());
        System.out.println("Average energy: "+dish.averageEnergy());
    }
}
