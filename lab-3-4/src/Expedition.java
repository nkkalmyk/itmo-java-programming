import java.util.ArrayList;
import java.util.List;
public class Expedition {
    private final ArrayList<Researcher> members;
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
    public void run(){

    }

}
