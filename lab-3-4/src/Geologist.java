import java.util.List;

public class Geologist extends Researcher{

    public Geologist(String name, int energy){
        super(name, energy);
    }


    public Site chooseSite(List<Site> sites, int maxIceThickness){
        for (Site site : sites){
            if (site.getTerrain() == Terrain.SLOPE && site.getIceThickness() <= maxIceThickness){
                return site;
            }
        }
        return null;
    }
    @Override
    public  void work(Site site, Expedition exp){
        Sample sample = site.getCore();
        if (sample==null){
            return;
        }
        if (sample.type() == RockType.PRECAMBRIAN || (sample.type() == RockType.UPPER_LAYER && sample.hasRemains())){
            exp.addSample(sample);
            System.out.println(getName() + " сохранил образец: " + sample.type());

        }else {
            System.out.println(getName() + " отложил образец: "+ sample.type());
        }

    }
}
