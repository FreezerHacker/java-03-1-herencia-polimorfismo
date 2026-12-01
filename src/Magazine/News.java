package Magazine;


public abstract class News {

    protected String title;
    protected String text;
    protected int score;
    protected int price;

public News (String title) {

    this.title = title;
    this.text = "";

}

    public abstract int PriceNewCalculate();
    public abstract int ScoringNewCalculate();


    }


