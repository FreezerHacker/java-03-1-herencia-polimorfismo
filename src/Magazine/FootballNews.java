package Magazine;

public class FootballNews extends News {

    private String competitionName;
    private String team;
    private String player;

    public FootballNews(String title,String competitionName, String team, String player) {
        super(title);
        this.competitionName = competitionName;
        this.team = team;
        this.player = player;

    }

    @Override
    public int PriceNewCalculate() {

        int basePrice = 300;
        if (competitionName.equals("Lliga de Campions")) {
            basePrice = basePrice + 100;

        }

        if ((team.equals("Barça") || team.equals("Madrid"))) {
            basePrice = basePrice + 100;
        }

        if ((player.equals("Ferran Torres") || player.equals("Benzema"))) {
            basePrice = basePrice + 50;
        }

        return basePrice;

    }

    @Override
    public int ScoringNewCalculate() {

        int basePoints = 5;
        if (competitionName.equals("Lliga de Campions")) {
            basePoints = basePoints + 3;

        } else if (competitionName.equals("Lliga")) {
            basePoints = basePoints + 2;

        }

        if ((team.equals("Barça") || team.equals("Madrid"))) {
            basePoints = basePoints + 1;
        }

        if ((player.equals("Ferran Torres") || player.equals("Benzema"))) {
            basePoints = basePoints + 1;
        }

        return basePoints;

    }
}

