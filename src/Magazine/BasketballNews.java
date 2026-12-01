package Magazine;

public class BasketballNews extends News {

    private String competitionName;
    private String team;

    public BasketballNews(String title, String competitionName, String team) {
        super(title);
        this.competitionName = competitionName;
        this.team = team;

    }

    @Override
    public int PriceNewCalculate() {

        int basePrice = 250;
        if (competitionName.equals("Eurolliga")) {
            basePrice = basePrice + 75;

        } if ((team.equals("Barça") || team.equals("Madrid"))) {
            basePrice = basePrice + 75;
        }

        return basePrice;

    }

    @Override
    public int ScoringNewCalculate() {

        int basePoints = 4;
        if (competitionName.equals("Eurolliga")) {
            basePoints = basePoints + 3;

        } else if (competitionName.equals("ACB")) {
            basePoints = basePoints + 2;

        }

        if ((team.equals("Barça") || team.equals("Madrid"))) {
                basePoints = basePoints + 1;
            }

            return basePoints;

        }
    }

