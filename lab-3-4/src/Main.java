import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            int iceThickness = args.length == 0 ? 120 : Integer.parseInt(args[0]);

            System.out.println("Первая экспедиция");
            Expedition first = new Expedition(
                    List.of(new Engineer("Пэбоди", 50), new Geologist("Геолог", 40)),
                    List.of(new Site(Terrain.SLOPE, iceThickness, RockType.PRECAMBRIAN, false)),
                    30,
                    new BlastDrilling()
            );
            first.run();
            first.tryElectrodes(new Site(Terrain.SLOPE, 120, RockType.UPPER_LAYER, true));

            System.out.println("Экспедиция Старкуэтера-Мура");
            Expedition second = new Expedition(  List.of(new Engineer("Инженер", 50), new Geologist("Геолог", 40)),
                    List.of(new Site(Terrain.SLOPE, 120, RockType.UPPER_LAYER, true)),
                    50,
                    new ElectrodeMelting()
            );
            second.run();

        } catch (IllegalArgumentException e){
            System.out.println("Ошибка входных данных: " + e.getMessage());
        }
    }

}
