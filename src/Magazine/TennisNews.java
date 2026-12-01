package Magazine;

public class TennisNews extends News {

    private String competitionName;
    private String tennist;

    public TennisNews(String title, String competitionName, String tennist) {
        super(title);
        this.competitionName = competitionName;
        this.tennist = tennist;

    }

    @Override
    public int PriceNewCalculate() {

        int basePrice = 150;
         if ((tennist.equals("Federer") || tennist.equals("Djokovic") || tennist.equals("Nadal")))
         {
            basePrice = basePrice + 100;
        }

        return basePrice;

    }

    @Override
    public int ScoringNewCalculate() {

        int basePoints = 4;
        if ((tennist.equals("Federer") || tennist.equals("Djokovic") || tennist.equals("Nadal"))) {
            basePoints = basePoints + 3;

        }
        return basePoints;

    }
}

