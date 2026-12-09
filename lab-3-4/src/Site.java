public class Site {
    private final Terrain terrain;
    private final int iceThickness;
    private final RockType rock;
    private final boolean hasRemains;
    private Sample core;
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



}
