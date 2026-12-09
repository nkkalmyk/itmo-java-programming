import java.util.Objects;

public abstract class Researcher {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Researcher that = (Researcher) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    private final String name;

    @Override
    public String toString() {
        return "Researcher{" +
                "name='" + name + '\'' +
                ", energy=" + energy +
                '}';
    }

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

    protected  boolean spendEnergy(int amount){
        if (energy<amount){
            return false;
        }

        energy -= amount;
        return true;
}   }
