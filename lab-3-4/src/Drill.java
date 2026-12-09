public class Drill {
    private boolean working = true;
    private int power;

    public Drill(int power){
        this.power = power;
    }
    public boolean isWorking(){
        return working;
    }
    public int getPower(){
        return power;
    }
    public void breakDown(){
        working = false;
    }
    public void repair(){
        working = true;
    }

}


