public class BlastDrilling implements DrillingMethod {
    @Override
    public Sample drill(Site site, Drill drill) throws DrillingFailedException {
        if (!drill.isWorking()) {
            throw new DrillingFailedException("Бур сломан");
        }
        if (!drill.usePower(10)) {
            throw new DrillingFailedException("Не хватает заряда");

        }
        if (Math.random() < 0.20){
            drill.breakDown();
            throw new DrillingFailedException("Бур сломался во время работы!");
        }
        if (site.hasRemains()){
            site.widenBorehole();
            System.out.println("Найдены органические остатки. Скважину расширили для отбора образца.");
        }
        int depth = site.getIceThickness() +1;
        return new Sample(site.getRock(), depth, site.hasRemains());




    }
}
