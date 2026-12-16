public class PetriTests {
    private static int passed = 0, failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }
    private static Microbe make(int energy){
        return new Microbe("Example", "E.coli", energy, 1.0);
    }
    public static void main(String[] args){
        Microbe m =make(50);
        check("eat adds energy",m.eat(10) && m.getEnergy() == 60);
        m.live();
        check("live burns energy", m.getEnergy() == 57);
        check("daughter is Example-g2", make(90).divide().getName().equals("Example-g2"));

        m.eat(Integer.MAX_VALUE);
        check("energy is capped at 100", m.getEnergy() == 100);
        check("79 cannot divide",!make(79).canDivide());
        check("80 can divide",make(80).canDivide());

        Microbe bad = new Microbe("   ", null, 500, -3);
        check("blank name becomes microbe",bad.getName().equals("microbe"));
        check("null species becomes unknown",bad.getSpecies().equals("unknown"));
        check("energy 500 becomes 50",bad.getEnergy() == 50);
        check("setSize rejects NaN",!bad.setSize(Double.NaN));

        System.out.println("passed: "+passed+", failed: "+failed);
    }
}