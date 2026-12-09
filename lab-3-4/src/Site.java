import java.util.Objects;

public class Site {

    @Override
    public String toString() {
        return "Site{" +
                "terrain=" + terrain +
                ", iceThickness=" + iceThickness +
                ", rock=" + rock +
                ", hasRemains=" + hasRemains +
                ", core=" + core +
                ", boreholeWidened=" + boreholeWidened +
                '}';
    }

    private final Terrain terrain;

    private final int iceThickness;

    private final RockType rock;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Site site = (Site) o;
        return terrain == site.terrain
                && iceThickness == site.iceThickness
                && rock == site.rock
                && hasRemains == site.hasRemains;
    }

    @Override
    public int hashCode() {
        return Objects.hash(terrain, iceThickness, rock, hasRemains);
    }

    private final boolean hasRemains;
    private Sample core;

    private boolean boreholeWidened;

    public Site(Terrain terrain, int iceThickness, RockType rock, boolean hasRemains) {
        if (iceThickness < 0){
            throw new IllegalArgumentException("Толщина льда не может быть отрицательной!");
        }

        this.terrain = terrain;
        this.iceThickness = iceThickness;
        this.rock = rock;
        this.hasRemains = hasRemains;


    }
    public int getIceThickness(){
        return this.iceThickness;
    }
    public Terrain getTerrain(){
        return terrain;
    }
    public RockType getRock(){
        return rock;
    }
    public boolean hasRemains(){
        return hasRemains;
    }

    public Sample getCore() {
        return core;
    }

    public void setCore(Sample core) {
        this.core = core;
    }
    public void widenBorehole() {
        boreholeWidened = true;
    }


}
