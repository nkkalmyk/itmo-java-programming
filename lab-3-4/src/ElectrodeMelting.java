public class ElectrodeMelting implements DrillingMethod {
    @Override
    public Sample drill(Site site, Drill drill) throws DrillingFailedException {
        if (!drill.isWorking()) {
            throw new DrillingFailedException("Бур сломан");
        }
        int requiredPower = 10 + site.getIceThickness() / 5;
        if (!drill.usePower(requiredPower)) {
            throw new DrillingFailedException("Не хватает заряда для плавления!");

        }
        int depth = site.getIceThickness() +1;
        return new Sample(site.getRock(), depth, site.hasRemains());
    }
}
