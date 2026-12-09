import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

public class Expedition {

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Expedition that = (Expedition) o;
        return Objects.equals(members, that.members) && Objects.equals(sites, that.sites) && Objects.equals(samples, that.samples) && Objects.equals(drill, that.drill);
    }

    @Override
    public int hashCode() {
        return Objects.hash(members, sites, samples, drill);
    }

    private final ArrayList<Researcher> members;

    @Override
    public String toString() {
        return "Expedition{" +
                "members=" + members +
                ", sites=" + sites +
                ", samples=" + samples +
                ", drill=" + drill +
                ", method=" + method +
                '}';
    }

    private final  ArrayList<Site> sites;
    private final ArrayList<Sample> samples = new ArrayList<>();
    private final Drill drill;
    private DrillingMethod method;

    public Expedition(List<Researcher> members, List<Site> sites, int initialPower, DrillingMethod method){

        this.members = new ArrayList<>(members);
        this.sites = new ArrayList<>(sites);
        this.drill = new Drill(initialPower);
        this.method = method;
    }
    public Drill getDrill(){
        return drill;
    }
    public  DrillingMethod getMethod(){
        return method;
    }
    public void addSample(Sample sample){
        samples.add(sample);
    }

    private void relocate(){
        Random random = new Random();
        int iceThickness = 50 + random.nextInt(201);
        RockType[] rockTypes = RockType.values();
        RockType rock = rockTypes[random.nextInt(rockTypes.length)];
        boolean hasRemains = rock == RockType.UPPER_LAYER && random.nextBoolean();

        sites.clear();
        sites.add(new Site(Terrain.SLOPE, iceThickness, rock, hasRemains));
        System.out.println("Экспедиция переехала!");
    }

    public void run(){

        Geologist geologist = null;

        for(Researcher member : members){
            if (member instanceof Geologist found){
                geologist= found;
                break;

            }
        }

        if (geologist==null){
            System.out.println("В команде нет геолога.");
            return;
        }
        ArrayList<Site> remaining = new ArrayList<>(sites);
        Site selectedSite = geologist.chooseSite(remaining, 200);
        if (selectedSite == null){
            relocate();
            remaining = new ArrayList<>(sites);
            selectedSite = geologist.chooseSite(remaining, 200);

        }
        while (selectedSite != null) {
            System.out.println("Новый участок. Толщина льда: " + selectedSite.getIceThickness() + " м.");

            for (Researcher member : members) {
                member.work(selectedSite, this);}

            remaining.remove(selectedSite);
            selectedSite = geologist.chooseSite(remaining, 200);

        }
        System.out.println("Собрано образцов: " + samples.size());
    }

    public void tryElectrodes(Site testSite) {
        DrillingMethod previousMethod = method;
        method = new ElectrodeMelting();

        System.out.println("Экспедиция испытывает электроды Пэбоди.");

        testSite.setCore(null);
        for (Researcher member : members){
            member.work(testSite, this);
        }

        if(testSite.getCore() == null){
            method = previousMethod;
            System.out.println("испытание не удалось, возвращаемся обратно");
        }else {
            System.out.println("электроды сработали!");
        }



    }}
