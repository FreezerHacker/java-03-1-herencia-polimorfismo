package Magazine;

public class F1News extends News {

    private String racingTeam;
    public F1News(String title, String racingTeam) {
        super(title);
        this.racingTeam = racingTeam;
    }

    @Override
    public int PriceNewCalculate() {

        int basePrice = 100;
        if ((racingTeam.equals("Ferrari") || racingTeam.equals("Mercedes")))
        {
            basePrice = basePrice + 50;
        }

        return basePrice;

    }

    @Override
    public int ScoringNewCalculate() {

        int basePoints = 4;
        if ((racingTeam.equals("Ferrari") || racingTeam.equals("Mercedes"))) {
            basePoints = basePoints + 2;

        }
        return basePoints;

    }
}

