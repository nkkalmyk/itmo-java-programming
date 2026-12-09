public class BlastDrilling implements DrillingMethod {
    @Override
    public Sample drill(Site site, Drill drill) throws DrillingFailedException {
        if (!drill.isWorking()) {
            throw new DrillingFailedException("Бур сломан");
        }
        if (!drill.usePower(10)) {
            throw new DrillingFailedException("Не хватает заряда");

        }
        int depth = site.getIceThickness() +1;
        return new Sample(site.getRock(), depth, site.hasRemains());
    }
}
