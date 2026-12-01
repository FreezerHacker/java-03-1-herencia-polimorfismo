package Magazine;

public class MotorcycleNews extends News {

    private String team;
    public MotorcycleNews(String title, String team) {
        super(title);
        this.team = team;
    }

    @Override
    public int PriceNewCalculate() {

        int basePrice = 100;
        if ((team.equals("Honda") || team.equals("Yamaha")))
        {
            basePrice = basePrice + 50;
        }

        return basePrice;

    }

    @Override
    public int ScoringNewCalculate() {

        int basePoints = 3;
        if ((team.equals("Honda") || team.equals("Yamaha"))) {
            basePoints = basePoints + 3;

        }
        return basePoints;

    }
}

