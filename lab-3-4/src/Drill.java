import java.util.Objects;

public class Drill {
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Drill drill = (Drill) o;
        return working == drill.working && power == drill.power;
    }

    @Override
    public int hashCode() {
        return Objects.hash(working, power);
    }

    @Override
    public String toString() {
        return "Drill{" +
                "working=" + working +
                ", power=" + power +
                '}';
    }

    private boolean working = true;
    private int power;

    public Drill(int power) {
        if (power < 0){
            throw new IllegalArgumentException("Заряд не может уйти в минус!!");
        }
        this.power = power;
    }

    public boolean isWorking() {
        return working;
    }

    public void breakDown() {
        working = false;
    }

    public void repair() {
        working = true;
    }

    public boolean usePower(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Расход не может быть отрицаткельным!");
        }
        if (amount>power){
            return false;
        }
        power -= amount;
        return true;
    }
}

