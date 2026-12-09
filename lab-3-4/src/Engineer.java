public class Engineer extends Researcher{
    public Engineer(String name, int energy){

        super(name,energy);
    }

    @Override
    public void work(Site site, Expedition exp) {
        site.setCore(null);

        try {
            Sample sample = exp.getMethod().drill(site, exp.getDrill());
            site.setCore(sample);
            System.out.println(getName() + "добыл образец" + sample.depth() + "м.");

        } catch (DrillingFailedException e){
            System.out.println(e.getMessage());
        }




    }


}
