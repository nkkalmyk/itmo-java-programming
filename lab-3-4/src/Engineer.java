public class Engineer extends Researcher{
    public Engineer(String name, int energy){

        super(name,energy);
    }

    @Override
    public void work(Site site, Expedition exp) {
        site.setCore(null);
        Drill drill = exp.getDrill();

        for (int attempt = 1; attempt <= 2; attempt++){
            if (!spendEnergy(5)){
                System.out.println(getName() + ": не хватает сил на бурение.");
                return;
            }

            try {
                Sample sample = exp.getMethod().drill(site, exp.getDrill());
                site.setCore(sample);
                System.out.println(getName() + " добыл образец на глубине " + sample.depth() + " м.");
                return;
            } catch (DrillingFailedException e){
                System.out.println(e.getMessage());

                if (drill.isWorking() || attempt == 2){
                    return;
                }

                if (!spendEnergy(10)){
                    System.out.println(getName() + "не хватает сил на ремонт.");
                    return;
                }
                drill.repair();
                System.out.println(getName() + " починил бур и пробует снова.");



            }




    }


}}
