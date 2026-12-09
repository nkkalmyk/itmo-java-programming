public class Main {
    public static void main(String[] args) {
        Site site = new Site(Terrain.SLOPE, 120, RockType.PRECAMBRIAN, false);
        Drill drill = new Drill(5);
        DrillingMethod method = new BlastDrilling();

        try {
            Sample sample = method.drill(site, drill);
            System.out.println(sample);
            System.out.println("осталось"+drill.getPower());

        } catch (DrillingFailedException e){
            System.out.println(e.getMessage());
        }
    }

}
