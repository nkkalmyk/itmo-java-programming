public class Drill {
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

    public int getPower() {
        return power;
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

