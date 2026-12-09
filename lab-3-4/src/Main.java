import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        try {
            Random random = new Random();
            int iceThickness = args.length == 0 ? 80 + random.nextInt(171) : Integer.parseInt(args[0]);
            int firstPower = 30+ random.nextInt(36);
            int trialIce = 60 + random.nextInt(121);
            int secondIce = 90 + random.nextInt(111);
            int secondPower = 25 + random.nextInt(31);


            System.out.println("Первая экспедиция");
            Expedition first = new Expedition(
                    List.of(new Engineer("Пэбоди", 50), new Geologist("Геолог", 40)),
                    List.of(
                            new Site(Terrain.SLOPE, iceThickness, RockType.PRECAMBRIAN, false),
                            new Site(Terrain.SLOPE, 80 + random.nextInt(171), RockType.UPPER_LAYER, random.nextBoolean()),
                            new Site(Terrain.SLOPE, 80 + random.nextInt(171), RockType.ORDINARY, false)),
                    firstPower,
                    new BlastDrilling());
            first.run();
            first.tryElectrodes(new Site(Terrain.SLOPE, trialIce, RockType.UPPER_LAYER, true));

            System.out.println("Экспедиция Старкуэтера-Мура");
            Expedition second = new Expedition(  List.of(new Engineer("Инженер", 50), new Geologist("Геолог", 40)),
                    List.of(new Site(Terrain.SLOPE, secondIce, RockType.UPPER_LAYER, true)),
                    secondPower,
                    new ElectrodeMelting()
            );
            second.run();

        } catch (IllegalArgumentException e){
            System.out.println("Ошибка входных данных: " + e.getMessage());
        }
    }

}
