public abstract class Researcher {
    private final String name;
    private int energy;

    public Researcher(String name, int energy){
        this.name = name;
        this.energy = energy;
    }
    public String getName(){
        return name;
    }
    public int getEnergy(){
        return energy;
    }
    public abstract void work(Site site, Expedition exp);
}
